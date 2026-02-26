package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import d00.AbstractC13919p;
import d00.C13925r;
import d00.InterfaceC13922q;
import i10.InterfaceC15262f;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.google.android.gms.measurement.internal.q5 */
/* loaded from: classes5.dex */
public final class C10623q5 {

    /* renamed from: d */
    public static C10623q5 f32064d;

    /* renamed from: a */
    public final C10433e7 f32065a;

    /* renamed from: b */
    public final InterfaceC13922q f32066b;

    /* renamed from: c */
    public final AtomicLong f32067c = new AtomicLong(-1);

    public C10623q5(Context context, C10433e7 c10433e7) {
        this.f32066b = AbstractC13919p.m49353b(context, C13925r.m49359a().m49362b("measurement:api").m49361a());
        this.f32065a = c10433e7;
    }

    /* renamed from: a */
    public static C10623q5 m37461a(C10433e7 c10433e7) {
        if (f32064d == null) {
            f32064d = new C10623q5(c10433e7.mo36890d(), c10433e7);
        }
        return f32064d;
    }

    /* renamed from: b */
    public final synchronized void m37462b(int i11, int i12, long j11, long j12, int i13) {
        final long jElapsedRealtime = this.f32065a.mo36891e().elapsedRealtime();
        AtomicLong atomicLong = this.f32067c;
        if (atomicLong.get() != -1 && jElapsedRealtime - atomicLong.get() <= 1800000) {
            return;
        }
        this.f32066b.mo49354c(new TelemetryData(0, Arrays.asList(new MethodInvocation(36301, i12, 0, j11, j12, null, null, 0, i13)))).mo37721e(new InterfaceC15262f() { // from class: com.google.android.gms.measurement.internal.p5
            @Override // i10.InterfaceC15262f
            public final /* synthetic */ void onFailure(Exception exc) {
                this.f32036a.m37463c(jElapsedRealtime, exc);
            }
        });
    }

    /* renamed from: c */
    public final /* synthetic */ void m37463c(long j11, Exception exc) {
        this.f32067c.set(j11);
    }
}
