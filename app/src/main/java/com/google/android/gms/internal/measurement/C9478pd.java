package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.pd */
/* loaded from: classes.dex */
public final class C9478pd implements InterfaceC9461od {

    /* renamed from: a */
    public static final AbstractC9288e9 f29261a;

    /* renamed from: b */
    public static final AbstractC9288e9 f29262b;

    /* renamed from: c */
    public static final AbstractC9288e9 f29263c;

    static {
        C9622y8 c9622y8M36188b = new C9622y8(AbstractC9541t8.m35603a("com.google.android.gms.measurement")).m36187a().m36188b();
        c9622y8M36188b.m36190d("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f29261a = c9622y8M36188b.m36190d("measurement.audience.refresh_event_count_filters_timestamp", false);
        f29262b = c9622y8M36188b.m36190d("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f29263c = c9622y8M36188b.m36190d("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9461od
    /* renamed from: c */
    public final boolean mo35390c() {
        return ((Boolean) f29262b.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9461od
    /* renamed from: d */
    public final boolean mo35391d() {
        return ((Boolean) f29263c.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9461od
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9461od
    public final boolean zzb() {
        return ((Boolean) f29261a.m34894d()).booleanValue();
    }
}
