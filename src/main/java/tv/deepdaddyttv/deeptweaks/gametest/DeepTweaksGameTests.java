package tv.deepdaddyttv.deeptweaks.gametest;

import java.util.Set;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import tv.deepdaddyttv.deeptweaks.DeepTweaks;
import tv.deepdaddyttv.deeptweaks.DeepTweaksConfig;
import tv.deepdaddyttv.deeptweaks.feature.DeepTweaksFeatures;

@GameTestHolder(DeepTweaks.MOD_ID)
@PrefixGameTestTemplate(false)
public final class DeepTweaksGameTests {
    private DeepTweaksGameTests() {}

    @GameTest(template = "feature_registry_smoke")
    public static void featureRegistryMatchesConfig(GameTestHelper helper) {
        Set<String> featureIds = DeepTweaksFeatures.ids();
        Set<String> configIds = DeepTweaksConfig.featureToggleIds();

        if (!featureIds.equals(configIds)) {
            throw new AssertionError(
                    "Feature registry and config toggles are out of sync. Features="
                            + featureIds
                            + ", config toggles="
                            + configIds);
        }

        helper.succeed();
    }
}
