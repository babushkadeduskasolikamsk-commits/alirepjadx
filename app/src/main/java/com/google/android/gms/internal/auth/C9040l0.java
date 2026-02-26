package com.google.android.gms.internal.auth;

import android.net.Uri;

/* renamed from: com.google.android.gms.internal.auth.l0 */
/* loaded from: classes5.dex */
public final class C9040l0 {

    /* renamed from: a */
    public final String f28659a;

    /* renamed from: b */
    public final Uri f28660b;

    /* renamed from: c */
    public final String f28661c;

    /* renamed from: d */
    public final String f28662d;

    /* renamed from: e */
    public final boolean f28663e;

    /* renamed from: f */
    public final boolean f28664f;

    /* renamed from: g */
    public final boolean f28665g;

    /* renamed from: h */
    public final boolean f28666h;

    public C9040l0(String str, Uri uri, String str2, String str3, boolean z11, boolean z12, boolean z13, boolean z14, InterfaceC9075s0 interfaceC9075s0) {
        this.f28659a = null;
        this.f28660b = uri;
        this.f28661c = "";
        this.f28662d = "";
        this.f28663e = z11;
        this.f28664f = false;
        this.f28665g = z13;
        this.f28666h = false;
    }

    /* renamed from: a */
    public final C9040l0 m34440a() {
        return new C9040l0(null, this.f28660b, this.f28661c, this.f28662d, this.f28663e, false, true, false, null);
    }

    /* renamed from: b */
    public final C9040l0 m34441b() {
        if (this.f28661c.isEmpty()) {
            return new C9040l0(null, this.f28660b, this.f28661c, this.f28662d, true, false, this.f28665g, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    /* renamed from: c */
    public final AbstractC9060p0 m34442c(String str, double d11) {
        return new C9028j0(this, str, Double.valueOf(0.0d), true);
    }

    /* renamed from: d */
    public final AbstractC9060p0 m34443d(String str, long j11) {
        return new C9016h0(this, str, Long.valueOf(j11), true);
    }

    /* renamed from: e */
    public final AbstractC9060p0 m34444e(String str, boolean z11) {
        return new C9022i0(this, str, Boolean.valueOf(z11), true);
    }

    /* renamed from: f */
    public final AbstractC9060p0 m34445f(String str, Object obj, C8978a4 c8978a4) {
        return new C9034k0(this, "getTokenRefactor__blocked_packages", obj, true, c8978a4, null);
    }

    public C9040l0(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
