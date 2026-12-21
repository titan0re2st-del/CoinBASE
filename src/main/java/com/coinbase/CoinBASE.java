
package com.coinbase;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.item.Item;

@Mod("coinbase")
public class CoinBASE {

    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, "coinbase");

    public static final RegistryObject<Item> GOLD_COIN =
        ITEMS.register("gold_coin", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> IRON_COIN =
        ITEMS.register("iron_coin", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> DOLLAR =
        ITEMS.register("dollar", () -> new Item(new Item.Properties()));

    public CoinBASE() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
    }
}
