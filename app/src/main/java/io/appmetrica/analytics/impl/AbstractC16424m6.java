package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ICrashTransformer;

/* renamed from: io.appmetrica.analytics.impl.m6 */
/* loaded from: classes6.dex */
public abstract class AbstractC16424m6 implements InterfaceC16728ya {

    /* renamed from: a */
    public final InterfaceC16399l6 f48134a;

    /* renamed from: b */
    public final ICrashTransformer f48135b;

    /* renamed from: c */
    public final C15644G9 f48136c;

    public AbstractC16424m6(InterfaceC16399l6 interfaceC16399l6, ICrashTransformer iCrashTransformer, C15644G9 c15644g9) {
        this.f48134a = interfaceC16399l6;
        this.f48135b = iCrashTransformer;
        this.f48136c = c15644g9;
    }

    /* renamed from: a */
    public final void m55100a(@Nullable Throwable th2, @NonNull C16020W c16020w) {
        if (this.f48134a.mo53640a(th2)) {
            ICrashTransformer iCrashTransformer = this.f48135b;
            if (iCrashTransformer == null || th2 == null || (th2 = iCrashTransformer.process(th2)) != null) {
                ((C16210dh) this).f47544d.mo54147a().mo53806a(AbstractC15947Sm.m54240a(th2, c16020w, null, (String) this.f48136c.f46148a.m54540a(), (Boolean) this.f48136c.f46149b.m54540a()));
            }
        }
    }

    @VisibleForTesting
    /* renamed from: b */
    public final InterfaceC16399l6 m55101b() {
        return this.f48134a;
    }

    @Nullable
    @VisibleForTesting
    /* renamed from: a */
    public final ICrashTransformer m55099a() {
        return this.f48135b;
    }
}
