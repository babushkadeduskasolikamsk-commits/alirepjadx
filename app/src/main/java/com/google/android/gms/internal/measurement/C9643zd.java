package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.zd */
/* loaded from: classes.dex */
public final class C9643zd implements InterfaceC9627yd {

    /* renamed from: a */
    public static final AbstractC9288e9 f29491a;

    static {
        C9622y8 c9622y8M36188b = new C9622y8(AbstractC9541t8.m35603a("com.google.android.gms.measurement")).m36187a().m36188b();
        c9622y8M36188b.m36190d("measurement.gbraid_campaign.gbraid.client", true);
        f29491a = c9622y8M36188b.m36190d("measurement.gbraid_campaign.stop_lgclid", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9627yd
    public final boolean zza() {
        return ((Boolean) f29491a.m34894d()).booleanValue();
    }
}
