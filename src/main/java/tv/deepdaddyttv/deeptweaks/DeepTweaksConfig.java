package tv.deepdaddyttv.deeptweaks;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.neoforged.neoforge.common.ModConfigSpec;
import tv.deepdaddyttv.deeptweaks.feature.DeepTweaksFeatures;
import tv.deepdaddyttv.deeptweaks.feature.FeatureDefinition;

public final class DeepTweaksConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.BooleanValue LOG_FEATURE_SUMMARY;
    private static final Map<String, ModConfigSpec.BooleanValue> FEATURE_TOGGLES;

    public static final ModConfigSpec SPEC;

    static {
        BUILDER.push("diagnostics");
        LOG_FEATURE_SUMMARY = BUILDER
                .comment("Logs the enabled and disabled DeepTweaks feature summary during startup.")
                .define("logFeatureSummary", true);
        BUILDER.pop();

        Map<String, ModConfigSpec.BooleanValue> featureToggles = new LinkedHashMap<>();
        if (!DeepTweaksFeatures.all().isEmpty()) {
            BUILDER.push("features");
            BUILDER.comment(
                    "Each gameplay tweak should register a toggle here.",
                    "Features default to enabled unless they have a compatibility reason to ship disabled.");

            for (FeatureDefinition feature : DeepTweaksFeatures.all()) {
                featureToggles.put(
                        feature.id(),
                        BUILDER.comment(feature.description()).define(feature.id(), feature.defaultEnabled()));
            }

            BUILDER.pop();
        }

        FEATURE_TOGGLES = Map.copyOf(featureToggles);
        SPEC = BUILDER.build();
    }

    private DeepTweaksConfig() {}

    public static boolean isEnabled(FeatureDefinition feature) {
        return isEnabled(feature.id());
    }

    public static boolean isEnabled(String featureId) {
        ModConfigSpec.BooleanValue toggle = FEATURE_TOGGLES.get(featureId);
        if (toggle == null) {
            throw new IllegalArgumentException("Unknown DeepTweaks feature id: " + featureId);
        }
        return toggle.get();
    }

    public static boolean logFeatureSummary() {
        return LOG_FEATURE_SUMMARY.get();
    }

    public static Set<String> featureToggleIds() {
        return FEATURE_TOGGLES.keySet();
    }
}
