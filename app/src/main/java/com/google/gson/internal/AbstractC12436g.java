package com.google.gson.internal;

import java.lang.reflect.Type;

/* renamed from: com.google.gson.internal.g */
/* loaded from: classes.dex */
public abstract class AbstractC12436g {
    /* renamed from: a */
    public static boolean m44825a(Type type) {
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    /* renamed from: b */
    public static Class m44826b(Class cls) {
        return cls == Integer.TYPE ? Integer.class : cls == Float.TYPE ? Float.class : cls == Byte.TYPE ? Byte.class : cls == Double.TYPE ? Double.class : cls == Long.TYPE ? Long.class : cls == Character.TYPE ? Character.class : cls == Boolean.TYPE ? Boolean.class : cls == Short.TYPE ? Short.class : cls == Void.TYPE ? Void.class : cls;
    }
}
