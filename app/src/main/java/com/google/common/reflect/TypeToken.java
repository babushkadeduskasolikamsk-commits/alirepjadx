package com.google.common.reflect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.C11261i;
import com.google.common.base.InterfaceC11268p;
import com.google.common.collect.AbstractC11583b0;
import com.google.common.collect.AbstractC11593e1;
import com.google.common.collect.AbstractC11619r;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Ordering;
import com.google.common.primitives.AbstractC11696d;
import com.google.common.reflect.AbstractC11723a;
import com.google.common.reflect.Types;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

@Beta
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public abstract class TypeToken<T> extends AbstractC11725c implements Serializable {
    private static final long serialVersionUID = 3637540370352322684L;

    @CheckForNull
    private transient C11727e covariantTypeResolver;

    @CheckForNull
    private transient C11727e invariantTypeResolver;
    private final Type runtimeType;

    public final class ClassSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;

        @CheckForNull
        private transient ImmutableSet<TypeToken<? super T>> classes;

        private ClassSet() {
            super();
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().classes();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet classes() {
            return this;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet interfaces() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf((Collection) AbstractC11707f.f35667b.m41782a().mo41784c(TypeToken.this.getRawTypes()));
        }

        public /* synthetic */ ClassSet(TypeToken typeToken, C11702a c11702a) {
            this();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.classes;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> immutableSetM41537l = AbstractC11619r.m41534i(AbstractC11707f.f35666a.m41782a().m41785d(TypeToken.this)).m41535f(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).m41537l();
            this.classes = immutableSetM41537l;
            return immutableSetM41537l;
        }
    }

    public static final class SimpleTypeToken<T> extends TypeToken<T> {
        private static final long serialVersionUID = 0;

        public SimpleTypeToken(Type type) {
            super(type, null);
        }
    }

    public enum TypeFilter implements InterfaceC11268p {
        IGNORE_TYPE_VARIABLE_OR_WILDCARD { // from class: com.google.common.reflect.TypeToken.TypeFilter.1
            @Override // com.google.common.reflect.TypeToken.TypeFilter, com.google.common.base.InterfaceC11268p
            public boolean apply(TypeToken<?> typeToken) {
                return ((((TypeToken) typeToken).runtimeType instanceof TypeVariable) || (((TypeToken) typeToken).runtimeType instanceof WildcardType)) ? false : true;
            }
        },
        INTERFACE_ONLY { // from class: com.google.common.reflect.TypeToken.TypeFilter.2
            @Override // com.google.common.reflect.TypeToken.TypeFilter, com.google.common.base.InterfaceC11268p
            public boolean apply(TypeToken<?> typeToken) {
                return typeToken.getRawType().isInterface();
            }
        };

        @Override // com.google.common.base.InterfaceC11268p
        @CanIgnoreReturnValue
        public abstract /* synthetic */ boolean apply(@com.google.common.base.ParametricNullness Object obj);

        /* synthetic */ TypeFilter(C11702a c11702a) {
            this();
        }
    }

    /* renamed from: com.google.common.reflect.TypeToken$a */
    public class C11702a extends AbstractC11723a.b {
        public C11702a(Method method) {
            super(method);
        }

        @Override // com.google.common.reflect.AbstractC11723a
        /* renamed from: a */
        public TypeToken mo41772a() {
            return TypeToken.this;
        }

        @Override // com.google.common.reflect.AbstractC11723a
        public String toString() {
            String strValueOf = String.valueOf(mo41772a());
            String string = super.toString();
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + String.valueOf(string).length());
            sb2.append(strValueOf);
            sb2.append(".");
            sb2.append(string);
            return sb2.toString();
        }
    }

    /* renamed from: com.google.common.reflect.TypeToken$b */
    public class C11703b extends AbstractC11723a.a {
        public C11703b(Constructor constructor) {
            super(constructor);
        }

        @Override // com.google.common.reflect.AbstractC11723a
        /* renamed from: a */
        public TypeToken mo41772a() {
            return TypeToken.this;
        }

        @Override // com.google.common.reflect.AbstractC11723a.a
        /* renamed from: b */
        public Type[] mo41773b() {
            return TypeToken.this.getInvariantTypeResolver().m41832l(super.mo41773b());
        }

        @Override // com.google.common.reflect.AbstractC11723a
        public String toString() {
            String strValueOf = String.valueOf(mo41772a());
            String strM40572e = C11261i.m40567g(AVFSCacheConstants.COMMA_SEP).m40572e(mo41773b());
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 2 + String.valueOf(strM40572e).length());
            sb2.append(strValueOf);
            sb2.append("(");
            sb2.append(strM40572e);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* renamed from: com.google.common.reflect.TypeToken$c */
    public class C11704c extends AbstractC11728f {
        public C11704c() {
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: c */
        public void mo41774c(GenericArrayType genericArrayType) {
            m41849a(genericArrayType.getGenericComponentType());
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: d */
        public void mo41775d(ParameterizedType parameterizedType) {
            m41849a(parameterizedType.getActualTypeArguments());
            m41849a(parameterizedType.getOwnerType());
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: e */
        public void mo41776e(TypeVariable typeVariable) {
            String strValueOf = String.valueOf(TypeToken.this.runtimeType);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 58);
            sb2.append(strValueOf);
            sb2.append("contains a type variable and is not safe for the operation");
            throw new IllegalArgumentException(sb2.toString());
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: f */
        public void mo41777f(WildcardType wildcardType) {
            m41849a(wildcardType.getLowerBounds());
            m41849a(wildcardType.getUpperBounds());
        }
    }

    /* renamed from: com.google.common.reflect.TypeToken$d */
    public class C11705d extends AbstractC11728f {

        /* renamed from: b */
        public final /* synthetic */ ImmutableSet.C11429a f35663b;

        public C11705d(TypeToken typeToken, ImmutableSet.C11429a c11429a) {
            this.f35663b = c11429a;
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: b */
        public void mo41778b(Class cls) {
            this.f35663b.mo40883a(cls);
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: c */
        public void mo41774c(GenericArrayType genericArrayType) {
            this.f35663b.mo40883a(Types.m41803i(TypeToken.m41770of(genericArrayType.getGenericComponentType()).getRawType()));
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: d */
        public void mo41775d(ParameterizedType parameterizedType) {
            this.f35663b.mo40883a((Class) parameterizedType.getRawType());
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: e */
        public void mo41776e(TypeVariable typeVariable) {
            m41849a(typeVariable.getBounds());
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: f */
        public void mo41777f(WildcardType wildcardType) {
            m41849a(wildcardType.getUpperBounds());
        }
    }

    /* renamed from: com.google.common.reflect.TypeToken$e */
    public static class C11706e {

        /* renamed from: a */
        public final Type[] f35664a;

        /* renamed from: b */
        public final boolean f35665b;

        public C11706e(Type[] typeArr, boolean z11) {
            this.f35664a = typeArr;
            this.f35665b = z11;
        }

        /* renamed from: a */
        public boolean m41779a(Type type) {
            for (Type type2 : this.f35664a) {
                boolean zIsSubtypeOf = TypeToken.m41770of(type2).isSubtypeOf(type);
                boolean z11 = this.f35665b;
                if (zIsSubtypeOf == z11) {
                    return z11;
                }
            }
            return !this.f35665b;
        }

        /* renamed from: b */
        public boolean m41780b(Type type) {
            TypeToken<?> typeTokenM41770of = TypeToken.m41770of(type);
            for (Type type2 : this.f35664a) {
                boolean zIsSubtypeOf = typeTokenM41770of.isSubtypeOf(type2);
                boolean z11 = this.f35665b;
                if (zIsSubtypeOf == z11) {
                    return z11;
                }
            }
            return !this.f35665b;
        }
    }

    /* renamed from: com.google.common.reflect.TypeToken$f */
    public static abstract class AbstractC11707f {

        /* renamed from: a */
        public static final AbstractC11707f f35666a = new a();

        /* renamed from: b */
        public static final AbstractC11707f f35667b = new b();

        /* renamed from: com.google.common.reflect.TypeToken$f$a */
        public class a extends AbstractC11707f {
            public a() {
                super(null);
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC11707f
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public Iterable mo41786e(TypeToken typeToken) {
                return typeToken.getGenericInterfaces();
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC11707f
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Class mo41787f(TypeToken typeToken) {
                return typeToken.getRawType();
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC11707f
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public TypeToken mo41788g(TypeToken typeToken) {
                return typeToken.getGenericSuperclass();
            }
        }

        /* renamed from: com.google.common.reflect.TypeToken$f$b */
        public class b extends AbstractC11707f {
            public b() {
                super(null);
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC11707f
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public Iterable mo41786e(Class cls) {
                return Arrays.asList(cls.getInterfaces());
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC11707f
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Class mo41787f(Class cls) {
                return cls;
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC11707f
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public Class mo41788g(Class cls) {
                return cls.getSuperclass();
            }
        }

        /* renamed from: com.google.common.reflect.TypeToken$f$c */
        public class c extends e {
            public c(AbstractC11707f abstractC11707f, AbstractC11707f abstractC11707f2) {
                super(abstractC11707f2);
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC11707f
            /* renamed from: c */
            public ImmutableList mo41784c(Iterable iterable) {
                ImmutableList.C11408a c11408aBuilder = ImmutableList.builder();
                for (T t11 : iterable) {
                    if (!mo41787f(t11).isInterface()) {
                        c11408aBuilder.mo40883a(t11);
                    }
                }
                return super.mo41784c(c11408aBuilder.m40902l());
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC11707f
            /* renamed from: e */
            public Iterable mo41786e(Object obj) {
                return ImmutableSet.m40965of();
            }
        }

        /* renamed from: com.google.common.reflect.TypeToken$f$d */
        public class d extends Ordering {

            /* renamed from: a */
            public final /* synthetic */ Comparator f35668a;

            /* renamed from: b */
            public final /* synthetic */ Map f35669b;

            public d(Comparator comparator, Map map) {
                this.f35668a = comparator;
                this.f35669b = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Ordering, java.util.Comparator
            public int compare(Object obj, Object obj2) {
                Comparator comparator = this.f35668a;
                Object obj3 = this.f35669b.get(obj);
                Objects.requireNonNull(obj3);
                Object obj4 = this.f35669b.get(obj2);
                Objects.requireNonNull(obj4);
                return comparator.compare(obj3, obj4);
            }
        }

        /* renamed from: com.google.common.reflect.TypeToken$f$e */
        public static class e extends AbstractC11707f {

            /* renamed from: c */
            public final AbstractC11707f f35670c;

            public e(AbstractC11707f abstractC11707f) {
                super(null);
                this.f35670c = abstractC11707f;
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC11707f
            /* renamed from: f */
            public Class mo41787f(Object obj) {
                return this.f35670c.mo41787f(obj);
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC11707f
            /* renamed from: g */
            public Object mo41788g(Object obj) {
                return this.f35670c.mo41788g(obj);
            }
        }

        public AbstractC11707f() {
        }

        /* renamed from: h */
        public static ImmutableList m41781h(Map map, Comparator comparator) {
            return new d(comparator, map).immutableSortedCopy(map.keySet());
        }

        /* renamed from: a */
        public final AbstractC11707f m41782a() {
            return new c(this, this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public final int m41783b(Object obj, Map map) {
            Integer num = (Integer) map.get(obj);
            if (num != null) {
                return num.intValue();
            }
            boolean zIsInterface = mo41787f(obj).isInterface();
            Iterator<T> it = mo41786e(obj).iterator();
            int iMax = zIsInterface;
            while (it.hasNext()) {
                iMax = Math.max(iMax, m41783b(it.next(), map));
            }
            Object objMo41788g = mo41788g(obj);
            int iMax2 = iMax;
            if (objMo41788g != null) {
                iMax2 = Math.max(iMax, m41783b(objMo41788g, map));
            }
            int i11 = iMax2 + 1;
            map.put(obj, Integer.valueOf(i11));
            return i11;
        }

        /* renamed from: c */
        public ImmutableList mo41784c(Iterable iterable) {
            HashMap mapM41219p = Maps.m41219p();
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                m41783b(it.next(), mapM41219p);
            }
            return m41781h(mapM41219p, Ordering.natural().reverse());
        }

        /* renamed from: d */
        public final ImmutableList m41785d(Object obj) {
            return mo41784c(ImmutableList.m40887of(obj));
        }

        /* renamed from: e */
        public abstract Iterable mo41786e(Object obj);

        /* renamed from: f */
        public abstract Class mo41787f(Object obj);

        /* renamed from: g */
        public abstract Object mo41788g(Object obj);

        public /* synthetic */ AbstractC11707f(C11702a c11702a) {
            this();
        }
    }

    public /* synthetic */ TypeToken(Type type, C11702a c11702a) {
        this(type);
    }

    private static C11706e any(Type[] typeArr) {
        return new C11706e(typeArr, true);
    }

    @CheckForNull
    private TypeToken<? super T> boundAsSuperclass(Type type) {
        TypeToken<? super T> typeToken = (TypeToken<? super T>) m41770of(type);
        if (typeToken.getRawType().isInterface()) {
            return null;
        }
        return typeToken;
    }

    private ImmutableList<TypeToken<? super T>> boundsAsInterfaces(Type[] typeArr) {
        ImmutableList.C11408a c11408aBuilder = ImmutableList.builder();
        for (Type type : typeArr) {
            TypeToken<?> typeTokenM41770of = m41770of(type);
            if (typeTokenM41770of.getRawType().isInterface()) {
                c11408aBuilder.mo40883a(typeTokenM41770of);
            }
        }
        return c11408aBuilder.m40902l();
    }

    private static Type canonicalizeTypeArg(TypeVariable<?> typeVariable, Type type) {
        return type instanceof WildcardType ? canonicalizeWildcardType(typeVariable, (WildcardType) type) : canonicalizeWildcardsInType(type);
    }

    private static WildcardType canonicalizeWildcardType(TypeVariable<?> typeVariable, WildcardType wildcardType) {
        Type[] bounds = typeVariable.getBounds();
        ArrayList arrayList = new ArrayList();
        for (Type type : wildcardType.getUpperBounds()) {
            if (!any(bounds).m41779a(type)) {
                arrayList.add(canonicalizeWildcardsInType(type));
            }
        }
        return new Types.WildcardTypeImpl(wildcardType.getLowerBounds(), (Type[]) arrayList.toArray(new Type[0]));
    }

    private static ParameterizedType canonicalizeWildcardsInParameterizedType(ParameterizedType parameterizedType) {
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
            actualTypeArguments[i11] = canonicalizeTypeArg(typeParameters[i11], actualTypeArguments[i11]);
        }
        return Types.m41808n(parameterizedType.getOwnerType(), cls, actualTypeArguments);
    }

    private static Type canonicalizeWildcardsInType(Type type) {
        return type instanceof ParameterizedType ? canonicalizeWildcardsInParameterizedType((ParameterizedType) type) : type instanceof GenericArrayType ? Types.m41805k(canonicalizeWildcardsInType(((GenericArrayType) type).getGenericComponentType())) : type;
    }

    private static C11706e every(Type[] typeArr) {
        return new C11706e(typeArr, false);
    }

    private TypeToken<? extends T> getArraySubtype(Class<?> cls) {
        Class<?> componentType = cls.getComponentType();
        if (componentType != null) {
            TypeToken<?> componentType2 = getComponentType();
            Objects.requireNonNull(componentType2);
            return (TypeToken<? extends T>) m41770of(newArrayClassOrGenericArrayType(componentType2.getSubtype(componentType).runtimeType));
        }
        String strValueOf = String.valueOf(cls);
        String strValueOf2 = String.valueOf(this);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append(" does not appear to be a subtype of ");
        sb2.append(strValueOf2);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TypeToken<? super T> getArraySupertype(Class<? super T> cls) {
        TypeToken<?> componentType = getComponentType();
        if (componentType != 0) {
            Class<?> componentType2 = cls.getComponentType();
            Objects.requireNonNull(componentType2);
            return (TypeToken<? super T>) m41770of(newArrayClassOrGenericArrayType(componentType.getSupertype(componentType2).runtimeType));
        }
        String strValueOf = String.valueOf(cls);
        String strValueOf2 = String.valueOf(this);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 23 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append(" isn't a super type of ");
        sb2.append(strValueOf2);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C11727e getCovariantTypeResolver() {
        C11727e c11727e = this.covariantTypeResolver;
        if (c11727e != null) {
            return c11727e;
        }
        C11727e c11727eM41824d = C11727e.m41824d(this.runtimeType);
        this.covariantTypeResolver = c11727eM41824d;
        return c11727eM41824d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C11727e getInvariantTypeResolver() {
        C11727e c11727e = this.invariantTypeResolver;
        if (c11727e != null) {
            return c11727e;
        }
        C11727e c11727eM41826f = C11727e.m41826f(this.runtimeType);
        this.invariantTypeResolver = c11727eM41826f;
        return c11727eM41826f;
    }

    @CheckForNull
    private Type getOwnerTypeIfPresent() {
        Type type = this.runtimeType;
        if (type instanceof ParameterizedType) {
            return ((ParameterizedType) type).getOwnerType();
        }
        if (type instanceof Class) {
            return ((Class) type).getEnclosingClass();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImmutableSet<Class<? super T>> getRawTypes() {
        ImmutableSet.C11429a c11429aBuilder = ImmutableSet.builder();
        new C11705d(this, c11429aBuilder).m41849a(this.runtimeType);
        return c11429aBuilder.mo40976m();
    }

    private TypeToken<? extends T> getSubtypeFromLowerBounds(Class<?> cls, Type[] typeArr) {
        if (typeArr.length > 0) {
            return (TypeToken<? extends T>) m41770of(typeArr[0]).getSubtype(cls);
        }
        String strValueOf = String.valueOf(cls);
        String strValueOf2 = String.valueOf(this);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 21 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append(" isn't a subclass of ");
        sb2.append(strValueOf2);
        throw new IllegalArgumentException(sb2.toString());
    }

    private TypeToken<? super T> getSupertypeFromUpperBounds(Class<? super T> cls, Type[] typeArr) {
        for (Type type : typeArr) {
            TypeToken<?> typeTokenM41770of = m41770of(type);
            if (typeTokenM41770of.isSubtypeOf(cls)) {
                return (TypeToken<? super T>) typeTokenM41770of.getSupertype(cls);
            }
        }
        String strValueOf = String.valueOf(cls);
        String strValueOf2 = String.valueOf(this);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 23 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append(" isn't a super type of ");
        sb2.append(strValueOf2);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: is */
    private boolean m41768is(Type type, TypeVariable<?> typeVariable) {
        if (this.runtimeType.equals(type)) {
            return true;
        }
        if (!(type instanceof WildcardType)) {
            return canonicalizeWildcardsInType(this.runtimeType).equals(canonicalizeWildcardsInType(type));
        }
        WildcardType wildcardTypeCanonicalizeWildcardType = canonicalizeWildcardType(typeVariable, (WildcardType) type);
        return every(wildcardTypeCanonicalizeWildcardType.getUpperBounds()).m41780b(this.runtimeType) && every(wildcardTypeCanonicalizeWildcardType.getLowerBounds()).m41779a(this.runtimeType);
    }

    private boolean isOwnedBySubtypeOf(Type type) {
        Iterator<Object> it = getTypes().iterator();
        while (it.hasNext()) {
            Type ownerTypeIfPresent = ((TypeToken) it.next()).getOwnerTypeIfPresent();
            if (ownerTypeIfPresent != null && m41770of(ownerTypeIfPresent).isSubtypeOf(type)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSubtypeOfArrayType(GenericArrayType genericArrayType) {
        Type type = this.runtimeType;
        if (!(type instanceof Class)) {
            if (type instanceof GenericArrayType) {
                return m41770of(((GenericArrayType) type).getGenericComponentType()).isSubtypeOf(genericArrayType.getGenericComponentType());
            }
            return false;
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            return m41769of((Class) cls.getComponentType()).isSubtypeOf(genericArrayType.getGenericComponentType());
        }
        return false;
    }

    private boolean isSubtypeOfParameterizedType(ParameterizedType parameterizedType) {
        Class<? super Object> rawType = m41770of(parameterizedType).getRawType();
        if (!someRawTypeIsSubclassOf(rawType)) {
            return false;
        }
        TypeVariable<Class<? super Object>>[] typeParameters = rawType.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i11 = 0; i11 < typeParameters.length; i11++) {
            if (!m41770of(getCovariantTypeResolver().m41830j(typeParameters[i11])).m41768is(actualTypeArguments[i11], typeParameters[i11])) {
                return false;
            }
        }
        return Modifier.isStatic(((Class) parameterizedType.getRawType()).getModifiers()) || parameterizedType.getOwnerType() == null || isOwnedBySubtypeOf(parameterizedType.getOwnerType());
    }

    private boolean isSupertypeOfArray(GenericArrayType genericArrayType) {
        Type type = this.runtimeType;
        if (type instanceof Class) {
            Class cls = (Class) type;
            return !cls.isArray() ? cls.isAssignableFrom(Object[].class) : m41770of(genericArrayType.getGenericComponentType()).isSubtypeOf(cls.getComponentType());
        }
        if (type instanceof GenericArrayType) {
            return m41770of(genericArrayType.getGenericComponentType()).isSubtypeOf(((GenericArrayType) this.runtimeType).getGenericComponentType());
        }
        return false;
    }

    private boolean isWrapper() {
        return AbstractC11696d.m41762b().contains(this.runtimeType);
    }

    private static Type newArrayClassOrGenericArrayType(Type type) {
        return Types.JavaVersion.JAVA7.newArrayType(type);
    }

    /* renamed from: of */
    public static <T> TypeToken<T> m41769of(Class<T> cls) {
        return new SimpleTypeToken(cls);
    }

    private TypeToken<?> resolveSupertype(Type type) {
        TypeToken<?> typeTokenM41770of = m41770of(getCovariantTypeResolver().m41830j(type));
        typeTokenM41770of.covariantTypeResolver = this.covariantTypeResolver;
        typeTokenM41770of.invariantTypeResolver = this.invariantTypeResolver;
        return typeTokenM41770of;
    }

    private Type resolveTypeArgsForSubclass(Class<?> cls) {
        if ((this.runtimeType instanceof Class) && (cls.getTypeParameters().length == 0 || getRawType().getTypeParameters().length != 0)) {
            return cls;
        }
        TypeToken genericType = toGenericType(cls);
        return new C11727e().m41834n(genericType.getSupertype(getRawType()).runtimeType, this.runtimeType).m41830j(genericType.runtimeType);
    }

    private boolean someRawTypeIsSubclassOf(Class<?> cls) {
        AbstractC11593e1 it = getRawTypes().iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom((Class) it.next())) {
                return true;
            }
        }
        return false;
    }

    @VisibleForTesting
    public static <T> TypeToken<? extends T> toGenericType(Class<T> cls) {
        if (cls.isArray()) {
            return (TypeToken<? extends T>) m41770of(Types.m41805k(toGenericType(cls.getComponentType()).runtimeType));
        }
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type type = (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) ? null : toGenericType(cls.getEnclosingClass()).runtimeType;
        return (typeParameters.length > 0 || !(type == null || type == cls.getEnclosingClass())) ? (TypeToken<? extends T>) m41770of(Types.m41808n(type, cls, typeParameters)) : m41769of((Class) cls);
    }

    public final AbstractC11723a constructor(Constructor<?> constructor) {
        AbstractC11267o.m40611l(constructor.getDeclaringClass() == getRawType(), "%s not declared by %s", constructor, getRawType());
        return new C11703b(constructor);
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof TypeToken) {
            return this.runtimeType.equals(((TypeToken) obj).runtimeType);
        }
        return false;
    }

    @CheckForNull
    public final TypeToken<?> getComponentType() {
        Type typeM41804j = Types.m41804j(this.runtimeType);
        if (typeM41804j == null) {
            return null;
        }
        return m41770of(typeM41804j);
    }

    public final ImmutableList<TypeToken<? super T>> getGenericInterfaces() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundsAsInterfaces(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return boundsAsInterfaces(((WildcardType) type).getUpperBounds());
        }
        ImmutableList.C11408a c11408aBuilder = ImmutableList.builder();
        for (Type type2 : getRawType().getGenericInterfaces()) {
            c11408aBuilder.mo40883a(resolveSupertype(type2));
        }
        return c11408aBuilder.m40902l();
    }

    @CheckForNull
    public final TypeToken<? super T> getGenericSuperclass() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundAsSuperclass(((TypeVariable) type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return boundAsSuperclass(((WildcardType) type).getUpperBounds()[0]);
        }
        Type genericSuperclass = getRawType().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return (TypeToken<? super T>) resolveSupertype(genericSuperclass);
    }

    public final Class<? super T> getRawType() {
        return (Class) getRawTypes().iterator().next();
    }

    public final TypeToken<? extends T> getSubtype(Class<?> cls) {
        AbstractC11267o.m40610k(!(this.runtimeType instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this);
        Type type = this.runtimeType;
        if (type instanceof WildcardType) {
            return getSubtypeFromLowerBounds(cls, ((WildcardType) type).getLowerBounds());
        }
        if (isArray()) {
            return getArraySubtype(cls);
        }
        AbstractC11267o.m40611l(getRawType().isAssignableFrom(cls), "%s isn't a subclass of %s", cls, this);
        TypeToken<? extends T> typeToken = (TypeToken<? extends T>) m41770of(resolveTypeArgsForSubclass(cls));
        AbstractC11267o.m40611l(typeToken.isSubtypeOf((TypeToken<?>) this), "%s does not appear to be a subtype of %s", typeToken, this);
        return typeToken;
    }

    public final TypeToken<? super T> getSupertype(Class<? super T> cls) {
        AbstractC11267o.m40611l(someRawTypeIsSubclassOf(cls), "%s is not a super class of %s", cls, this);
        Type type = this.runtimeType;
        return type instanceof TypeVariable ? getSupertypeFromUpperBounds(cls, ((TypeVariable) type).getBounds()) : type instanceof WildcardType ? getSupertypeFromUpperBounds(cls, ((WildcardType) type).getUpperBounds()) : cls.isArray() ? getArraySupertype(cls) : (TypeToken<? super T>) resolveSupertype(toGenericType(cls).runtimeType);
    }

    public final Type getType() {
        return this.runtimeType;
    }

    public final TypeToken<T>.TypeSet getTypes() {
        return new TypeSet();
    }

    public int hashCode() {
        return this.runtimeType.hashCode();
    }

    public final boolean isArray() {
        return getComponentType() != null;
    }

    public final boolean isPrimitive() {
        Type type = this.runtimeType;
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    public final boolean isSubtypeOf(TypeToken<?> typeToken) {
        return isSubtypeOf(typeToken.getType());
    }

    public final boolean isSupertypeOf(TypeToken<?> typeToken) {
        return typeToken.isSubtypeOf(getType());
    }

    public final AbstractC11723a method(Method method) {
        AbstractC11267o.m40611l(someRawTypeIsSubclassOf(method.getDeclaringClass()), "%s not declared by %s", method, this);
        return new C11702a(method);
    }

    @CanIgnoreReturnValue
    public final TypeToken<T> rejectTypeVariables() {
        new C11704c().m41849a(this.runtimeType);
        return this;
    }

    public final TypeToken<?> resolveType(Type type) {
        AbstractC11267o.m40615p(type);
        return m41770of(getInvariantTypeResolver().m41830j(type));
    }

    public String toString() {
        return Types.m41814t(this.runtimeType);
    }

    public final TypeToken<T> unwrap() {
        return isWrapper() ? m41769of(AbstractC11696d.m41763c((Class) this.runtimeType)) : this;
    }

    public final <X> TypeToken<T> where(AbstractC11726d abstractC11726d, TypeToken<X> typeToken) {
        new C11727e();
        throw null;
    }

    public final TypeToken<T> wrap() {
        return isPrimitive() ? m41769of(AbstractC11696d.m41764d((Class) this.runtimeType)) : this;
    }

    public Object writeReplace() {
        return m41770of(new C11727e().m41830j(this.runtimeType));
    }

    public final class InterfaceSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;
        private final transient TypeToken<T>.TypeSet allTypes;

        @CheckForNull
        private transient ImmutableSet<TypeToken<? super T>> interfaces;

        /* renamed from: com.google.common.reflect.TypeToken$InterfaceSet$a */
        public class C11699a implements InterfaceC11268p {
            public C11699a(InterfaceSet interfaceSet) {
            }

            @Override // com.google.common.base.InterfaceC11268p
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean apply(Class cls) {
                return cls.isInterface();
            }
        }

        public InterfaceSet(TypeToken<T>.TypeSet typeSet) {
            super();
            this.allTypes = typeSet;
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().interfaces();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet classes() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet interfaces() {
            return this;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set<Class<? super T>> rawTypes() {
            return AbstractC11619r.m41534i(AbstractC11707f.f35667b.mo41784c(TypeToken.this.getRawTypes())).m41535f(new C11699a(this)).m41537l();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.interfaces;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> immutableSetM41537l = AbstractC11619r.m41534i(this.allTypes).m41535f(TypeFilter.INTERFACE_ONLY).m41537l();
            this.interfaces = immutableSetM41537l;
            return immutableSetM41537l;
        }
    }

    public class TypeSet extends AbstractC11583b0 implements Serializable {
        private static final long serialVersionUID = 0;

        @CheckForNull
        private transient ImmutableSet<TypeToken<? super T>> types;

        public TypeSet() {
        }

        public TypeToken<T>.TypeSet classes() {
            return new ClassSet(TypeToken.this, null);
        }

        public TypeToken<T>.TypeSet interfaces() {
            return new InterfaceSet(this);
        }

        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf((Collection) AbstractC11707f.f35667b.mo41784c(TypeToken.this.getRawTypes()));
        }

        @Override // com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.types;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> immutableSetM41537l = AbstractC11619r.m41534i(AbstractC11707f.f35666a.m41785d(TypeToken.this)).m41535f(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).m41537l();
            this.types = immutableSetM41537l;
            return immutableSetM41537l;
        }
    }

    public TypeToken() {
        Type typeCapture = capture();
        this.runtimeType = typeCapture;
        AbstractC11267o.m40624y(!(typeCapture instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", typeCapture);
    }

    /* renamed from: of */
    public static TypeToken<?> m41770of(Type type) {
        return new SimpleTypeToken(type);
    }

    public final boolean isSubtypeOf(Type type) {
        AbstractC11267o.m40615p(type);
        if (type instanceof WildcardType) {
            return any(((WildcardType) type).getLowerBounds()).m41780b(this.runtimeType);
        }
        Type type2 = this.runtimeType;
        if (type2 instanceof WildcardType) {
            return any(((WildcardType) type2).getUpperBounds()).m41779a(type);
        }
        if (type2 instanceof TypeVariable) {
            return type2.equals(type) || any(((TypeVariable) this.runtimeType).getBounds()).m41779a(type);
        }
        if (type2 instanceof GenericArrayType) {
            return m41770of(type).isSupertypeOfArray((GenericArrayType) this.runtimeType);
        }
        if (type instanceof Class) {
            return someRawTypeIsSubclassOf((Class) type);
        }
        if (type instanceof ParameterizedType) {
            return isSubtypeOfParameterizedType((ParameterizedType) type);
        }
        if (type instanceof GenericArrayType) {
            return isSubtypeOfArrayType((GenericArrayType) type);
        }
        return false;
    }

    public final boolean isSupertypeOf(Type type) {
        return m41770of(type).isSubtypeOf(getType());
    }

    public final <X> TypeToken<T> where(AbstractC11726d abstractC11726d, Class<X> cls) {
        return where(abstractC11726d, m41769of((Class) cls));
    }

    public TypeToken(Class<?> cls) {
        Type typeCapture = super.capture();
        if (typeCapture instanceof Class) {
            this.runtimeType = typeCapture;
        } else {
            this.runtimeType = C11727e.m41824d(cls).m41830j(typeCapture);
        }
    }

    private TypeToken(Type type) {
        this.runtimeType = (Type) AbstractC11267o.m40615p(type);
    }
}
