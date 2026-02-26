package p025av;

import bv.AbstractC3455a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import p027b.C3124a;

/* renamed from: av.b */
/* loaded from: classes4.dex */
public final class C3092b implements InterfaceC3099i, InterfaceC3100j {
    /* renamed from: c */
    public static Collection m14454c(Class cls, Type type) {
        if (cls == AbstractCollection.class) {
            return new ArrayList();
        }
        if (cls.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (cls.isAssignableFrom(LinkedHashSet.class)) {
            return new LinkedHashSet();
        }
        if (cls.isAssignableFrom(TreeSet.class)) {
            return new TreeSet();
        }
        if (cls.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        if (cls.isAssignableFrom(EnumSet.class)) {
            return EnumSet.noneOf((Class) (type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class));
        }
        try {
            return (Collection) cls.newInstance();
        } catch (Exception unused) {
            throw new IllegalArgumentException("create instane error, class " + cls.getName());
        }
    }

    @Override // p025av.InterfaceC3100j
    /* renamed from: a */
    public final Object mo14451a(Object obj) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC3096f.m14458b(it.next()));
        }
        return arrayList;
    }

    @Override // p025av.InterfaceC3099i
    /* renamed from: b */
    public final Object mo14453b(Object obj, Type type) {
        if (!obj.getClass().equals(C3124a.class)) {
            return null;
        }
        C3124a c3124a = (C3124a) obj;
        Collection collectionM14454c = m14454c(AbstractC3455a.m15351a(type), type);
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalArgumentException("Does not support the implement for generics.");
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        for (int i11 = 0; i11 < c3124a.f11345a.size(); i11++) {
            collectionM14454c.add(AbstractC3095e.m14455a(c3124a.m14557a(i11), type2));
        }
        return collectionM14454c;
    }

    @Override // p025av.InterfaceC3099i, p025av.InterfaceC3100j
    /* renamed from: a */
    public final boolean mo14452a(Class cls) {
        return Collection.class.isAssignableFrom(cls);
    }
}
