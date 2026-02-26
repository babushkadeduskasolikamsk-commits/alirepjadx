package p025av;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import p027b.C3124a;

/* renamed from: av.k */
/* loaded from: classes4.dex */
public final class C3101k implements InterfaceC3099i {
    @Override // p025av.InterfaceC3099i, p025av.InterfaceC3100j
    /* renamed from: a */
    public final boolean mo14452a(Class cls) {
        return Set.class.isAssignableFrom(cls);
    }

    @Override // p025av.InterfaceC3099i
    /* renamed from: b */
    public final Object mo14453b(Object obj, Type type) {
        if (!obj.getClass().equals(C3124a.class)) {
            return null;
        }
        C3124a c3124a = (C3124a) obj;
        HashSet hashSet = new HashSet();
        Class cls = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class;
        for (int i11 = 0; i11 < c3124a.f11345a.size(); i11++) {
            hashSet.add(AbstractC3095e.m14455a(c3124a.m14557a(i11), cls));
        }
        return hashSet;
    }
}
