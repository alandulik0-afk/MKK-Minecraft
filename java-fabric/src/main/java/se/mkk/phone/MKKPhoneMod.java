package se.mkk.phone;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class MKKPhoneMod implements ModInitializer {
    public static final String MOD_ID = "mkk_phone";

    public static final Item MKK_LAPTOP = Registry.register(
        Registries.ITEM,
        Identifier.of(MOD_ID, "meowis_laptop"),
        new MKKLaptopItem(new Item.Settings())
    );

    public static final Item MKK_PHONE = Registry.register(
        Registries.ITEM,
        Identifier.of(MOD_ID, "mkk_phone"),
        new MKKPhoneItem(new Item.Settings())
    );

    public static final Item MKK_BUILDER = Registry.register(
        Registries.ITEM,
        Identifier.of(MOD_ID, "mkk_builder"),
        new MKKBuilderItem(new Item.Settings())
    );

    public static final Item MKK_CAR = registerVehicle("mkk_car", "MKK Personbil");
    public static final Item MKK_POLICE_CAR = registerVehicle("mkk_police_car", "MKK Polisbil");
    public static final Item MKK_POST_CAR = registerVehicle("mkk_post_car", "MKK Postbil");
    public static final Item MKK_DELIVERY_VAN = registerVehicle("mkk_delivery_van", "MKK Leveransbil");

    private static Item registerVehicle(String id, String displayName) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, id),
            new MKKVehicleItem(new Item.Settings(), displayName));
    }

    public static final Item SIM_MIAUVIQ = registerSimple("sim_miauviq");
    public static final Item SIM_KVIQVIK = registerSimple("sim_kviqvik");
    public static final Item SIM_TELEKATT = registerSimple("sim_telekatt");
    public static final Item SIM_MARSVINSTELIA = registerSimple("sim_marsvinstelia");

    private static Item registerSimple(String name) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), new Item(new Item.Settings().maxCount(1)));
    }

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(MKK_PHONE);
            entries.add(MKK_LAPTOP);
            entries.add(MKK_BUILDER);
            entries.add(MKK_CAR);\n            entries.add(MKK_POLICE_CAR);\n            entries.add(MKK_POST_CAR);\n            entries.add(MKK_DELIVERY_VAN);\n            entries.add(SIM_MIAUVIQ);
            entries.add(SIM_KVIQVIK);
            entries.add(SIM_TELEKATT);
            entries.add(SIM_MARSVINSTELIA);
        });
        MKKBuildCommands.register();
        MKKRoadCommands.register();
        System.out.println("[MKK] Phone, laptop, SIM cards, vehicle prototypes and building catalogue registered.");
    }
}
