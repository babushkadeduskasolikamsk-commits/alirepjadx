package com.google.crypto.tink.shaded.protobuf;

import android.support.v4.media.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.AbstractC11868d0;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.crypto.tink.shaded.protobuf.f0 */
/* loaded from: classes.dex */
public class C11874f0 implements InterfaceC11871e0 {
    /* renamed from: i */
    public static int m42450i(int i11, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        AbstractC0272a.m854a(obj2);
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        Iterator it = mapFieldLite.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    /* renamed from: j */
    public static MapFieldLite m42451j(Object obj, Object obj2) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11871e0
    /* renamed from: a */
    public Object mo42425a(Object obj, Object obj2) {
        return m42451j(obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11871e0
    /* renamed from: b */
    public AbstractC11868d0.a mo42426b(Object obj) {
        AbstractC0272a.m854a(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11871e0
    /* renamed from: c */
    public Map mo42427c(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11871e0
    /* renamed from: d */
    public Object mo42428d(Object obj) {
        return MapFieldLite.emptyMapField().mutableCopy();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11871e0
    /* renamed from: e */
    public Map mo42429e(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11871e0
    /* renamed from: f */
    public Object mo42430f(Object obj) {
        ((MapFieldLite) obj).makeImmutable();
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11871e0
    /* renamed from: g */
    public int mo42431g(int i11, Object obj, Object obj2) {
        return m42450i(i11, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11871e0
    /* renamed from: h */
    public boolean mo42432h(Object obj) {
        return !((MapFieldLite) obj).isMutable();
    }
}
