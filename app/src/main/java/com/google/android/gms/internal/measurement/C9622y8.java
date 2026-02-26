package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.base.InterfaceC11259g;

/* renamed from: com.google.android.gms.internal.measurement.y8 */
/* loaded from: classes5.dex */
public final class C9622y8 {

    /* renamed from: a */
    public final Uri f29467a;

    /* renamed from: b */
    public final String f29468b;

    /* renamed from: c */
    public final String f29469c;

    /* renamed from: d */
    public final boolean f29470d;

    /* renamed from: e */
    public final boolean f29471e;

    public C9622y8(String str, Uri uri, String str2, String str3, boolean z11, boolean z12, boolean z13, boolean z14, InterfaceC11259g interfaceC11259g) {
        this.f29467a = uri;
        this.f29468b = "";
        this.f29469c = "";
        this.f29470d = z11;
        this.f29471e = z13;
    }

    /* renamed from: a */
    public final C9622y8 m36187a() {
        String str = this.f29468b;
        if (str.isEmpty()) {
            return new C9622y8(null, this.f29467a, str, this.f29469c, true, false, this.f29471e, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    /* renamed from: b */
    public final C9622y8 m36188b() {
        return new C9622y8(null, this.f29467a, this.f29468b, this.f29469c, this.f29470d, false, true, false, null);
    }

    /* renamed from: c */
    public final AbstractC9288e9 m36189c(String str, long j11) {
        Long lValueOf = Long.valueOf(j11);
        Object obj = AbstractC9288e9.f29009g;
        return new C9558u8(this, str, lValueOf, true);
    }

    /* renamed from: d */
    public final AbstractC9288e9 m36190d(String str, boolean z11) {
        Boolean boolValueOf = Boolean.valueOf(z11);
        Object obj = AbstractC9288e9.f29009g;
        return new C9574v8(this, str, boolValueOf, true);
    }

    /* renamed from: e */
    public final AbstractC9288e9 m36191e(String str, double d11) {
        Double dValueOf = Double.valueOf(-3.0d);
        Object obj = AbstractC9288e9.f29009g;
        return new C9590w8(this, "measurement.test.double_flag", dValueOf, true);
    }

    /* renamed from: f */
    public final AbstractC9288e9 m36192f(String str, String str2) {
        Object obj = AbstractC9288e9.f29009g;
        return new C9606x8(this, str, str2, true);
    }

    public C9622y8(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
