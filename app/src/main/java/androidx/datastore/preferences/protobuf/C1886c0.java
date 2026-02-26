package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;
import java.util.List;

/* renamed from: androidx.datastore.preferences.protobuf.c0 */
/* loaded from: classes3.dex */
public final class C1886c0 implements InterfaceC1883b0 {
    /* renamed from: d */
    public static AbstractC1933w.d m8458d(Object obj, long j11) {
        return (AbstractC1933w.d) AbstractC1908j1.m8840G(obj, j11);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1883b0
    /* renamed from: a */
    public void mo8451a(Object obj, long j11) {
        m8458d(obj, j11).mo8456h();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1883b0
    /* renamed from: b */
    public void mo8452b(Object obj, Object obj2, long j11) {
        AbstractC1933w.d dVarM8458d = m8458d(obj, j11);
        AbstractC1933w.d dVarM8458d2 = m8458d(obj2, j11);
        int size = dVarM8458d.size();
        int size2 = dVarM8458d2.size();
        if (size > 0 && size2 > 0) {
            if (!dVarM8458d.mo8457j()) {
                dVarM8458d = dVarM8458d.mo9083a(size2 + size);
            }
            dVarM8458d.addAll(dVarM8458d2);
        }
        if (size > 0) {
            dVarM8458d2 = dVarM8458d;
        }
        AbstractC1908j1.m8856W(obj, j11, dVarM8458d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1883b0
    /* renamed from: c */
    public List mo8453c(Object obj, long j11) {
        AbstractC1933w.d dVarM8458d = m8458d(obj, j11);
        if (dVarM8458d.mo8457j()) {
            return dVarM8458d;
        }
        int size = dVarM8458d.size();
        AbstractC1933w.d dVarMo9083a = dVarM8458d.mo9083a(size == 0 ? 10 : size * 2);
        AbstractC1908j1.m8856W(obj, j11, dVarMo9083a);
        return dVarMo9083a;
    }
}
