package com.google.common.primitives;

import com.google.common.base.AbstractC11267o;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.common.primitives.d */
/* loaded from: classes5.dex */
public abstract class AbstractC11696d {

    /* renamed from: a */
    public static final Map f35658a;

    /* renamed from: b */
    public static final Map f35659b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap(16);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(16);
        m41761a(linkedHashMap, linkedHashMap2, Boolean.TYPE, Boolean.class);
        m41761a(linkedHashMap, linkedHashMap2, Byte.TYPE, Byte.class);
        m41761a(linkedHashMap, linkedHashMap2, Character.TYPE, Character.class);
        m41761a(linkedHashMap, linkedHashMap2, Double.TYPE, Double.class);
        m41761a(linkedHashMap, linkedHashMap2, Float.TYPE, Float.class);
        m41761a(linkedHashMap, linkedHashMap2, Integer.TYPE, Integer.class);
        m41761a(linkedHashMap, linkedHashMap2, Long.TYPE, Long.class);
        m41761a(linkedHashMap, linkedHashMap2, Short.TYPE, Short.class);
        m41761a(linkedHashMap, linkedHashMap2, Void.TYPE, Void.class);
        f35658a = Collections.unmodifiableMap(linkedHashMap);
        f35659b = Collections.unmodifiableMap(linkedHashMap2);
    }

    /* renamed from: a */
    public static void m41761a(Map map, Map map2, Class cls, Class cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    /* renamed from: b */
    public static Set m41762b() {
        return f35659b.keySet();
    }

    /* renamed from: c */
    public static Class m41763c(Class cls) {
        AbstractC11267o.m40615p(cls);
        Class cls2 = (Class) f35659b.get(cls);
        return cls2 == null ? cls : cls2;
    }

    /* renamed from: d */
    public static Class m41764d(Class cls) {
        AbstractC11267o.m40615p(cls);
        Class cls2 = (Class) f35658a.get(cls);
        return cls2 == null ? cls : cls2;
    }
}
