package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.w */
/* loaded from: classes5.dex */
public final class C9581w implements InterfaceC9498r {
    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: c */
    public final String mo34914c() {
        return "undefined";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: d */
    public final Double mo34915d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: e */
    public final Boolean mo34916e() {
        return Boolean.FALSE;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof C9581w;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: f */
    public final Iterator mo34917f() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: k */
    public final InterfaceC9498r mo34919k() {
        return InterfaceC9498r.f29284U;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: l */
    public final InterfaceC9498r mo34920l(String str, C9486q4 c9486q4, List list) {
        throw new IllegalStateException(String.format("Undefined has no function %s", str));
    }
}
