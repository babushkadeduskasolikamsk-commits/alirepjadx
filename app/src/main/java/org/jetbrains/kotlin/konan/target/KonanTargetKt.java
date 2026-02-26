package org.jetbrains.kotlin.konan.target;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, m57991d2 = {"DEPRECATED_TARGET_MESSAGE", "", "DEPRECATION_LINK", "REMOVED_TARGET_MESSAGE", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class KonanTargetKt {

    @NotNull
    public static final String DEPRECATED_TARGET_MESSAGE = "Target is no longer available. See: https://kotl.in/native-targets-tiers";

    @NotNull
    private static final String DEPRECATION_LINK = "https://kotl.in/native-targets-tiers";

    @NotNull
    public static final String REMOVED_TARGET_MESSAGE = "The support for this target and related APIs (Family, Architecture, etc.) has been removed from Kotlin. This specific API is kept solely to provide a readable error message. Usages of this API can be safely removed from your code.\nRefer to https://kotl.in/native-targets-support for details on currently supported targets";
}
