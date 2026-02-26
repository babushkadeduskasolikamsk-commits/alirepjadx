package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1898g0;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.i0 */
/* loaded from: classes3.dex */
public final class C1904i0 implements InterfaceC1901h0 {
    /* renamed from: i */
    public static int m8761i(int i11, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        C1898g0 c1898g0 = (C1898g0) obj2;
        int iM8615a = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : mapFieldLite.entrySet()) {
            iM8615a += c1898g0.m8615a(i11, entry.getKey(), entry.getValue());
        }
        return iM8615a;
    }

    /* renamed from: j */
    public static MapFieldLite m8762j(Object obj, Object obj2) {
        MapFieldLite mapFieldLiteMutableCopy = (MapFieldLite) obj;
        MapFieldLite mapFieldLite = (MapFieldLite) obj2;
        if (!mapFieldLite.isEmpty()) {
            if (!mapFieldLiteMutableCopy.isMutable()) {
                mapFieldLiteMutableCopy = mapFieldLiteMutableCopy.mutableCopy();
            }
            mapFieldLiteMutableCopy.mergeFrom(mapFieldLite);
        }
        return mapFieldLiteMutableCopy;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1901h0
    /* renamed from: a */
    public Object mo8637a(Object obj, Object obj2) {
        return m8762j(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1901h0
    /* renamed from: b */
    public C1898g0.a mo8638b(Object obj) {
        return ((C1898g0) obj).m8616c();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1901h0
    /* renamed from: c */
    public Map mo8639c(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1901h0
    /* renamed from: d */
    public Object mo8640d(Object obj) {
        return MapFieldLite.emptyMapField().mutableCopy();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1901h0
    /* renamed from: e */
    public Map mo8641e(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1901h0
    /* renamed from: f */
    public Object mo8642f(Object obj) {
        ((MapFieldLite) obj).makeImmutable();
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1901h0
    /* renamed from: g */
    public int mo8643g(int i11, Object obj, Object obj2) {
        return m8761i(i11, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1901h0
    /* renamed from: h */
    public boolean mo8644h(Object obj) {
        return !((MapFieldLite) obj).isMutable();
    }
}
