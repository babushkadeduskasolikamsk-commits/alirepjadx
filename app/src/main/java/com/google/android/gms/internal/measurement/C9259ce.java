package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.ce */
/* loaded from: classes.dex */
public final class C9259ce implements InterfaceC9242be {

    /* renamed from: a */
    public static final AbstractC9288e9 f28972a;

    static {
        C9622y8 c9622y8M36188b = new C9622y8(AbstractC9541t8.m35603a("com.google.android.gms.measurement")).m36187a().m36188b();
        c9622y8M36188b.m36190d("measurement.gmscore_feature_tracking", true);
        f28972a = c9622y8M36188b.m36190d("measurement.gmscore_client_telemetry", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9242be
    public final boolean zza() {
        return ((Boolean) f28972a.m34894d()).booleanValue();
    }
}
