package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.g */
/* loaded from: classes5.dex */
public final class C9312g implements InterfaceC9498r {

    /* renamed from: a */
    public final boolean f29052a;

    public C9312g(Boolean bool) {
        this.f29052a = bool == null ? false : bool.booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: c */
    public final String mo34914c() {
        return Boolean.toString(this.f29052a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: d */
    public final Double mo34915d() {
        return Double.valueOf(true != this.f29052a ? 0.0d : 1.0d);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: e */
    public final Boolean mo34916e() {
        return Boolean.valueOf(this.f29052a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9312g) && this.f29052a == ((C9312g) obj).f29052a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: f */
    public final Iterator mo34917f() {
        return null;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f29052a).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: k */
    public final InterfaceC9498r mo34919k() {
        return new C9312g(Boolean.valueOf(this.f29052a));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: l */
    public final InterfaceC9498r mo34920l(String str, C9486q4 c9486q4, List list) {
        if ("toString".equals(str)) {
            return new C9565v(Boolean.toString(this.f29052a));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(this.f29052a), str));
    }

    public final String toString() {
        return String.valueOf(this.f29052a);
    }
}
