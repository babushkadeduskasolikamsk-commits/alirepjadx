package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.ef */
/* loaded from: classes.dex */
public final class C9294ef implements InterfaceC9277df {

    /* renamed from: a */
    public static final AbstractC9288e9 f29030a;

    /* renamed from: b */
    public static final AbstractC9288e9 f29031b;

    static {
        C9622y8 c9622y8M36188b = new C9622y8(AbstractC9541t8.m35603a("com.google.android.gms.measurement")).m36187a().m36188b();
        f29030a = c9622y8M36188b.m36190d("measurement.tcf.consent_fix", false);
        c9622y8M36188b.m36190d("measurement.tcf.client", true);
        f29031b = c9622y8M36188b.m36190d("measurement.tcf.empty_pref_fix", true);
        c9622y8M36188b.m36189c("measurement.id.tcf", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9277df
    public final boolean zza() {
        return ((Boolean) f29030a.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9277df
    public final boolean zzb() {
        return ((Boolean) f29031b.m34894d()).booleanValue();
    }
}
