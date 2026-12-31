package se.mkk.phone;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.vehicle.MinecartEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class MKKVehicleItem extends Item {
    private final String vehicleName;

    public MKKVehicleItem(Settings settings, String vehicleName) {
        super(settings.maxCount(1));
        this.vehicleName = vehicleName;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, net.minecraft.entity.player.PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            MinecartEntity vehicle = EntityType.MINECART.create(world);
            if (vehicle == null) {
                return TypedActionResult.fail(stack);
            }
            vehicle.setPosition(user.getX(), user.getY(), user.getZ());
            vehicle.setCustomName(Text.literal(vehicleName));
            vehicle.setCustomNameVisible(true);
            if (world.spawnEntity(vehicle)) {
                if (!user.getAbilities().creativeMode) {
                    stack.decrement(1);
                }
                return TypedActionResult.success(stack);
            }
            return TypedActionResult.fail(stack);
        }
        return TypedActionResult.success(stack, true);
    }
}
