package se.mkk.phone;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class MKKLaptopItem extends Item {
    public MKKLaptopItem(Settings settings) {
        super(settings.maxCount(1));
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (world.isClient && user == MinecraftClient.getInstance().player) {
            MinecraftClient.getInstance().setScreen(new MeowisLaptopScreen());
        }
        return TypedActionResult.success(stack, world.isClient);
    }
}
