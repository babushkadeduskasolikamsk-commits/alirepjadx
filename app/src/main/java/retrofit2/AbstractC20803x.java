package retrofit2;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;
import okhttp3.AbstractC19689b0;
import okio.C19781e;
import p315j$.util.Objects;

/* renamed from: retrofit2.x */
/* loaded from: classes6.dex */
public abstract class AbstractC20803x {

    /* renamed from: a */
    public static final Type[] f61558a = new Type[0];

    /* renamed from: retrofit2.x$a */
    public static final class a implements GenericArrayType {

        /* renamed from: a */
        public final Type f61559a;

        public a(Type type) {
            this.f61559a = type;
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && AbstractC20803x.m66626d(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f61559a;
        }

        public int hashCode() {
            return this.f61559a.hashCode();
        }

        public String toString() {
            return AbstractC20803x.m66642t(this.f61559a) + "[]";
        }
    }

    /* renamed from: retrofit2.x$b */
    public static final class b implements ParameterizedType {

        /* renamed from: a */
        public final Type f61560a;

        /* renamed from: b */
        public final Type f61561b;

        /* renamed from: c */
        public final Type[] f61562c;

        public b(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                    throw new IllegalArgumentException();
                }
            }
            for (Type type3 : typeArr) {
                Objects.requireNonNull(type3, "typeArgument == null");
                AbstractC20803x.m66624b(type3);
            }
            this.f61560a = type;
            this.f61561b = type2;
            this.f61562c = (Type[]) typeArr.clone();
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && AbstractC20803x.m66626d(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f61562c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f61560a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f61561b;
        }

        public int hashCode() {
            int iHashCode = Arrays.hashCode(this.f61562c) ^ this.f61561b.hashCode();
            Type type = this.f61560a;
            return iHashCode ^ (type != null ? type.hashCode() : 0);
        }

        public String toString() {
            Type[] typeArr = this.f61562c;
            if (typeArr.length == 0) {
                return AbstractC20803x.m66642t(this.f61561b);
            }
            StringBuilder sb2 = new StringBuilder((typeArr.length + 1) * 30);
            sb2.append(AbstractC20803x.m66642t(this.f61561b));
            sb2.append("<");
            sb2.append(AbstractC20803x.m66642t(this.f61562c[0]));
            for (int i11 = 1; i11 < this.f61562c.length; i11++) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                sb2.append(AbstractC20803x.m66642t(this.f61562c[i11]));
            }
            sb2.append(">");
            return sb2.toString();
        }
    }

    /* renamed from: retrofit2.x$c */
    public static final class c implements WildcardType {

        /* renamed from: a */
        public final Type f61563a;

        /* renamed from: b */
        public final Type f61564b;

        public c(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length > 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr.length != 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr2.length != 1) {
                typeArr[0].getClass();
                AbstractC20803x.m66624b(typeArr[0]);
                this.f61564b = null;
                this.f61563a = typeArr[0];
                return;
            }
            typeArr2[0].getClass();
            AbstractC20803x.m66624b(typeArr2[0]);
            if (typeArr[0] != Object.class) {
                throw new IllegalArgumentException();
            }
            this.f61564b = typeArr2[0];
            this.f61563a = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && AbstractC20803x.m66626d(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f61564b;
            return type != null ? new Type[]{type} : AbstractC20803x.f61558a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f61563a};
        }

        public int hashCode() {
            Type type = this.f61564b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f61563a.hashCode() + 31);
        }

        public String toString() {
            if (this.f61564b != null) {
                return "? super " + AbstractC20803x.m66642t(this.f61564b);
            }
            if (this.f61563a == Object.class) {
                return WVUtils.URL_DATA_CHAR;
            }
            return "? extends " + AbstractC20803x.m66642t(this.f61563a);
        }
    }

    /* renamed from: a */
    public static AbstractC19689b0 m66623a(AbstractC19689b0 abstractC19689b0) {
        C19781e c19781e = new C19781e();
        abstractC19689b0.mo29881j().mo63800T1(c19781e);
        return AbstractC19689b0.m62890i(abstractC19689b0.mo29880h(), abstractC19689b0.mo29879g(), c19781e);
    }

    /* renamed from: b */
    public static void m66624b(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: c */
    public static Class m66625c(TypeVariable typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* renamed from: d */
    public static boolean m66626d(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m66626d(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* renamed from: e */
    public static Type m66627e(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i11 = 0; i11 < length; i11++) {
                Class<?> cls3 = interfaces[i11];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i11];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m66627e(cls.getGenericInterfaces()[i11], interfaces[i11], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m66627e(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: f */
    public static Type m66628f(int i11, ParameterizedType parameterizedType) {
        Type type = parameterizedType.getActualTypeArguments()[i11];
        return type instanceof WildcardType ? ((WildcardType) type).getLowerBounds()[0] : type;
    }

    /* renamed from: g */
    public static Type m66629g(int i11, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i11 >= 0 && i11 < actualTypeArguments.length) {
            Type type = actualTypeArguments[i11];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        throw new IllegalArgumentException("Index " + i11 + " not in range [0," + actualTypeArguments.length + ") for " + parameterizedType);
    }

    /* renamed from: h */
    public static Class m66630h(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) m66630h(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m66630h(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
    }

    /* renamed from: i */
    public static Type m66631i(Type type, Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return m66639q(type, cls, m66627e(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: j */
    public static boolean m66632j(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (m66632j(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            return m66632j(((GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return true;
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* renamed from: k */
    public static int m66633k(Object[] objArr, Object obj) {
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (obj.equals(objArr[i11])) {
                return i11;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: l */
    public static boolean m66634l(Annotation[] annotationArr, Class cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public static RuntimeException m66635m(Method method, String str, Object... objArr) {
        return m66636n(method, null, str, objArr);
    }

    /* renamed from: n */
    public static RuntimeException m66636n(Method method, Throwable th2, String str, Object... objArr) {
        return new IllegalArgumentException(String.format(str, objArr) + "\n    for method " + method.getDeclaringClass().getSimpleName() + "." + method.getName(), th2);
    }

    /* renamed from: o */
    public static RuntimeException m66637o(Method method, int i11, String str, Object... objArr) {
        return m66635m(method, str + " (parameter #" + (i11 + 1) + ")", objArr);
    }

    /* renamed from: p */
    public static RuntimeException m66638p(Method method, Throwable th2, int i11, String str, Object... objArr) {
        return m66636n(method, th2, str + " (parameter #" + (i11 + 1) + ")", objArr);
    }

    /* renamed from: q */
    public static Type m66639q(Type type, Class cls, Type type2) {
        Type type3 = type2;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            Type typeM66640r = m66640r(type, cls, typeVariable);
            if (typeM66640r == typeVariable) {
                return typeM66640r;
            }
            type3 = typeM66640r;
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type typeM66639q = m66639q(type, cls, componentType);
                return componentType == typeM66639q ? cls2 : new a(typeM66639q);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeM66639q2 = m66639q(type, cls, genericComponentType);
            return genericComponentType == typeM66639q2 ? genericArrayType : new a(typeM66639q2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeM66639q3 = m66639q(type, cls, ownerType);
            boolean z11 = typeM66639q3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i11 = 0; i11 < length; i11++) {
                Type typeM66639q4 = m66639q(type, cls, actualTypeArguments[i11]);
                if (typeM66639q4 != actualTypeArguments[i11]) {
                    if (!z11) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z11 = true;
                    }
                    actualTypeArguments[i11] = typeM66639q4;
                }
            }
            return z11 ? new b(typeM66639q3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z12 = type3 instanceof WildcardType;
        Type type4 = type3;
        if (z12) {
            WildcardType wildcardType = (WildcardType) type3;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeM66639q5 = m66639q(type, cls, lowerBounds[0]);
                type4 = wildcardType;
                if (typeM66639q5 != lowerBounds[0]) {
                    return new c(new Type[]{Object.class}, new Type[]{typeM66639q5});
                }
            } else {
                type4 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeM66639q6 = m66639q(type, cls, upperBounds[0]);
                    type4 = wildcardType;
                    if (typeM66639q6 != upperBounds[0]) {
                        return new c(new Type[]{typeM66639q6}, f61558a);
                    }
                }
            }
        }
        return type4;
    }

    /* renamed from: r */
    public static Type m66640r(Type type, Class cls, TypeVariable typeVariable) {
        Class clsM66625c = m66625c(typeVariable);
        if (clsM66625c != null) {
            Type typeM66627e = m66627e(type, cls, clsM66625c);
            if (typeM66627e instanceof ParameterizedType) {
                return ((ParameterizedType) typeM66627e).getActualTypeArguments()[m66633k(clsM66625c.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    /* renamed from: s */
    public static void m66641s(Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    /* renamed from: t */
    public static String m66642t(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
