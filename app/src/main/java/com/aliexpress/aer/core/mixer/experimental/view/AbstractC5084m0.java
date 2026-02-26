package com.aliexpress.aer.core.mixer.experimental.view;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.m0 */
/* loaded from: classes.dex */
public abstract class AbstractC5084m0 {
    /* renamed from: a */
    public static final String m20905a(MixerArgs mixerArgs) {
        Intrinsics.checkNotNullParameter(mixerArgs, "<this>");
        String path = mixerArgs.getPath();
        if (path != null) {
            return new Regex("^/?mobile-layout/").replace(path, "");
        }
        return null;
    }
}
