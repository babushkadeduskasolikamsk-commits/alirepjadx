package com.google.common.reflect;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.C11261i;
import com.google.common.base.InterfaceC11259g;
import com.google.common.base.Predicates;
import com.google.common.collect.AbstractC11593e1;
import com.google.common.collect.AbstractC11598g0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessControlException;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.CheckForNull;
import kotlin.text.Typography;
import p315j$.util.Objects;

/* loaded from: classes5.dex */
public abstract class Types {

    /* renamed from: a */
    public static final InterfaceC11259g f35671a = new C11718a();

    /* renamed from: b */
    public static final C11261i f35672b = C11261i.m40567g(AVFSCacheConstants.COMMA_SEP).mo40574i("null");

    public enum ClassOwnership {
        OWNED_BY_ENCLOSING_CLASS { // from class: com.google.common.reflect.Types.ClassOwnership.1
            @Override // com.google.common.reflect.Types.ClassOwnership
            @CheckForNull
            public Class<?> getOwnerType(Class<?> cls) {
                return cls.getEnclosingClass();
            }
        },
        LOCAL_CLASS_HAS_NO_OWNER { // from class: com.google.common.reflect.Types.ClassOwnership.2
            @Override // com.google.common.reflect.Types.ClassOwnership
            @CheckForNull
            public Class<?> getOwnerType(Class<?> cls) {
                if (cls.isLocalClass()) {
                    return null;
                }
                return cls.getEnclosingClass();
            }
        };

        static final ClassOwnership JVM_BEHAVIOR = detectJvmBehavior();

        /* renamed from: com.google.common.reflect.Types$ClassOwnership$a */
        public class C11710a {
        }

        /* renamed from: com.google.common.reflect.Types$ClassOwnership$b */
        public class C11711b extends C11710a {
        }

        private static ClassOwnership detectJvmBehavior() {
            new C11711b();
            ParameterizedType parameterizedType = (ParameterizedType) C11711b.class.getGenericSuperclass();
            Objects.requireNonNull(parameterizedType);
            ParameterizedType parameterizedType2 = parameterizedType;
            for (ClassOwnership classOwnership : values()) {
                if (classOwnership.getOwnerType(C11710a.class) == parameterizedType2.getOwnerType()) {
                    return classOwnership;
                }
            }
            throw new AssertionError();
        }

        @CheckForNull
        public abstract Class<?> getOwnerType(Class<?> cls);

        /* synthetic */ ClassOwnership(C11718a c11718a) {
            this();
        }
    }

    public static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type componentType;

        public GenericArrayTypeImpl(Type type) {
            this.componentType = JavaVersion.CURRENT.usedInGenericType(type);
        }

        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof GenericArrayType) {
                return AbstractC11264l.m40589a(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
            }
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.componentType;
        }

        public int hashCode() {
            return this.componentType.hashCode();
        }

        public String toString() {
            return String.valueOf(Types.m41814t(this.componentType)).concat("[]");
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.reflect.Types$JavaVersion, still in use, count: 1, list:
  (r0v0 com.google.common.reflect.Types$JavaVersion) from 0x0063: SPUT (r0v0 com.google.common.reflect.Types$JavaVersion) (LINE:100) com.google.common.reflect.Types.JavaVersion.CURRENT com.google.common.reflect.Types$JavaVersion
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static abstract class JavaVersion {
        JAVA6 { // from class: com.google.common.reflect.Types.JavaVersion.1
            @Override // com.google.common.reflect.Types.JavaVersion
            public Type usedInGenericType(Type type) {
                AbstractC11267o.m40615p(type);
                if (!(type instanceof Class)) {
                    return type;
                }
                Class cls = (Class) type;
                return cls.isArray() ? new GenericArrayTypeImpl(cls.getComponentType()) : type;
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public GenericArrayType newArrayType(Type type) {
                return new GenericArrayTypeImpl(type);
            }
        },
        JAVA7 { // from class: com.google.common.reflect.Types.JavaVersion.2
            @Override // com.google.common.reflect.Types.JavaVersion
            public Type newArrayType(Type type) {
                return type instanceof Class ? Types.m41803i((Class) type) : new GenericArrayTypeImpl(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type usedInGenericType(Type type) {
                return (Type) AbstractC11267o.m40615p(type);
            }
        },
        JAVA8 { // from class: com.google.common.reflect.Types.JavaVersion.3
            @Override // com.google.common.reflect.Types.JavaVersion
            public Type newArrayType(Type type) {
                return JavaVersion.JAVA7.newArrayType(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public String typeName(Type type) {
                try {
                    return (String) Type.class.getMethod("getTypeName", null).invoke(type, null);
                } catch (IllegalAccessException e11) {
                    throw new RuntimeException(e11);
                } catch (NoSuchMethodException unused) {
                    throw new AssertionError("Type.getTypeName should be available in Java 8");
                } catch (InvocationTargetException e12) {
                    throw new RuntimeException(e12);
                }
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type usedInGenericType(Type type) {
                return JavaVersion.JAVA7.usedInGenericType(type);
            }
        },
        JAVA9 { // from class: com.google.common.reflect.Types.JavaVersion.4
            @Override // com.google.common.reflect.Types.JavaVersion
            public boolean jdkTypeDuplicatesOwnerName() {
                return false;
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type newArrayType(Type type) {
                return JavaVersion.JAVA8.newArrayType(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public String typeName(Type type) {
                return JavaVersion.JAVA8.typeName(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type usedInGenericType(Type type) {
                return JavaVersion.JAVA8.usedInGenericType(type);
            }
        };

        static final JavaVersion CURRENT;

        /* renamed from: com.google.common.reflect.Types$JavaVersion$a */
        public class C11716a extends AbstractC11725c {
        }

        /* renamed from: com.google.common.reflect.Types$JavaVersion$b */
        public class C11717b extends AbstractC11725c {
        }

        static {
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
                if (new C11716a().capture().toString().contains("java.util.Map.java.util.Map")) {
                    CURRENT = javaVersion;
                    return;
                } else {
                    CURRENT = javaVersion;
                    return;
                }
            }
            if (new C11717b().capture() instanceof Class) {
                CURRENT = javaVersion;
            } else {
                CURRENT = javaVersion;
            }
        }

        private JavaVersion() {
        }

        public static JavaVersion valueOf(String str) {
            return (JavaVersion) Enum.valueOf(JavaVersion.class, str);
        }

        public static JavaVersion[] values() {
            return (JavaVersion[]) $VALUES.clone();
        }

        public boolean jdkTypeDuplicatesOwnerName() {
            return true;
        }

        public abstract Type newArrayType(Type type);

        public String typeName(Type type) {
            return Types.m41814t(type);
        }

        public final ImmutableList<Type> usedInGenericType(Type[] typeArr) {
            ImmutableList.C11408a c11408aBuilder = ImmutableList.builder();
            for (Type type : typeArr) {
                c11408aBuilder.mo40883a(usedInGenericType(type));
            }
            return c11408aBuilder.m40902l();
        }

        public abstract Type usedInGenericType(Type type);

        public /* synthetic */ JavaVersion(C11718a c11718a) {
            this(str, i);
        }
    }

    public static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;
        private final ImmutableList<Type> argumentsList;

        @CheckForNull
        private final Type ownerType;
        private final Class<?> rawType;

        public ParameterizedTypeImpl(@CheckForNull Type type, Class<?> cls, Type[] typeArr) {
            AbstractC11267o.m40615p(cls);
            AbstractC11267o.m40603d(typeArr.length == cls.getTypeParameters().length);
            Types.m41801g(typeArr, "type parameter");
            this.ownerType = type;
            this.rawType = cls;
            this.argumentsList = JavaVersion.CURRENT.usedInGenericType(typeArr);
        }

        public boolean equals(@CheckForNull Object obj) {
            if (!(obj instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            return getRawType().equals(parameterizedType.getRawType()) && AbstractC11264l.m40589a(getOwnerType(), parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return Types.m41813s(this.argumentsList);
        }

        @Override // java.lang.reflect.ParameterizedType
        @CheckForNull
        public Type getOwnerType() {
            return this.ownerType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.rawType;
        }

        public int hashCode() {
            Type type = this.ownerType;
            return ((type == null ? 0 : type.hashCode()) ^ this.argumentsList.hashCode()) ^ this.rawType.hashCode();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            if (this.ownerType != null) {
                JavaVersion javaVersion = JavaVersion.CURRENT;
                if (javaVersion.jdkTypeDuplicatesOwnerName()) {
                    sb2.append(javaVersion.typeName(this.ownerType));
                    sb2.append('.');
                }
            }
            sb2.append(this.rawType.getName());
            sb2.append(Typography.less);
            sb2.append(Types.f35672b.m40570c(AbstractC11598g0.m41443n(this.argumentsList, Types.f35671a)));
            sb2.append(Typography.greater);
            return sb2.toString();
        }
    }

    public static final class WildcardTypeImpl implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;
        private final ImmutableList<Type> lowerBounds;
        private final ImmutableList<Type> upperBounds;

        public WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            Types.m41801g(typeArr, "lower bound for wildcard");
            Types.m41801g(typeArr2, "upper bound for wildcard");
            JavaVersion javaVersion = JavaVersion.CURRENT;
            this.lowerBounds = javaVersion.usedInGenericType(typeArr);
            this.upperBounds = javaVersion.usedInGenericType(typeArr2);
        }

        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) obj;
                if (this.lowerBounds.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.upperBounds.equals(Arrays.asList(wildcardType.getUpperBounds()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            return Types.m41813s(this.lowerBounds);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return Types.m41813s(this.upperBounds);
        }

        public int hashCode() {
            return this.lowerBounds.hashCode() ^ this.upperBounds.hashCode();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(WVUtils.URL_DATA_CHAR);
            AbstractC11593e1 it = this.lowerBounds.iterator();
            while (it.hasNext()) {
                Type type = (Type) it.next();
                sb2.append(" super ");
                sb2.append(JavaVersion.CURRENT.typeName(type));
            }
            for (Type type2 : Types.m41802h(this.upperBounds)) {
                sb2.append(" extends ");
                sb2.append(JavaVersion.CURRENT.typeName(type2));
            }
            return sb2.toString();
        }
    }

    /* renamed from: com.google.common.reflect.Types$a */
    public class C11718a implements InterfaceC11259g {
        @Override // com.google.common.base.InterfaceC11259g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(Type type) {
            return JavaVersion.CURRENT.typeName(type);
        }
    }

    /* renamed from: com.google.common.reflect.Types$b */
    public class C11719b extends AbstractC11728f {

        /* renamed from: b */
        public final /* synthetic */ AtomicReference f35673b;

        public C11719b(AtomicReference atomicReference) {
            this.f35673b = atomicReference;
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: b */
        public void mo41778b(Class cls) {
            this.f35673b.set(cls.getComponentType());
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: c */
        public void mo41774c(GenericArrayType genericArrayType) {
            this.f35673b.set(genericArrayType.getGenericComponentType());
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: e */
        public void mo41776e(TypeVariable typeVariable) {
            this.f35673b.set(Types.m41811q(typeVariable.getBounds()));
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: f */
        public void mo41777f(WildcardType wildcardType) {
            this.f35673b.set(Types.m41811q(wildcardType.getUpperBounds()));
        }
    }

    /* renamed from: com.google.common.reflect.Types$c */
    public static final class C11720c {

        /* renamed from: a */
        public static final boolean f35674a = !C11720c.class.getTypeParameters()[0].equals(Types.m41806l(C11720c.class, "X", new Type[0]));
    }

    /* renamed from: com.google.common.reflect.Types$d */
    public static final class C11721d {

        /* renamed from: a */
        public final GenericDeclaration f35675a;

        /* renamed from: b */
        public final String f35676b;

        /* renamed from: c */
        public final ImmutableList f35677c;

        public C11721d(GenericDeclaration genericDeclaration, String str, Type[] typeArr) {
            Types.m41801g(typeArr, "bound for type variable");
            this.f35675a = (GenericDeclaration) AbstractC11267o.m40615p(genericDeclaration);
            this.f35676b = (String) AbstractC11267o.m40615p(str);
            this.f35677c = ImmutableList.copyOf(typeArr);
        }

        /* renamed from: a */
        public GenericDeclaration m41816a() {
            return this.f35675a;
        }

        /* renamed from: b */
        public String m41817b() {
            return this.f35676b;
        }

        public boolean equals(Object obj) {
            if (!C11720c.f35674a) {
                if (obj instanceof TypeVariable) {
                    TypeVariable typeVariable = (TypeVariable) obj;
                    if (this.f35676b.equals(typeVariable.getName()) && this.f35675a.equals(typeVariable.getGenericDeclaration())) {
                        return true;
                    }
                }
                return false;
            }
            if (obj != null && Proxy.isProxyClass(obj.getClass()) && (Proxy.getInvocationHandler(obj) instanceof C11722e)) {
                C11721d c11721d = ((C11722e) Proxy.getInvocationHandler(obj)).f35679a;
                if (this.f35676b.equals(c11721d.m41817b()) && this.f35675a.equals(c11721d.m41816a()) && this.f35677c.equals(c11721d.f35677c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f35675a.hashCode() ^ this.f35676b.hashCode();
        }

        public String toString() {
            return this.f35676b;
        }
    }

    /* renamed from: com.google.common.reflect.Types$e */
    public static final class C11722e implements InvocationHandler {

        /* renamed from: b */
        public static final ImmutableMap f35678b;

        /* renamed from: a */
        public final C11721d f35679a;

        static {
            ImmutableMap.C11413b c11413bBuilder = ImmutableMap.builder();
            for (Method method : C11721d.class.getMethods()) {
                if (method.getDeclaringClass().equals(C11721d.class)) {
                    try {
                        method.setAccessible(true);
                    } catch (AccessControlException unused) {
                    }
                    c11413bBuilder.mo40863d(method.getName(), method);
                }
            }
            f35678b = c11413bBuilder.mo40861a();
        }

        public C11722e(C11721d c11721d) {
            this.f35679a = c11721d;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Method method2 = (Method) f35678b.get(name);
            if (method2 == null) {
                throw new UnsupportedOperationException(name);
            }
            try {
                return method2.invoke(this.f35679a, objArr);
            } catch (InvocationTargetException e11) {
                throw e11.getCause();
            }
        }
    }

    /* renamed from: g */
    public static void m41801g(Type[] typeArr, String str) {
        for (Type type : typeArr) {
            if (type instanceof Class) {
                AbstractC11267o.m40611l(!r2.isPrimitive(), "Primitive type '%s' used as %s", (Class) type, str);
            }
        }
    }

    /* renamed from: h */
    public static Iterable m41802h(Iterable iterable) {
        return AbstractC11598g0.m41433d(iterable, Predicates.m40548g(Predicates.m40545d(Object.class)));
    }

    /* renamed from: i */
    public static Class m41803i(Class cls) {
        return Array.newInstance((Class<?>) cls, 0).getClass();
    }

    /* renamed from: j */
    public static Type m41804j(Type type) {
        AbstractC11267o.m40615p(type);
        AtomicReference atomicReference = new AtomicReference();
        new C11719b(atomicReference).m41849a(type);
        return (Type) atomicReference.get();
    }

    /* renamed from: k */
    public static Type m41805k(Type type) {
        if (!(type instanceof WildcardType)) {
            return JavaVersion.CURRENT.newArrayType(type);
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        AbstractC11267o.m40604e(lowerBounds.length <= 1, "Wildcard cannot have more than one lower bounds.");
        if (lowerBounds.length == 1) {
            return m41812r(m41805k(lowerBounds[0]));
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        AbstractC11267o.m40604e(upperBounds.length == 1, "Wildcard should have only one upper bound.");
        return m41810p(m41805k(upperBounds[0]));
    }

    /* renamed from: l */
    public static TypeVariable m41806l(GenericDeclaration genericDeclaration, String str, Type... typeArr) {
        if (typeArr.length == 0) {
            typeArr = new Type[]{Object.class};
        }
        return m41809o(genericDeclaration, str, typeArr);
    }

    /* renamed from: m */
    public static ParameterizedType m41807m(Class cls, Type... typeArr) {
        return new ParameterizedTypeImpl(ClassOwnership.JVM_BEHAVIOR.getOwnerType(cls), cls, typeArr);
    }

    /* renamed from: n */
    public static ParameterizedType m41808n(Type type, Class cls, Type... typeArr) {
        if (type == null) {
            return m41807m(cls, typeArr);
        }
        AbstractC11267o.m40615p(typeArr);
        AbstractC11267o.m40610k(cls.getEnclosingClass() != null, "Owner type for unenclosed %s", cls);
        return new ParameterizedTypeImpl(type, cls, typeArr);
    }

    /* renamed from: o */
    public static TypeVariable m41809o(GenericDeclaration genericDeclaration, String str, Type[] typeArr) {
        return (TypeVariable) AbstractC11724b.m41820a(TypeVariable.class, new C11722e(new C11721d(genericDeclaration, str, typeArr)));
    }

    /* renamed from: p */
    public static WildcardType m41810p(Type type) {
        return new WildcardTypeImpl(new Type[0], new Type[]{type});
    }

    /* renamed from: q */
    public static Type m41811q(Type[] typeArr) {
        for (Type type : typeArr) {
            Type typeM41804j = m41804j(type);
            if (typeM41804j != null) {
                if (typeM41804j instanceof Class) {
                    Class cls = (Class) typeM41804j;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return m41810p(typeM41804j);
            }
        }
        return null;
    }

    /* renamed from: r */
    public static WildcardType m41812r(Type type) {
        return new WildcardTypeImpl(new Type[]{type}, new Type[]{Object.class});
    }

    /* renamed from: s */
    public static Type[] m41813s(Collection collection) {
        return (Type[]) collection.toArray(new Type[0]);
    }

    /* renamed from: t */
    public static String m41814t(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
