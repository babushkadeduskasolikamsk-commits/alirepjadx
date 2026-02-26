package p025av;

import bv.AbstractC3455a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentMap;
import p027b.C3125b;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: av.h */
/* loaded from: classes4.dex */
public final class C3098h implements InterfaceC3099i, InterfaceC3100j {
    /* renamed from: c */
    public static Map m14459c(Type type) {
        while (type != Properties.class) {
            if (type == Hashtable.class) {
                return new Hashtable();
            }
            if (type == IdentityHashMap.class) {
                return new IdentityHashMap();
            }
            if (type == SortedMap.class || type == TreeMap.class) {
                return new TreeMap();
            }
            if (type == ConcurrentMap.class || type == ConcurrentHashMap.class) {
                return new ConcurrentHashMap();
            }
            if (type == Map.class || type == HashMap.class) {
                return new HashMap();
            }
            if (type == LinkedHashMap.class) {
                return new LinkedHashMap();
            }
            if (!(type instanceof ParameterizedType)) {
                Class cls = (Class) type;
                if (cls.isInterface()) {
                    throw new IllegalArgumentException("unsupport type " + type);
                }
                try {
                    return (Map) cls.newInstance();
                } catch (Exception e11) {
                    throw new IllegalArgumentException("unsupport type " + type, e11);
                }
            }
            type = ((ParameterizedType) type).getRawType();
        }
        return new Properties();
    }

    @Override // p025av.InterfaceC3100j
    /* renamed from: a */
    public final Object mo14451a(Object obj) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            if (!(entry.getKey() instanceof String)) {
                throw new IllegalArgumentException("Map key must be String!");
            }
            treeMap.put((String) entry.getKey(), AbstractC3096f.m14458b(entry.getValue()));
        }
        return treeMap;
    }

    @Override // p025av.InterfaceC3099i
    /* renamed from: b */
    public final Object mo14453b(Object obj, Type type) {
        if (!obj.getClass().equals(C3125b.class)) {
            return null;
        }
        C3125b c3125b = (C3125b) obj;
        Map mapM14459c = m14459c(type);
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalArgumentException("Deserialize Map must be Generics!");
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type type2 = parameterizedType.getActualTypeArguments()[0];
        Type type3 = parameterizedType.getActualTypeArguments()[1];
        if (String.class != type2) {
            throw new IllegalArgumentException("Deserialize Map Key must be String.class");
        }
        Iterator itM14563c = c3125b.m14563c();
        while (itM14563c.hasNext()) {
            String str = (String) itM14563c.next();
            if (AbstractC3455a.m15352b((Class) type3)) {
                mapM14459c.put(str, c3125b.m14562a(str));
            } else {
                mapM14459c.put(str, AbstractC3095e.m14455a(c3125b.m14562a(str), type3));
            }
        }
        return mapM14459c;
    }

    @Override // p025av.InterfaceC3099i, p025av.InterfaceC3100j
    /* renamed from: a */
    public final boolean mo14452a(Class cls) {
        return Map.class.isAssignableFrom(cls);
    }
}
