package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.ba */
/* loaded from: classes5.dex */
public final class C9238ba {

    /* renamed from: a */
    public final Object f28947a;

    /* renamed from: b */
    public final int f28948b;

    public C9238ba(Object obj, int i11) {
        this.f28947a = obj;
        this.f28948b = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9238ba)) {
            return false;
        }
        C9238ba c9238ba = (C9238ba) obj;
        return this.f28947a == c9238ba.f28947a && this.f28948b == c9238ba.f28948b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f28947a) * 65535) + this.f28948b;
    }
}
