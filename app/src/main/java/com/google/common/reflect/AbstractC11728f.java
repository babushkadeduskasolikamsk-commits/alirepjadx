package com.google.common.reflect;

import com.google.common.collect.Sets;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

/* renamed from: com.google.common.reflect.f */
/* loaded from: classes5.dex */
public abstract class AbstractC11728f {

    /* renamed from: a */
    public final Set f35695a = Sets.m41287c();

    /* renamed from: a */
    public final void m41849a(Type... typeArr) {
        for (Type type : typeArr) {
            if (type != null && this.f35695a.add(type)) {
                try {
                    if (type instanceof TypeVariable) {
                        mo41776e((TypeVariable) type);
                    } else if (type instanceof WildcardType) {
                        mo41777f((WildcardType) type);
                    } else if (type instanceof ParameterizedType) {
                        mo41775d((ParameterizedType) type);
                    } else if (type instanceof Class) {
                        mo41778b((Class) type);
                    } else {
                        if (!(type instanceof GenericArrayType)) {
                            String strValueOf = String.valueOf(type);
                            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 14);
                            sb2.append("Unknown type: ");
                            sb2.append(strValueOf);
                            throw new AssertionError(sb2.toString());
                        }
                        mo41774c((GenericArrayType) type);
                    }
                } catch (Throwable th2) {
                    this.f35695a.remove(type);
                    throw th2;
                }
            }
        }
    }

    /* renamed from: b */
    public void mo41778b(Class cls) {
    }

    /* renamed from: c */
    public void mo41774c(GenericArrayType genericArrayType) {
    }

    /* renamed from: d */
    public void mo41775d(ParameterizedType parameterizedType) {
    }

    /* renamed from: e */
    public abstract void mo41776e(TypeVariable typeVariable);

    /* renamed from: f */
    public abstract void mo41777f(WildcardType wildcardType);
}
