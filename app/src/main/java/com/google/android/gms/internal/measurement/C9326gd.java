package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.gd */
/* loaded from: classes.dex */
public final class C9326gd implements InterfaceC9309fd {

    /* renamed from: a */
    public static final AbstractC9288e9 f29071a;

    /* renamed from: b */
    public static final AbstractC9288e9 f29072b;

    static {
        C9622y8 c9622y8M36188b = new C9622y8(AbstractC9541t8.m35603a("com.google.android.gms.measurement")).m36187a().m36188b();
        f29071a = c9622y8M36188b.m36190d("measurement.set_default_event_parameters_propagate_clear.client.dev", true);
        f29072b = c9622y8M36188b.m36190d("measurement.set_default_event_parameters_propagate_clear.service", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9309fd
    public final boolean zza() {
        return ((Boolean) f29071a.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9309fd
    public final boolean zzb() {
        return ((Boolean) f29072b.m34894d()).booleanValue();
    }
}
