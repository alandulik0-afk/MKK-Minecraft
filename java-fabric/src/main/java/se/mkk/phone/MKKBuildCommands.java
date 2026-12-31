package se.mkk.phone;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

import java.util.Map;

import static net.minecraft.server.command.CommandManager.argument;
import static net.minecraft.server.command.CommandManager.literal;

public final class MKKBuildCommands {
    private record Building(String name, BlockState wall, BlockState roof, BlockState floor, BlockState accent) {}

    private static final Map<String, Building> BUILDINGS = Map.ofEntries(
        Map.entry("polisstation", new Building("Polisstation", Blocks.WHITE_CONCRETE.getDefaultState(), Blocks.BLUE_CONCRETE.getDefaultState(), Blocks.SMOOTH_STONE.getDefaultState(), Blocks.BLUE_CONCRETE.getDefaultState())),
        Map.entry("vardcentral", new Building("Vårdcentral", Blocks.WHITE_CONCRETE.getDefaultState(), Blocks.RED_CONCRETE.getDefaultState(), Blocks.SMOOTH_STONE.getDefaultState(), Blocks.RED_CONCRETE.getDefaultState())),
        Map.entry("skola", new Building("Skola", Blocks.YELLOW_CONCRETE.getDefaultState(), Blocks.LIGHT_GRAY_CONCRETE.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), Blocks.ORANGE_CONCRETE.getDefaultState())),
        Map.entry("mobilbutik", new Building("MKK-mobilbutik", Blocks.LIGHT_GRAY_CONCRETE.getDefaultState(), Blocks.BLUE_CONCRETE.getDefaultState(), Blocks.SMOOTH_STONE.getDefaultState(), Blocks.CYAN_CONCRETE.getDefaultState())),
        Map.entry("postkontor", new Building("Postkontor", Blocks.WHITE_CONCRETE.getDefaultState(), Blocks.RED_CONCRETE.getDefaultState(), Blocks.SMOOTH_STONE.getDefaultState(), Blocks.RED_CONCRETE.getDefaultState())),
        Map.entry("brandstation", new Building("Brandstation", Blocks.WHITE_CONCRETE.getDefaultState(), Blocks.RED_CONCRETE.getDefaultState(), Blocks.SMOOTH_STONE.getDefaultState(), Blocks.RED_CONCRETE.getDefaultState())),
        Map.entry("hus", new Building("Hus", Blocks.BRICKS.getDefaultState(), Blocks.DARK_OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), Blocks.BROWN_CONCRETE.getDefaultState())),
        Map.entry("lagenhetshus", new Building("Lägenhetshus", Blocks.LIGHT_GRAY_CONCRETE.getDefaultState(), Blocks.GRAY_CONCRETE.getDefaultState(), Blocks.SMOOTH_STONE.getDefaultState(), Blocks.WHITE_CONCRETE.getDefaultState())),
        Map.entry("kontor", new Building("Kontor", Blocks.WHITE_CONCRETE.getDefaultState(), Blocks.BLACK_CONCRETE.getDefaultState(), Blocks.SMOOTH_STONE.getDefaultState(), Blocks.LIGHT_BLUE_CONCRETE.getDefaultState())),
        Map.entry("matbutik", new Building("Matbutik", Blocks.WHITE_CONCRETE.getDefaultState(), Blocks.GREEN_CONCRETE.getDefaultState(), Blocks.SMOOTH_STONE.getDefaultState(), Blocks.LIME_CONCRETE.getDefaultState())),
        Map.entry("mack", new Building("Bensinstation", Blocks.WHITE_CONCRETE.getDefaultState(), Blocks.ORANGE_CONCRETE.getDefaultState(), Blocks.SMOOTH_STONE.getDefaultState(), Blocks.YELLOW_CONCRETE.getDefaultState())),
        Map.entry("fabrik", new Building("MKK-fabrik", Blocks.IRON_BLOCK.getDefaultState(), Blocks.GRAY_CONCRETE.getDefaultState(), Blocks.POLISHED_ANDESITE.getDefaultState(), Blocks.BLUE_CONCRETE.getDefaultState())),
        Map.entry("paketterminal", new Building("Paketterminal", Blocks.LIGHT_GRAY_CONCRETE.getDefaultState(), Blocks.YELLOW_CONCRETE.getDefaultState(), Blocks.SMOOTH_STONE.getDefaultState(), Blocks.ORANGE_CONCRETE.getDefaultState())),
        Map.entry("tagstation", new Building("Tågstation", Blocks.WHITE_CONCRETE.getDefaultState(), Blocks.RED_CONCRETE.getDefaultState(), Blocks.SMOOTH_STONE.getDefaultState(), Blocks.BLACK_CONCRETE.getDefaultState()))
    );

    private MKKBuildCommands() {}

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(literal("mkkbuild")
                .then(literal("list").executes(context -> {
                    context.getSource().sendFeedback(() -> Text.literal(
                        "MKK byggkatalog: " + String.join(", ", BUILDINGS.keySet())
                    ), false);
                    return BUILDINGS.size();
                }))
                .then(argument("byggnad", StringArgumentType.word())
                    .suggests((context, builder) -> {
                        BUILDINGS.keySet().forEach(builder::suggest);
                        return builder.buildFuture();
                    })
                    .executes(context -> {
                        String key = StringArgumentType.getString(context, "byggnad").toLowerCase();
                        Building building = BUILDINGS.get(key);
                        if (building == null) {
                            context.getSource().sendError(Text.literal("Okänd byggnad. Skriv /mkkbuild list."));
                            return 0;
                        }
                        build(context.getSource(), building);
                        return 1;
                    })
                )
            )
        );
    }

    private static void build(ServerCommandSource source, Building building) {
        ServerWorld world = source.getWorld();
        BlockPos origin = BlockPos.ofFloored(source.getPosition()).down();
        int width = 11;
        int depth = 9;
        int height = 5;

        // Floor and perimeter walls.
        for (int x = 0; x < width; x++) {
            for (int z = 0; z < depth; z++) {
                set(world, origin.add(x, 0, z), building.floor());
                for (int y = 1; y <= height; y++) {
                    boolean edge = x == 0 || x == width - 1 || z == 0 || z == depth - 1;
                    if (!edge) continue;

                    // Leave a centered entrance in the front wall.
                    boolean entrance = z == 0 && x >= 5 && x <= 5 && y <= 2;
                    if (entrance) continue;

                    boolean window = y == 2 && ((z == 0 || z == depth - 1) && (x == 2 || x == 8)
                        || (x == 0 || x == width - 1) && (z == 2 || z == 6));
                    set(world, origin.add(x, y, z), window ? Blocks.GLASS_PANE.getDefaultState() : building.wall());
                }
            }
        }

        // Flat roof with a contrasting front fascia.
        for (int x = 0; x < width; x++) {
            for (int z = 0; z < depth; z++) {
                set(world, origin.add(x, height + 1, z), building.roof());
            }
            set(world, origin.add(x, 1, 0), building.accent());
            set(world, origin.add(x, 1, depth - 1), building.accent());
        }

        // Entrance path and interior lighting.
        for (int z = -3; z < 0; z++) {
            set(world, origin.add(5, 0, z), Blocks.STONE_BRICKS.getDefaultState());
        }
        set(world, origin.add(5, 3, 4), Blocks.LANTERN.getDefaultState());
        set(world, origin.add(3, 3, 4), Blocks.LANTERN.getDefaultState());
        source.sendFeedback(() -> Text.literal(
            building.name() + " byggdes vid " + origin.getX() + ", " + origin.getY() + ", " + origin.getZ()
            + ". Byggnaden är en första prototyp på 11 × 7 × 9 block."
        ), false);
    }

    private static void set(ServerWorld world, BlockPos pos, BlockState state) {
        world.setBlockState(pos, state, Block.NOTIFY_ALL);
    }
}
