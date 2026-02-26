package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.impl.Qc */
/* loaded from: classes6.dex */
public final class C15890Qc extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15913Rc f46738a;

    /* renamed from: b */
    public final /* synthetic */ String f46739b;

    /* renamed from: c */
    public final /* synthetic */ byte[] f46740c;

    public C15890Qc(C15913Rc c15913Rc, String str, byte[] bArr) {
        this.f46738a = c15913Rc;
        this.f46739b = str;
        this.f46740c = bArr;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f46738a.f46781b.getClass();
        C16543r0 c16543r0 = C16543r0.f48449f;
        Intrinsics.checkNotNull(c16543r0);
        C16080Yb c16080YbMo55421h = c16543r0.m55300i().mo55421h();
        Intrinsics.checkNotNull(c16080YbMo55421h);
        c16080YbMo55421h.f47137a.setSessionExtra(this.f46739b, this.f46740c);
    }
}
