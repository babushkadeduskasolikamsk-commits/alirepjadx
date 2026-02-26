package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;
import java.util.concurrent.Callable;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.yd */
/* loaded from: classes5.dex */
public final class CallableC10759yd implements Callable {

    /* renamed from: a */
    public final /* synthetic */ zzr f32503a;

    /* renamed from: b */
    public final /* synthetic */ C10472ge f32504b;

    public CallableC10759yd(C10472ge c10472ge, zzr zzrVar) {
        this.f32503a = zzrVar;
        Objects.requireNonNull(c10472ge);
        this.f32504b = c10472ge;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        zzr zzrVar = this.f32503a;
        String str = (String) AbstractC13910m.m49335l(zzrVar.f32580a);
        C10472ge c10472ge = this.f32504b;
        C10546l8 c10546l8M37019g = c10472ge.m37019g(str);
        zzjj zzjjVar = zzjj.ANALYTICS_STORAGE;
        if (c10546l8M37019g.m37203o(zzjjVar) && C10546l8.m37191f(zzrVar.f32598s, 100).m37203o(zzjjVar)) {
            return c10472ge.m37034n0(zzrVar).m36813p0();
        }
        c10472ge.mo36887a().m37588w().m37556a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
