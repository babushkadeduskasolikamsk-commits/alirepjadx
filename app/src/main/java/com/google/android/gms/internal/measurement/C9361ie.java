package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.ie */
/* loaded from: classes.dex */
public final class C9361ie implements InterfaceC9344he {

    /* renamed from: a */
    public static final AbstractC9288e9 f29115a;

    /* renamed from: b */
    public static final AbstractC9288e9 f29116b;

    /* renamed from: c */
    public static final AbstractC9288e9 f29117c;

    /* renamed from: d */
    public static final AbstractC9288e9 f29118d;

    /* renamed from: e */
    public static final AbstractC9288e9 f29119e;

    /* renamed from: f */
    public static final AbstractC9288e9 f29120f;

    static {
        C9622y8 c9622y8M36188b = new C9622y8(AbstractC9541t8.m35603a("com.google.android.gms.measurement")).m36187a().m36188b();
        f29115a = c9622y8M36188b.m36190d("measurement.test.boolean_flag", false);
        f29116b = c9622y8M36188b.m36189c("measurement.test.cached_long_flag", -1L);
        f29117c = c9622y8M36188b.m36191e("measurement.test.double_flag", -3.0d);
        f29118d = c9622y8M36188b.m36189c("measurement.test.int_flag", -2L);
        f29119e = c9622y8M36188b.m36189c("measurement.test.long_flag", -1L);
        f29120f = c9622y8M36188b.m36192f("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9344he
    /* renamed from: c */
    public final double mo35016c() {
        return ((Double) f29117c.m34894d()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9344he
    /* renamed from: d */
    public final long mo35017d() {
        return ((Long) f29118d.m34894d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9344he
    /* renamed from: e */
    public final long mo35018e() {
        return ((Long) f29119e.m34894d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9344he
    /* renamed from: f */
    public final String mo35019f() {
        return (String) f29120f.m34894d();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9344he
    public final boolean zza() {
        return ((Boolean) f29115a.m34894d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9344he
    public final long zzb() {
        return ((Long) f29116b.m34894d()).longValue();
    }
}
