package com.google.gson.reflect;

import com.google.gson.internal.C$Gson$Types;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p315j$.util.Objects;

/* loaded from: classes.dex */
public class TypeToken<T> {

    /* renamed from: a */
    public final Class f37412a;

    /* renamed from: b */
    public final Type f37413b;

    /* renamed from: c */
    public final int f37414c;

    public TypeToken() {
        Type typeM44865f = m44865f();
        this.f37413b = typeM44865f;
        this.f37412a = C$Gson$Types.m44659k(typeM44865f);
        this.f37414c = typeM44865f.hashCode();
    }

    /* renamed from: a */
    public static TypeToken m44860a(Class cls) {
        return new TypeToken(cls);
    }

    /* renamed from: b */
    public static TypeToken m44861b(Type type) {
        return new TypeToken(type);
    }

    /* renamed from: c */
    public static TypeToken m44862c(Type type, Type... typeArr) {
        Objects.requireNonNull(type);
        Objects.requireNonNull(typeArr);
        if (!(type instanceof Class)) {
            throw new IllegalArgumentException("rawType must be of type Class, but was " + type);
        }
        Class cls = (Class) type;
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        int length = typeParameters.length;
        int length2 = typeArr.length;
        if (length2 != length) {
            throw new IllegalArgumentException(cls.getName() + " requires " + length + " type arguments, but got " + length2);
        }
        for (int i11 = 0; i11 < length; i11++) {
            Type type2 = typeArr[i11];
            Class<?> clsM44659k = C$Gson$Types.m44659k(type2);
            TypeVariable<Class<T>> typeVariable = typeParameters[i11];
            for (Type type3 : typeVariable.getBounds()) {
                if (!C$Gson$Types.m44659k(type3).isAssignableFrom(clsM44659k)) {
                    throw new IllegalArgumentException("Type argument " + type2 + " does not satisfy bounds for type variable " + typeVariable + " declared by " + type);
                }
            }
        }
        return new TypeToken(C$Gson$Types.m44662n(null, type, typeArr));
    }

    /* renamed from: d */
    public final Class m44863d() {
        return this.f37412a;
    }

    /* renamed from: e */
    public final Type m44864e() {
        return this.f37413b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TypeToken) && C$Gson$Types.m44654f(this.f37413b, ((TypeToken) obj).f37413b);
    }

    /* renamed from: f */
    public final Type m44865f() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == TypeToken.class) {
                return C$Gson$Types.m44650b(parameterizedType.getActualTypeArguments()[0]);
            }
        } else if (genericSuperclass == TypeToken.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public final int hashCode() {
        return this.f37414c;
    }

    public final String toString() {
        return C$Gson$Types.m44668t(this.f37413b);
    }

    public TypeToken(Type type) {
        Objects.requireNonNull(type);
        Type typeM44650b = C$Gson$Types.m44650b(type);
        this.f37413b = typeM44650b;
        this.f37412a = C$Gson$Types.m44659k(typeM44650b);
        this.f37414c = typeM44650b.hashCode();
    }
}
