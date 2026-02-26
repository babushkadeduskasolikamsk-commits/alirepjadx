package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.util.SparseArray;
import com.google.common.util.concurrent.InterfaceC11763i;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.w8 */
/* loaded from: classes.dex */
public final class C10722w8 implements InterfaceC11763i {

    /* renamed from: a */
    public final /* synthetic */ zzog f32287a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f32288b;

    public C10722w8(C10580na c10580na, zzog zzogVar) {
        this.f32287a = zzogVar;
        Objects.requireNonNull(c10580na);
        this.f32288b = c10580na;
    }

    /* renamed from: a */
    public final void m37660a() {
        C10433e7 c10433e7 = this.f32288b.f31753a;
        SparseArray sparseArrayM37082r = c10433e7.m36905x().m37082r();
        zzog zzogVar = this.f32287a;
        sparseArrayM37082r.put(zzogVar.f32558c, Long.valueOf(zzogVar.f32557b));
        C10496i6 c10496i6M36905x = c10433e7.m36905x();
        int[] iArr = new int[sparseArrayM37082r.size()];
        long[] jArr = new long[sparseArrayM37082r.size()];
        for (int i11 = 0; i11 < sparseArrayM37082r.size(); i11++) {
            iArr[i11] = sparseArrayM37082r.keyAt(i11);
            jArr[i11] = ((Long) sparseArrayM37082r.valueAt(i11)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        c10496i6M36905x.f31798o.m36865b(bundle);
    }

    @Override // com.google.common.util.concurrent.InterfaceC11763i
    public final void onFailure(Throwable th2) {
        C10580na c10580na = this.f32288b;
        c10580na.mo36698h();
        c10580na.m37292Y(false);
        C10433e7 c10433e7 = c10580na.f31753a;
        int iM37296c0 = (c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32361U0) ? c10580na.m37296c0(th2) : 2) - 1;
        if (iM37296c0 == 0) {
            c10433e7.mo36887a().m37583r().m37558c("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", C10687u5.m37575x(c10580na.f31753a.m36883L().m37069q()), C10687u5.m37575x(th2.toString()));
            c10580na.m37294a0(1);
            c10580na.m37323v0().add(this.f32287a);
            return;
        }
        if (iM37296c0 != 1) {
            c10433e7.mo36887a().m37580o().m37558c("registerTriggerAsync failed. Dropping URI. App ID, Throwable", C10687u5.m37575x(c10580na.f31753a.m36883L().m37069q()), th2);
            m37660a();
            c10580na.m37294a0(1);
            c10580na.m37325w0();
            return;
        }
        c10580na.m37323v0().add(this.f32287a);
        if (c10580na.m37293Z() > ((Integer) AbstractC10734x4.f32430x0.m37656b(null)).intValue()) {
            c10580na.m37294a0(1);
            c10433e7.mo36887a().m37583r().m37558c("registerTriggerAsync failed. May try later. App ID, throwable", C10687u5.m37575x(c10580na.f31753a.m36883L().m37069q()), C10687u5.m37575x(th2.toString()));
        } else {
            c10433e7.mo36887a().m37583r().m37559d("registerTriggerAsync failed. App ID, delay in seconds, throwable", C10687u5.m37575x(c10580na.f31753a.m36883L().m37069q()), C10687u5.m37575x(String.valueOf(c10580na.m37293Z())), C10687u5.m37575x(th2.toString()));
            c10580na.m37288U(c10580na.m37293Z());
            int iM37293Z = c10580na.m37293Z();
            c10580na.m37294a0(iM37293Z + iM37293Z);
        }
    }

    @Override // com.google.common.util.concurrent.InterfaceC11763i
    public final void onSuccess(Object obj) {
        C10580na c10580na = this.f32288b;
        c10580na.mo36698h();
        m37660a();
        c10580na.m37292Y(false);
        c10580na.m37294a0(1);
        c10580na.f31753a.mo36887a().m37587v().m37557b("Successfully registered trigger URI", this.f32287a.f32556a);
        c10580na.m37325w0();
    }
}
