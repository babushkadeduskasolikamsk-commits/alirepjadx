package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.md */
/* loaded from: classes.dex */
public final class C9427md implements InterfaceC9410ld {

    /* renamed from: a */
    public static final AbstractC9288e9 f29184a;

    /* renamed from: b */
    public static final AbstractC9288e9 f29185b;

    static {
        C9622y8 c9622y8M36188b = new C9622y8(AbstractC9541t8.m35603a("com.google.android.gms.measurement")).m36187a().m36188b();
        c9622y8M36188b.m36190d("measurement.collection.event_safelist", true);
        f29184a = c9622y8M36188b.m36190d("measurement.service.store_null_safelist", true);
        f29185b = c9622y8M36188b.m36190d("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9410ld
    /* renamed from: c */
    public final boolean mo35150c() {
        return ((Boolean) f29185b.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9410ld
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9410ld
    public final boolean zzb() {
        return ((Boolean) f29184a.m34894d()).booleanValue();
    }
}
