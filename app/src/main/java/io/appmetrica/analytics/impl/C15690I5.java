package io.appmetrica.analytics.impl;

import android.app.Activity;

/* renamed from: io.appmetrica.analytics.impl.I5 */
/* loaded from: classes6.dex */
public final class C15690I5 implements InterfaceC16467o {

    /* renamed from: a */
    public final /* synthetic */ C15715J5 f46232a;

    public C15690I5(C15715J5 c15715j5) {
        this.f46232a = c15715j5;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16467o
    /* renamed from: a */
    public final void mo53879a(Activity activity, EnumC16442n enumC16442n) {
        int iOrdinal = enumC16442n.ordinal();
        if (iOrdinal == 1) {
            this.f46232a.f46311b.resumeSession();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.f46232a.f46311b.pauseSession();
        }
    }
}
