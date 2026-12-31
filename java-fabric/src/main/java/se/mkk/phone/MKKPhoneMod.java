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

    public static final Item MKK_BUILDER = Registry.register(\n        Registries.ITEM,\n        Identifier.of(MOD_ID, "mkk_builder"),\n        new MKKBuilderItem(new Item.Settings())\n    );\n\n    public static final Item MKK_PHONE = Registry.register(
        Registries.ITEM,
        Identifier.of(MOD_ID, "mkk_phone"),
        new Item(new Item.Settings().maxCount(1))
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(MKK_PHONE);
            entries.add(MKK_LAPTOP);\n            entries.add(MKK_BUILDER);
        });
        MKKBuildCommands.register();
        System.out.println("[MKK] Phone, laptop and building catalogue commands registered.");
    }
}
