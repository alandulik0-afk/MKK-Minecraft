package se.mkk.phone;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

import java.util.Map;

import static net.minecraft.server.command.CommandManager.argument;
import static net.minecraft.server.command.CommandManager.literal;

public final class MKKRoadCommands {
    private static final Map<String, String> LABELS = Map.ofEntries(
        Map.entry("street", "Stadsgata"),
        Map.entry("motorway", "Motorväg"),
        Map.entry("countryroad", "Landsväg"),
        Map.entry("crosswalk", "Övergångsställe"),
        Map.entry("roundabout", "Cirkulationsplats"),
        Map.entry("trafficlights", "Trafikljus"),
        Map.entry("streetlights", "Gatubelysning"),
        Map.entry("postbox", "Postlåda"),
        Map.entry("signpost", "Vägskylt"),
        Map.entry("traintrack", "Tågräls"),
        Map.entry("trainstation", "Tågplattform")
    );

    private MKKRoadCommands() {}

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(literal("mkkroad")
                .then(literal("list").executes(context -> {
                    context.getSource().sendFeedback(() -> Text.literal("MKK vägkatalog: " + String.join(", ", LABELS.keySet())), false);
                    return LABELS.size();
                }))
                .then(argument("typ", StringArgumentType.word())
                    .suggests((context, builder) -> {
                        LABELS.keySet().forEach(builder::suggest);
                        return builder.buildFuture();
                    })
                    .executes(context -> {
                        String type = StringArgumentType.getString(context, "typ").toLowerCase();
                        if (!LABELS.containsKey(type)) {
                            context.getSource().sendError(Text.literal("Okänd vägdel. Skriv /mkkroad list."));
                            return 0;
                        }
                        build(context.getSource(), type);
                        return 1;
                    })
                )
            )
        );
    }

    private static void build(ServerCommandSource source, String type) {
        ServerWorld world = source.getWorld();
        BlockPos origin = BlockPos.ofFloored(source.getPosition()).down();
        switch (type) {
            case "street" -> {
                fill(world, origin, 12, 31, Blocks.BLACK_CONCRETE);
                for (int z = 0; z < 31; z += 2) set(world, origin.add(5, 0, z), Blocks.YELLOW_CONCRETE);
                fill(world, origin.add(0, 0, 0), 1, 31, Blocks.STONE);
                fill(world, origin.add(11, 0, 0), 1, 31, Blocks.STONE);
            }
            case "motorway" -> {
                fill(world, origin, 18, 41, Blocks.BLACK_CONCRETE);
                fill(world, origin.add(8, 0, 0), 2, 41, Blocks.GRAY_CONCRETE);
                for (int z = 0; z < 41; z += 3) {
                    set(world, origin.add(2, 0, z), Blocks.WHITE_CONCRETE);
                    set(world, origin.add(15, 0, z), Blocks.WHITE_CONCRETE);
                }
            }
            case "countryroad" -> {
                fill(world, origin, 7, 36, Blocks.BLACK_CONCRETE);
                for (int z = 0; z < 36; z += 3) set(world, origin.add(3, 0, z), Blocks.YELLOW_CONCRETE);
            }
            case "crosswalk" -> {
                fill(world, origin, 11, 9, Blocks.BLACK_CONCRETE);
                for (int x = 1; x < 10; x++) {
                    for (int z : new int[]{2, 4, 6}) set(world, origin.add(x, 0, z), Blocks.WHITE_CONCRETE);
                }
            }
            case "roundabout" -> {
                fill(world, origin, 13, 13, Blocks.BLACK_CONCRETE);
                fill(world, origin.add(4, 0, 4), 5, 5, Blocks.GRASS_BLOCK);
            }
            case "trafficlights" -> {
                for (BlockPos pole : new BlockPos[]{origin, origin.add(5, 0, 0)}) {
                    for (int y = 0; y < 4; y++) set(world, pole.up(y), Blocks.IRON_BLOCK);
                    set(world, pole.up(4), Blocks.RED_CONCRETE);
                    set(world, pole.up(3), Blocks.YELLOW_CONCRETE);
                    set(world, pole.up(2), Blocks.GREEN_CONCRETE);
                }
            }
            case "streetlights" -> {
                for (int x : new int[]{0, 5, 10}) {
                    for (int y = 0; y < 4; y++) set(world, origin.add(x, y, 0), Blocks.IRON_BLOCK);
                    set(world, origin.add(x, 4, 0), Blocks.LANTERN);
                }
            }
            case "postbox" -> {
                fill(world, origin, 2, 2, Blocks.RED_CONCRETE);
                set(world, origin.up(), Blocks.BARREL);
            }
            case "signpost" -> {
                for (int y = 0; y < 3; y++) set(world, origin.up(y), Blocks.IRON_BLOCK);
                set(world, origin.up(3), Blocks.OAK_SIGN);
            }
            case "traintrack" -> {
                for (int z = 0; z < 51; z++) {
                    set(world, origin.add(4, 0, z), Blocks.STONE_BRICKS);
                    set(world, origin.add(5, 0, z), z % 8 == 0 ? Blocks.REDSTONE_BLOCK : Blocks.STONE_BRICKS);
                    set(world, origin.add(6, 0, z), Blocks.STONE_BRICKS);
                    set(world, origin.add(5, 1, z), Blocks.POWERED_RAIL);
                }
            }
            case "trainstation" -> {
                fill(world, origin, 11, 13, Blocks.STONE_BRICKS);
                for (int z = 0; z < 13; z++) {
                    set(world, origin.add(5, 1, z), Blocks.POWERED_RAIL);
                    set(world, origin.add(5, 0, z), z % 6 == 0 ? Blocks.REDSTONE_BLOCK : Blocks.STONE_BRICKS);
                    set(world, origin.add(1, 1, z), Blocks.SMOOTH_STONE);
                    set(world, origin.add(9, 1, z), Blocks.SMOOTH_STONE);
                }
                set(world, origin.add(1, 2, 1), Blocks.LANTERN);
                set(world, origin.add(9, 2, 1), Blocks.LANTERN);
            }
        }
        source.sendFeedback(() -> Text.literal(LABELS.get(type) + " placerad vid " + origin.getX() + ", " + origin.getY() + ", " + origin.getZ() + "."), false);
    }

    private static void fill(ServerWorld world, BlockPos origin, int width, int length, Block block) {
        for (int x = 0; x < width; x++) {
            for (int z = 0; z < length; z++) set(world, origin.add(x, 0, z), block);
        }
    }

    private static void set(ServerWorld world, BlockPos pos, Block block) {
        world.setBlockState(pos, block.getDefaultState(), Block.NOTIFY_ALL);
    }
}
