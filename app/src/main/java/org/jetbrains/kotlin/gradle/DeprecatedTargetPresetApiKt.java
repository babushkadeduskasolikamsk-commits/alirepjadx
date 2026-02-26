package org.jetbrains.kotlin.gradle;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m57991d2 = {"PRESETS_API_IS_DEPRECATED_MESSAGE", "", "PRESETS_DEPRECATION_MESSAGE_SUFFIX", "PRESETS_DEPRECATION_SOLUTION", "PRESETS_DEPRECATION_URL", "PRESETS_DEPRECATION_URL_PREFIX", "kotlin-gradle-plugin-annotations"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class DeprecatedTargetPresetApiKt {

    @NotNull
    public static final String PRESETS_API_IS_DEPRECATED_MESSAGE = "The presets API is deprecated and will be removed in 2.2.0 releases.";

    @NotNull
    public static final String PRESETS_DEPRECATION_MESSAGE_SUFFIX = "API is deprecated and will be removed in 2.2.0 releases.";

    @NotNull
    public static final String PRESETS_DEPRECATION_SOLUTION = "Migrate to built-in target DSL - for example, use 'jvm()' instead of 'fromPreset(Jvm)'";

    @NotNull
    public static final String PRESETS_DEPRECATION_URL = "https://kotl.in/target-configuration";

    @NotNull
    public static final String PRESETS_DEPRECATION_URL_PREFIX = "Learn how to configure targets at:";
}
