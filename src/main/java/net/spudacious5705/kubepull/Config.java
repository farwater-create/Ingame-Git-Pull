package net.spudacious5705.kubepull;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;


@EventBusSubscriber(modid = KubePull.MODID)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.ConfigValue<String> GIT_LINK_CFG = BUILDER.comment("Link to the kubejs REPO")
            .define("github_link", "https://github.com/farwater-create/s11-kubejs");

    static final ModConfigSpec SPEC = BUILDER.build();


    public static String GITHUB_LINK;


    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        GITHUB_LINK = GIT_LINK_CFG.get();
    }
}
