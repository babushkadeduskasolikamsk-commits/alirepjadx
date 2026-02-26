package com.aliexpress.aer.core.mixer.experimental.data.datasource;

import android.os.Bundle;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import kotlin.jvm.internal.Intrinsics;
import s30.C21415i;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.data.datasource.b */
/* loaded from: classes.dex */
public abstract class AbstractC4960b {
    /* renamed from: b */
    public static final MixerArgs m20545b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return C4959a.f17548d.m20542n(bundle);
    }

    /* renamed from: c */
    public static final void m20546c(Bundle bundle, MixerArgs mixerArgs) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(mixerArgs, "mixerArgs");
        C4959a.f17548d.m20543o(bundle, mixerArgs);
    }

    /* renamed from: d */
    public static final void m20547d() {
        C21415i.m68740b().m68743e(new IllegalStateException("MixerArgs invalid"));
    }
}
