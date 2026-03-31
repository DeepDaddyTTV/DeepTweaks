package tv.deepdaddyttv.deeptweaks.feature;

import java.util.Objects;
import java.util.regex.Pattern;

public record FeatureDefinition(String id, String displayName, String description, boolean defaultEnabled) {
    private static final Pattern ID_PATTERN = Pattern.compile("[a-z][a-z0-9_]{1,63}");

    public FeatureDefinition {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(displayName, "displayName");
        Objects.requireNonNull(description, "description");

        if (!ID_PATTERN.matcher(id).matches()) {
            throw new IllegalArgumentException("Feature ids must match " + ID_PATTERN.pattern() + ": " + id);
        }
    }
}
