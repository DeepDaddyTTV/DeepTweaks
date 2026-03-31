package tv.deepdaddyttv.deeptweaks.feature;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import tv.deepdaddyttv.deeptweaks.DeepTweaksConfig;

public final class DeepTweaksFeatures {
    private static final List<FeatureDefinition> FEATURES = List.of(
            // Register future tweaks here so they automatically receive config coverage,
            // unit tests, and GameTest visibility.
            );

    private DeepTweaksFeatures() {}

    public static List<FeatureDefinition> all() {
        return FEATURES;
    }

    public static Set<String> ids() {
        Set<String> ids = new LinkedHashSet<>();
        for (FeatureDefinition feature : FEATURES) {
            if (!ids.add(feature.id())) {
                throw new IllegalStateException("Duplicate DeepTweaks feature id: " + feature.id());
            }
        }
        return Set.copyOf(ids);
    }

    public static List<FeatureDefinition> enabled() {
        return FEATURES.stream().filter(DeepTweaksConfig::isEnabled).toList();
    }

    public static List<FeatureDefinition> disabled() {
        return FEATURES.stream().filter(feature -> !DeepTweaksConfig.isEnabled(feature)).toList();
    }
}
