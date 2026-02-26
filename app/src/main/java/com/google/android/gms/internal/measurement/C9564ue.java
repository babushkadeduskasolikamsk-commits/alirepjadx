package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.ue */
/* loaded from: classes.dex */
public final class C9564ue implements InterfaceC9547te {

    /* renamed from: a */
    public static final AbstractC9288e9 f29349a;

    static {
        C9622y8 c9622y8M36188b = new C9622y8(AbstractC9541t8.m35603a("com.google.android.gms.measurement")).m36187a().m36188b();
        f29349a = c9622y8M36188b.m36190d("measurement.session_stitching_token_enabled", false);
        c9622y8M36188b.m36190d("measurement.link_sst_to_sid", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9547te
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9547te
    public final boolean zzb() {
        return ((Boolean) f29349a.m34894d()).booleanValue();
    }
}
