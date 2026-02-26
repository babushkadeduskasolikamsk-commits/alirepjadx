package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.k */
/* loaded from: classes5.dex */
public abstract class AbstractC9379k implements InterfaceC9498r, InterfaceC9430n {

    /* renamed from: a */
    public final String f29136a;

    /* renamed from: b */
    public final Map f29137b = new HashMap();

    public AbstractC9379k(String str) {
        this.f29136a = str;
    }

    /* renamed from: a */
    public abstract InterfaceC9498r mo34726a(C9486q4 c9486q4, List list);

    @Override // com.google.android.gms.internal.measurement.InterfaceC9430n
    /* renamed from: b */
    public final InterfaceC9498r mo34913b(String str) {
        Map map = this.f29137b;
        return map.containsKey(str) ? (InterfaceC9498r) map.get(str) : InterfaceC9498r.f29284U;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: c */
    public final String mo34914c() {
        return this.f29136a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: d */
    public final Double mo34915d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: e */
    public final Boolean mo34916e() {
        return Boolean.TRUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC9379k)) {
            return false;
        }
        AbstractC9379k abstractC9379k = (AbstractC9379k) obj;
        String str = this.f29136a;
        if (str != null) {
            return str.equals(abstractC9379k.f29136a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: f */
    public final Iterator mo34917f() {
        return AbstractC9413m.m35152b(this.f29137b);
    }

    /* renamed from: g */
    public final String m35073g() {
        return this.f29136a;
    }

    public final int hashCode() {
        String str = this.f29136a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9430n
    /* renamed from: i */
    public final void mo34918i(String str, InterfaceC9498r interfaceC9498r) {
        if (interfaceC9498r == null) {
            this.f29137b.remove(str);
        } else {
            this.f29137b.put(str, interfaceC9498r);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: k */
    public InterfaceC9498r mo34919k() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: l */
    public final InterfaceC9498r mo34920l(String str, C9486q4 c9486q4, List list) {
        return "toString".equals(str) ? new C9565v(this.f29136a) : AbstractC9413m.m35151a(this, new C9565v(str), c9486q4, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9430n
    /* renamed from: o */
    public final boolean mo34921o(String str) {
        return this.f29137b.containsKey(str);
    }
}
