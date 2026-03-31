package tv.deepdaddyttv.deeptweaks;

import com.mojang.logging.LogUtils;
import java.util.stream.Collectors;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;
import tv.deepdaddyttv.deeptweaks.feature.DeepTweaksFeatures;

@Mod(DeepTweaks.MOD_ID)
public final class DeepTweaks {
    public static final String MOD_ID = "deeptweaks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public DeepTweaks(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, DeepTweaksConfig.SPEC);
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(this::logFeatureSummary);
    }

    private void logFeatureSummary() {
        if (!DeepTweaksConfig.logFeatureSummary()) {
            return;
        }

        int totalFeatures = DeepTweaksFeatures.all().size();
        int enabledFeatures = DeepTweaksFeatures.enabled().size();
        int disabledFeatures = totalFeatures - enabledFeatures;

        LOGGER.info(
                "DeepTweaks feature registry initialized: {} total, {} enabled, {} disabled",
                totalFeatures,
                enabledFeatures,
                disabledFeatures);

        if (disabledFeatures > 0) {
            String disabledFeatureIds = DeepTweaksFeatures.disabled().stream()
                    .map(feature -> feature.id())
                    .collect(Collectors.joining(", "));
            LOGGER.info("Disabled DeepTweaks features: {}", disabledFeatureIds);
        }
    }
}
