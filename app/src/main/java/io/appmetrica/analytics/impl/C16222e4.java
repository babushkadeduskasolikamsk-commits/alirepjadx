package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.e4 */
/* loaded from: classes6.dex */
public final class C16222e4 extends SimpleThreadSafeToggle {

    /* renamed from: a */
    public final C16657ve f47557a;

    public C16222e4(@NotNull C16657ve c16657ve) {
        super(c16657ve.m55520e(), "[ClientApiTrackingStatusToggle]");
        this.f47557a = c16657ve;
    }

    /* renamed from: a */
    public final void m54727a(boolean z11) {
        updateState(z11);
        this.f47557a.m55519d(z11);
    }
}
