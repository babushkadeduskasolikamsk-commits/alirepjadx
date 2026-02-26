package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.h */
/* loaded from: classes5.dex */
public final class C9329h implements InterfaceC9498r {

    /* renamed from: a */
    public final InterfaceC9498r f29075a;

    /* renamed from: b */
    public final String f29076b;

    public C9329h(String str) {
        this.f29075a = InterfaceC9498r.f29284U;
        this.f29076b = str;
    }

    /* renamed from: a */
    public final InterfaceC9498r m34970a() {
        return this.f29075a;
    }

    /* renamed from: b */
    public final String m34971b() {
        return this.f29076b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: c */
    public final String mo34914c() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: d */
    public final Double mo34915d() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: e */
    public final Boolean mo34916e() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9329h)) {
            return false;
        }
        C9329h c9329h = (C9329h) obj;
        return this.f29076b.equals(c9329h.f29076b) && this.f29075a.equals(c9329h.f29075a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: f */
    public final Iterator mo34917f() {
        return null;
    }

    public final int hashCode() {
        return (this.f29076b.hashCode() * 31) + this.f29075a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: k */
    public final InterfaceC9498r mo34919k() {
        return new C9329h(this.f29076b, this.f29075a.mo34919k());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: l */
    public final InterfaceC9498r mo34920l(String str, C9486q4 c9486q4, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public C9329h(String str, InterfaceC9498r interfaceC9498r) {
        this.f29075a = interfaceC9498r;
        this.f29076b = str;
    }
}
