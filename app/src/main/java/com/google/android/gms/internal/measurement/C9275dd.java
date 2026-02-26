package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.dd */
/* loaded from: classes.dex */
public final class C9275dd implements InterfaceC9258cd {

    /* renamed from: a */
    public static final AbstractC9288e9 f28997a;

    /* renamed from: b */
    public static final AbstractC9288e9 f28998b;

    static {
        C9622y8 c9622y8M36188b = new C9622y8(AbstractC9541t8.m35603a("com.google.android.gms.measurement")).m36187a().m36188b();
        c9622y8M36188b.m36190d("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        c9622y8M36188b.m36190d("measurement.set_default_event_parameters_with_backfill.service", true);
        c9622y8M36188b.m36189c("measurement.id.set_default_event_parameters.fix_service_request_ordering", 0L);
        f28997a = c9622y8M36188b.m36190d("measurement.set_default_event_parameters.fix_app_update_logging", true);
        f28998b = c9622y8M36188b.m36190d("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        c9622y8M36188b.m36190d("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9258cd
    public final boolean zza() {
        return ((Boolean) f28997a.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9258cd
    public final boolean zzb() {
        return ((Boolean) f28998b.m34894d()).booleanValue();
    }
}
