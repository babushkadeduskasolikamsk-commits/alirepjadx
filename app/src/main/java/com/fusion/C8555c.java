package com.fusion;

import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.c */
/* loaded from: classes.dex */
public final class C8555c implements InterfaceC8680f {

    /* renamed from: a */
    public final HashMap f26556a;

    public C8555c(Map map) {
        HashMap map2 = new HashMap();
        this.f26556a = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: b */
    public Object mo32411b(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.f26556a.get(key);
        if (obj != null) {
            Intrinsics.checkNotNullExpressionValue(obj, "requireNotNull(...)");
            return obj;
        }
        throw new IllegalArgumentException(("Extension for " + key + " is not registered.").toString());
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: d */
    public void mo32413d(Object key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.f26556a.put(key, obj);
    }

    /* renamed from: j */
    public final Map m32445j() {
        return this.f26556a.isEmpty() ? MapsKt.emptyMap() : this.f26556a;
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: k */
    public void mo32419k(Object key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (Intrinsics.areEqual(this.f26556a.get(key), obj)) {
            this.f26556a.remove(key);
        }
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: o */
    public void mo32423o(Object key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Object obj2 = this.f26556a.get(key);
        if (obj2 == null || Intrinsics.areEqual(obj2, obj)) {
            this.f26556a.put(key, obj);
            return;
        }
        throw new IllegalArgumentException(("The another extension is already registered with the key = " + key).toString());
    }

    @Override // com.fusion.InterfaceC8680f
    /* renamed from: r */
    public Object mo32426r(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f26556a.get(key);
    }

    public /* synthetic */ C8555c(Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : map);
    }
}
