package com.google.common.reflect;

import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.C11261i;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.common.reflect.Types;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.text.Typography;

/* renamed from: com.google.common.reflect.e */
/* loaded from: classes5.dex */
public final class C11727e {

    /* renamed from: a */
    public final c f35684a;

    /* renamed from: com.google.common.reflect.e$a */
    public class a extends AbstractC11728f {

        /* renamed from: b */
        public final /* synthetic */ Map f35685b;

        /* renamed from: c */
        public final /* synthetic */ Type f35686c;

        public a(Map map, Type type) {
            this.f35685b = map;
            this.f35686c = type;
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: b */
        public void mo41778b(Class cls) {
            if (this.f35686c instanceof WildcardType) {
                return;
            }
            String strValueOf = String.valueOf(cls);
            String strValueOf2 = String.valueOf(this.f35686c);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25 + strValueOf2.length());
            sb2.append("No type mapping from ");
            sb2.append(strValueOf);
            sb2.append(" to ");
            sb2.append(strValueOf2);
            throw new IllegalArgumentException(sb2.toString());
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: c */
        public void mo41774c(GenericArrayType genericArrayType) {
            Type type = this.f35686c;
            if (type instanceof WildcardType) {
                return;
            }
            Type typeM41804j = Types.m41804j(type);
            AbstractC11267o.m40610k(typeM41804j != null, "%s is not an array type.", this.f35686c);
            C11727e.m41827g(this.f35685b, genericArrayType.getGenericComponentType(), typeM41804j);
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: d */
        public void mo41775d(ParameterizedType parameterizedType) {
            Type type = this.f35686c;
            if (type instanceof WildcardType) {
                return;
            }
            ParameterizedType parameterizedType2 = (ParameterizedType) C11727e.m41825e(ParameterizedType.class, type);
            if (parameterizedType.getOwnerType() != null && parameterizedType2.getOwnerType() != null) {
                C11727e.m41827g(this.f35685b, parameterizedType.getOwnerType(), parameterizedType2.getOwnerType());
            }
            AbstractC11267o.m40611l(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, this.f35686c);
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
            AbstractC11267o.m40611l(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, parameterizedType2);
            for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
                C11727e.m41827g(this.f35685b, actualTypeArguments[i11], actualTypeArguments2[i11]);
            }
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: e */
        public void mo41776e(TypeVariable typeVariable) {
            this.f35685b.put(new d(typeVariable), this.f35686c);
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: f */
        public void mo41777f(WildcardType wildcardType) {
            Type type = this.f35686c;
            if (type instanceof WildcardType) {
                WildcardType wildcardType2 = (WildcardType) type;
                Type[] upperBounds = wildcardType.getUpperBounds();
                Type[] upperBounds2 = wildcardType2.getUpperBounds();
                Type[] lowerBounds = wildcardType.getLowerBounds();
                Type[] lowerBounds2 = wildcardType2.getLowerBounds();
                AbstractC11267o.m40611l(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, this.f35686c);
                for (int i11 = 0; i11 < upperBounds.length; i11++) {
                    C11727e.m41827g(this.f35685b, upperBounds[i11], upperBounds2[i11]);
                }
                for (int i12 = 0; i12 < lowerBounds.length; i12++) {
                    C11727e.m41827g(this.f35685b, lowerBounds[i12], lowerBounds2[i12]);
                }
            }
        }
    }

    /* renamed from: com.google.common.reflect.e$b */
    public static final class b extends AbstractC11728f {

        /* renamed from: b */
        public final Map f35687b = Maps.m41219p();

        /* renamed from: g */
        public static ImmutableMap m41836g(Type type) {
            AbstractC11267o.m40615p(type);
            b bVar = new b();
            bVar.m41849a(type);
            return ImmutableMap.copyOf(bVar.f35687b);
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: b */
        public void mo41778b(Class cls) {
            m41849a(cls.getGenericSuperclass());
            m41849a(cls.getGenericInterfaces());
        }

        @Override // com.google.common.reflect.AbstractC11728f
        /* renamed from: d */
        public void mo41775d(ParameterizedType parameterizedType) {
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            AbstractC11267o.m40620u(typeParameters.length == actualTypeArguments.length);
            for (int i11 = 0; i11 < typeParameters.length; i11++) {
                m41837h(new d(typeParameters[i11]), actualTypeArguments[i11]);
            }
            m41849a(cls);
            m41849a(parameterizedType.getOwnerType());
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

        /* renamed from: h */
        public final void m41837h(d dVar, Type type) {
            if (this.f35687b.containsKey(dVar)) {
                return;
            }
            Type type2 = type;
            while (type2 != null) {
                if (dVar.m41842a(type2)) {
                    while (type != null) {
                        type = (Type) this.f35687b.remove(d.m41841c(type));
                    }
                    return;
                }
                type2 = (Type) this.f35687b.get(d.m41841c(type2));
            }
            this.f35687b.put(dVar, type);
        }
    }

    /* renamed from: com.google.common.reflect.e$d */
    public static final class d {

        /* renamed from: a */
        public final TypeVariable f35691a;

        public d(TypeVariable typeVariable) {
            this.f35691a = (TypeVariable) AbstractC11267o.m40615p(typeVariable);
        }

        /* renamed from: c */
        public static d m41841c(Type type) {
            if (type instanceof TypeVariable) {
                return new d((TypeVariable) type);
            }
            return null;
        }

        /* renamed from: a */
        public boolean m41842a(Type type) {
            if (type instanceof TypeVariable) {
                return m41843b((TypeVariable) type);
            }
            return false;
        }

        /* renamed from: b */
        public final boolean m41843b(TypeVariable typeVariable) {
            return this.f35691a.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && this.f35691a.getName().equals(typeVariable.getName());
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return m41843b(((d) obj).f35691a);
            }
            return false;
        }

        public int hashCode() {
            return AbstractC11264l.m40590b(this.f35691a.getGenericDeclaration(), this.f35691a.getName());
        }

        public String toString() {
            return this.f35691a.toString();
        }
    }

    /* renamed from: com.google.common.reflect.e$e */
    public static class e {

        /* renamed from: b */
        public static final e f35692b = new e();

        /* renamed from: a */
        public final AtomicInteger f35693a;

        /* renamed from: com.google.common.reflect.e$e$a */
        public class a extends e {

            /* renamed from: c */
            public final /* synthetic */ TypeVariable f35694c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(e eVar, AtomicInteger atomicInteger, TypeVariable typeVariable) {
                super(atomicInteger, null);
                this.f35694c = typeVariable;
            }

            @Override // com.google.common.reflect.C11727e.e
            /* renamed from: b */
            public TypeVariable mo41845b(Type[] typeArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(typeArr));
                linkedHashSet.addAll(Arrays.asList(this.f35694c.getBounds()));
                if (linkedHashSet.size() > 1) {
                    linkedHashSet.remove(Object.class);
                }
                return super.mo41845b((Type[]) linkedHashSet.toArray(new Type[0]));
            }
        }

        public /* synthetic */ e(AtomicInteger atomicInteger, a aVar) {
            this(atomicInteger);
        }

        /* renamed from: a */
        public final Type m41844a(Type type) {
            AbstractC11267o.m40615p(type);
            if ((type instanceof Class) || (type instanceof TypeVariable)) {
                return type;
            }
            if (type instanceof GenericArrayType) {
                return Types.m41805k(m41848e().m41844a(((GenericArrayType) type).getGenericComponentType()));
            }
            if (!(type instanceof ParameterizedType)) {
                if (!(type instanceof WildcardType)) {
                    throw new AssertionError("must have been one of the known types");
                }
                WildcardType wildcardType = (WildcardType) type;
                return wildcardType.getLowerBounds().length == 0 ? mo41845b(wildcardType.getUpperBounds()) : type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
                actualTypeArguments[i11] = m41847d(typeParameters[i11]).m41844a(actualTypeArguments[i11]);
            }
            return Types.m41808n(m41848e().m41846c(parameterizedType.getOwnerType()), cls, actualTypeArguments);
        }

        /* renamed from: b */
        public TypeVariable mo41845b(Type[] typeArr) {
            int iIncrementAndGet = this.f35693a.incrementAndGet();
            String strM40572e = C11261i.m40566f(Typography.amp).m40572e(typeArr);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strM40572e).length() + 33);
            sb2.append("capture#");
            sb2.append(iIncrementAndGet);
            sb2.append("-of ? extends ");
            sb2.append(strM40572e);
            return Types.m41806l(e.class, sb2.toString(), typeArr);
        }

        /* renamed from: c */
        public final Type m41846c(Type type) {
            if (type == null) {
                return null;
            }
            return m41844a(type);
        }

        /* renamed from: d */
        public final e m41847d(TypeVariable typeVariable) {
            return new a(this, this.f35693a, typeVariable);
        }

        /* renamed from: e */
        public final e m41848e() {
            return new e(this.f35693a);
        }

        public e() {
            this(new AtomicInteger());
        }

        public e(AtomicInteger atomicInteger) {
            this.f35693a = atomicInteger;
        }
    }

    public /* synthetic */ C11727e(c cVar, a aVar) {
        this(cVar);
    }

    /* renamed from: d */
    public static C11727e m41824d(Type type) {
        return new C11727e().m41835o(b.m41836g(type));
    }

    /* renamed from: e */
    public static Object m41825e(Class cls, Object obj) {
        try {
            return cls.cast(obj);
        } catch (ClassCastException unused) {
            String strValueOf = String.valueOf(obj);
            String simpleName = cls.getSimpleName();
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 10 + simpleName.length());
            sb2.append(strValueOf);
            sb2.append(" is not a ");
            sb2.append(simpleName);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    /* renamed from: f */
    public static C11727e m41826f(Type type) {
        return new C11727e().m41835o(b.m41836g(e.f35692b.m41844a(type)));
    }

    /* renamed from: g */
    public static void m41827g(Map map, Type type, Type type2) {
        if (type.equals(type2)) {
            return;
        }
        new a(map, type2).m41849a(type);
    }

    /* renamed from: h */
    public final Type m41828h(GenericArrayType genericArrayType) {
        return Types.m41805k(m41830j(genericArrayType.getGenericComponentType()));
    }

    /* renamed from: i */
    public final ParameterizedType m41829i(ParameterizedType parameterizedType) {
        Type ownerType = parameterizedType.getOwnerType();
        return Types.m41808n(ownerType == null ? null : m41830j(ownerType), (Class) m41830j(parameterizedType.getRawType()), m41831k(parameterizedType.getActualTypeArguments()));
    }

    /* renamed from: j */
    public Type m41830j(Type type) {
        AbstractC11267o.m40615p(type);
        return type instanceof TypeVariable ? this.f35684a.m41838a((TypeVariable) type) : type instanceof ParameterizedType ? m41829i((ParameterizedType) type) : type instanceof GenericArrayType ? m41828h((GenericArrayType) type) : type instanceof WildcardType ? m41833m((WildcardType) type) : type;
    }

    /* renamed from: k */
    public final Type[] m41831k(Type[] typeArr) {
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i11 = 0; i11 < typeArr.length; i11++) {
            typeArr2[i11] = m41830j(typeArr[i11]);
        }
        return typeArr2;
    }

    /* renamed from: l */
    public Type[] m41832l(Type[] typeArr) {
        for (int i11 = 0; i11 < typeArr.length; i11++) {
            typeArr[i11] = m41830j(typeArr[i11]);
        }
        return typeArr;
    }

    /* renamed from: m */
    public final WildcardType m41833m(WildcardType wildcardType) {
        return new Types.WildcardTypeImpl(m41831k(wildcardType.getLowerBounds()), m41831k(wildcardType.getUpperBounds()));
    }

    /* renamed from: n */
    public C11727e m41834n(Type type, Type type2) {
        HashMap mapM41219p = Maps.m41219p();
        m41827g(mapM41219p, (Type) AbstractC11267o.m40615p(type), (Type) AbstractC11267o.m40615p(type2));
        return m41835o(mapM41219p);
    }

    /* renamed from: o */
    public C11727e m41835o(Map map) {
        return new C11727e(this.f35684a.m41840c(map));
    }

    /* renamed from: com.google.common.reflect.e$c */
    public static class c {

        /* renamed from: a */
        public final ImmutableMap f35688a;

        /* renamed from: com.google.common.reflect.e$c$a */
        public class a extends c {

            /* renamed from: b */
            public final /* synthetic */ TypeVariable f35689b;

            /* renamed from: c */
            public final /* synthetic */ c f35690c;

            public a(c cVar, TypeVariable typeVariable, c cVar2) {
                this.f35689b = typeVariable;
                this.f35690c = cVar2;
            }

            @Override // com.google.common.reflect.C11727e.c
            /* renamed from: b */
            public Type mo41839b(TypeVariable typeVariable, c cVar) {
                return typeVariable.getGenericDeclaration().equals(this.f35689b.getGenericDeclaration()) ? typeVariable : this.f35690c.mo41839b(typeVariable, cVar);
            }
        }

        public c() {
            this.f35688a = ImmutableMap.m40915of();
        }

        /* renamed from: a */
        public final Type m41838a(TypeVariable typeVariable) {
            return mo41839b(typeVariable, new a(this, typeVariable, this));
        }

        /* renamed from: b */
        public Type mo41839b(TypeVariable typeVariable, c cVar) {
            Type type = (Type) this.f35688a.get(new d(typeVariable));
            a aVar = null;
            if (type != null) {
                return new C11727e(cVar, aVar).m41830j(type);
            }
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length != 0) {
                Type[] typeArrM41831k = new C11727e(cVar, aVar).m41831k(bounds);
                if (!Types.C11720c.f35674a || !Arrays.equals(bounds, typeArrM41831k)) {
                    return Types.m41806l(typeVariable.getGenericDeclaration(), typeVariable.getName(), typeArrM41831k);
                }
            }
            return typeVariable;
        }

        /* renamed from: c */
        public final c m41840c(Map map) {
            ImmutableMap.C11413b c11413bBuilder = ImmutableMap.builder();
            c11413bBuilder.mo40866g(this.f35688a);
            for (Map.Entry entry : map.entrySet()) {
                d dVar = (d) entry.getKey();
                Type type = (Type) entry.getValue();
                AbstractC11267o.m40610k(!dVar.m41842a(type), "Type variable %s bound to itself", dVar);
                c11413bBuilder.mo40863d(dVar, type);
            }
            return new c(c11413bBuilder.mo40861a());
        }

        public c(ImmutableMap immutableMap) {
            this.f35688a = immutableMap;
        }
    }

    public C11727e() {
        this.f35684a = new c();
    }

    public C11727e(c cVar) {
        this.f35684a = cVar;
    }
}
