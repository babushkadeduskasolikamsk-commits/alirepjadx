package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.s */
/* loaded from: classes5.dex */
public final class C9515s implements InterfaceC9498r {

    /* renamed from: a */
    public final String f29312a;

    /* renamed from: b */
    public final ArrayList f29313b;

    public C9515s(String str, List list) {
        this.f29312a = str;
        ArrayList arrayList = new ArrayList();
        this.f29313b = arrayList;
        arrayList.addAll(list);
    }

    /* renamed from: a */
    public final String m35537a() {
        return this.f29312a;
    }

    /* renamed from: b */
    public final ArrayList m35538b() {
        return this.f29313b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: c */
    public final String mo34914c() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: d */
    public final Double mo34915d() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: e */
    public final Boolean mo34916e() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9515s)) {
            return false;
        }
        C9515s c9515s = (C9515s) obj;
        String str = this.f29312a;
        if (str == null ? c9515s.f29312a == null : str.equals(c9515s.f29312a)) {
            return this.f29313b.equals(c9515s.f29313b);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: f */
    public final Iterator mo34917f() {
        return null;
    }

    public final int hashCode() {
        String str = this.f29312a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f29313b.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: k */
    public final InterfaceC9498r mo34919k() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: l */
    public final InterfaceC9498r mo34920l(String str, C9486q4 c9486q4, List list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }
}
