package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.h9 */
/* loaded from: classes5.dex */
public final class RunnableC10483h9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f31754a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f31755b;

    public RunnableC10483h9(C10580na c10580na, long j11) {
        this.f31754a = j11;
        Objects.requireNonNull(c10580na);
        this.f31755b = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10580na c10580na = this.f31755b;
        c10580na.mo36698h();
        c10580na.m36686j();
        C10433e7 c10433e7 = c10580na.f31753a;
        c10433e7.mo36887a().m37587v().m37556a("Resetting analytics data (FE)");
        C10433e7 c10433e72 = c10580na.f31753a;
        C10471gd c10471gdM36907z = c10433e72.m36907z();
        c10471gdM36907z.mo36698h();
        c10471gdM36907z.f31703f.m36858c();
        c10433e72.m36883L().m37068p();
        boolean z11 = !c10580na.f31753a.m36893g();
        C10496i6 c10496i6M36905x = c10433e7.m36905x();
        c10496i6M36905x.f31789f.m36934b(this.f31754a);
        C10433e7 c10433e73 = c10496i6M36905x.f31753a;
        if (!TextUtils.isEmpty(c10433e73.m36905x().f31806w.m37057a())) {
            c10496i6M36905x.f31806w.m37058b(null);
        }
        c10496i6M36905x.f31800q.m36934b(0L);
        c10496i6M36905x.f31801r.m36934b(0L);
        if (!c10433e73.m36904w().m37146L()) {
            c10496i6M36905x.m37089y(z11);
        }
        c10496i6M36905x.f31807x.m37058b(null);
        c10496i6M36905x.f31808y.m36934b(0L);
        c10496i6M36905x.f31809z.m36865b(null);
        c10433e72.m36881J().m37381p();
        c10433e72.m36907z().f31702e.m36935a();
        c10580na.f31983s = z11;
        c10433e72.m36881J().m37382q(new AtomicReference());
    }
}
