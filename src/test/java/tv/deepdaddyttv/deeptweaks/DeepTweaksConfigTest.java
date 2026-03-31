package tv.deepdaddyttv.deeptweaks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import tv.deepdaddyttv.deeptweaks.feature.DeepTweaksFeatures;

class DeepTweaksConfigTest {
    @Test
    void featureRegistryAndConfigStayInSync() {
        assertEquals(DeepTweaksFeatures.ids(), DeepTweaksConfig.featureToggleIds());
    }

    @Test
    void featureIdsRemainLowerSnakeCase() {
        assertTrue(DeepTweaksFeatures.ids().stream().allMatch(id -> id.matches("[a-z][a-z0-9_]{1,63}")));
    }
}
