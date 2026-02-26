package ru.aliexpress.mixer.experimental.components.fusion;

import android.view.View;
import android.view.ViewGroup;
import ce0.AbstractC3674b;
import he0.C15110a;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.MixerView;

/* renamed from: ru.aliexpress.mixer.experimental.components.fusion.a */
/* loaded from: classes3.dex */
public abstract class AbstractC20911a {
    /* renamed from: a */
    public final void m66982a(View view, String widgetId) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        AbstractC3674b.m15893a(view, widgetId);
    }

    /* renamed from: b */
    public View m66983b(ViewGroup parent, MixerView mixerView) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        return mo52848c(parent, mixerView, C15110a.f44711e.m52807a());
    }

    /* renamed from: c */
    public abstract View mo52848c(ViewGroup viewGroup, MixerView mixerView, C15110a c15110a);
}
