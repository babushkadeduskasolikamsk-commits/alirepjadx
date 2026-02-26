package com.google.common.reflect;

import com.google.common.base.AbstractC11267o;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;

/* renamed from: com.google.common.reflect.a */
/* loaded from: classes5.dex */
public abstract class AbstractC11723a implements AnnotatedElement, Member {

    /* renamed from: a */
    public final AccessibleObject f35680a;

    /* renamed from: b */
    public final Member f35681b;

    /* renamed from: com.google.common.reflect.a$a */
    public static class a extends AbstractC11723a {

        /* renamed from: c */
        public final Constructor f35682c;

        public a(Constructor constructor) {
            super(constructor);
            this.f35682c = constructor;
        }

        /* renamed from: b */
        public Type[] mo41773b() {
            Type[] genericParameterTypes = this.f35682c.getGenericParameterTypes();
            if (genericParameterTypes.length <= 0 || !m41819c()) {
                return genericParameterTypes;
            }
            Class<?>[] parameterTypes = this.f35682c.getParameterTypes();
            return (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == getDeclaringClass().getEnclosingClass()) ? (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length) : genericParameterTypes;
        }

        /* renamed from: c */
        public final boolean m41819c() {
            Class declaringClass = this.f35682c.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() != null) {
                return true;
            }
            return declaringClass.getEnclosingMethod() != null ? !Modifier.isStatic(r1.getModifiers()) : (declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) ? false : true;
        }
    }

    /* renamed from: com.google.common.reflect.a$b */
    public static class b extends AbstractC11723a {

        /* renamed from: c */
        public final Method f35683c;

        public b(Method method) {
            super(method);
            this.f35683c = method;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC11723a(AccessibleObject accessibleObject) {
        AbstractC11267o.m40615p(accessibleObject);
        this.f35680a = accessibleObject;
        this.f35681b = (Member) accessibleObject;
    }

    /* renamed from: a */
    public abstract TypeToken mo41772a();

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC11723a) {
            AbstractC11723a abstractC11723a = (AbstractC11723a) obj;
            if (mo41772a().equals(abstractC11723a.mo41772a()) && this.f35681b.equals(abstractC11723a.f35681b)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation getAnnotation(Class cls) {
        return this.f35680a.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.f35680a.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.f35680a.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class getDeclaringClass() {
        return this.f35681b.getDeclaringClass();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.f35681b.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.f35681b.getName();
    }

    public int hashCode() {
        return this.f35681b.hashCode();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class cls) {
        return this.f35680a.isAnnotationPresent(cls);
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.f35681b.isSynthetic();
    }

    public String toString() {
        return this.f35681b.toString();
    }
}
