package se.mkk.phone;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class MKKLaptopItem extends Item {
    public MKKLaptopItem(Settings settings) {
        super(settings.maxCount(1));
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (world.isClient && user == MinecraftClient.getInstance().player) {
            MinecraftClient.getInstance().setScreen(new MeowisLaptopScreen());
        }
        return ActionResult.SUCCESS;
    }
}
