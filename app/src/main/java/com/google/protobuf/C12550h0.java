package com.google.protobuf;

import com.google.protobuf.C12544f0;
import java.util.Map;

/* renamed from: com.google.protobuf.h0 */
/* loaded from: classes.dex */
public class C12550h0 implements InterfaceC12547g0 {
    /* renamed from: i */
    public static int m45426i(int i11, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        C12544f0 c12544f0 = (C12544f0) obj2;
        int iM45379a = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : mapFieldLite.entrySet()) {
            iM45379a += c12544f0.m45379a(i11, entry.getKey(), entry.getValue());
        }
        return iM45379a;
    }

    /* renamed from: j */
    public static MapFieldLite m45427j(Object obj, Object obj2) {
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

    @Override // com.google.protobuf.InterfaceC12547g0
    /* renamed from: a */
    public Object mo45407a(Object obj, Object obj2) {
        return m45427j(obj, obj2);
    }

    @Override // com.google.protobuf.InterfaceC12547g0
    /* renamed from: b */
    public C12544f0.a mo45408b(Object obj) {
        return ((C12544f0) obj).m45380c();
    }

    @Override // com.google.protobuf.InterfaceC12547g0
    /* renamed from: c */
    public Map mo45409c(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // com.google.protobuf.InterfaceC12547g0
    /* renamed from: d */
    public Object mo45410d(Object obj) {
        return MapFieldLite.emptyMapField().mutableCopy();
    }

    @Override // com.google.protobuf.InterfaceC12547g0
    /* renamed from: e */
    public Map mo45411e(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // com.google.protobuf.InterfaceC12547g0
    /* renamed from: f */
    public Object mo45412f(Object obj) {
        ((MapFieldLite) obj).makeImmutable();
        return obj;
    }

    @Override // com.google.protobuf.InterfaceC12547g0
    /* renamed from: g */
    public int mo45413g(int i11, Object obj, Object obj2) {
        return m45426i(i11, obj, obj2);
    }

    @Override // com.google.protobuf.InterfaceC12547g0
    /* renamed from: h */
    public boolean mo45414h(Object obj) {
        return !((MapFieldLite) obj).isMutable();
    }
}
