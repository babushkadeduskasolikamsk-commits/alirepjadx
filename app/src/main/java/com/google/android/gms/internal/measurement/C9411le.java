package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.le */
/* loaded from: classes.dex */
public final class C9411le implements InterfaceC9394ke {

    /* renamed from: a */
    public static final AbstractC9288e9 f29164a;

    /* renamed from: b */
    public static final AbstractC9288e9 f29165b;

    /* renamed from: c */
    public static final AbstractC9288e9 f29166c;

    /* renamed from: d */
    public static final AbstractC9288e9 f29167d;

    /* renamed from: e */
    public static final AbstractC9288e9 f29168e;

    /* renamed from: f */
    public static final AbstractC9288e9 f29169f;

    /* renamed from: g */
    public static final AbstractC9288e9 f29170g;

    /* renamed from: h */
    public static final AbstractC9288e9 f29171h;

    static {
        C9622y8 c9622y8M36188b = new C9622y8(AbstractC9541t8.m35603a("com.google.android.gms.measurement")).m36187a().m36188b();
        c9622y8M36188b.m36190d("measurement.rb.attribution.ad_campaign_info", true);
        c9622y8M36188b.m36190d("measurement.rb.attribution.service.bundle_on_backgrounded", true);
        f29164a = c9622y8M36188b.m36190d("measurement.rb.attribution.client2", true);
        f29165b = c9622y8M36188b.m36190d("measurement.rb.attribution.followup1.service", false);
        c9622y8M36188b.m36190d("measurement.rb.attribution.client.get_trigger_uris_async", true);
        f29166c = c9622y8M36188b.m36190d("measurement.rb.attribution.service.trigger_uris_high_priority", true);
        c9622y8M36188b.m36190d("measurement.rb.attribution.index_out_of_bounds_fix", true);
        f29167d = c9622y8M36188b.m36190d("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true);
        f29168e = c9622y8M36188b.m36190d("measurement.rb.attribution.retry_disposition", false);
        f29169f = c9622y8M36188b.m36190d("measurement.rb.attribution.service", true);
        f29170g = c9622y8M36188b.m36190d("measurement.rb.attribution.enable_trigger_redaction", true);
        f29171h = c9622y8M36188b.m36190d("measurement.rb.attribution.uuid_generation", true);
        c9622y8M36188b.m36189c("measurement.id.rb.attribution.retry_disposition", 0L);
        c9622y8M36188b.m36190d("measurement.rb.attribution.improved_retry", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9394ke
    /* renamed from: a */
    public final boolean mo35127a() {
        return ((Boolean) f29170g.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9394ke
    /* renamed from: b */
    public final boolean mo35128b() {
        return ((Boolean) f29171h.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9394ke
    /* renamed from: c */
    public final boolean mo35129c() {
        return ((Boolean) f29165b.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9394ke
    /* renamed from: d */
    public final boolean mo35130d() {
        return ((Boolean) f29166c.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9394ke
    /* renamed from: e */
    public final boolean mo35131e() {
        return ((Boolean) f29167d.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9394ke
    /* renamed from: f */
    public final boolean mo35132f() {
        return ((Boolean) f29168e.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9394ke
    /* renamed from: g */
    public final boolean mo35133g() {
        return ((Boolean) f29169f.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9394ke
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9394ke
    public final boolean zzb() {
        return ((Boolean) f29164a.m34894d()).booleanValue();
    }
}
