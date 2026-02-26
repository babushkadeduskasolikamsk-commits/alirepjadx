package com.google.gson.internal;

import com.google.gson.InterfaceC12365e;
import com.google.gson.JsonIOException;
import com.google.gson.ReflectionAccessFilter$FilterResult;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import n50.AbstractC19390a;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.gson.internal.b */
/* loaded from: classes.dex */
public final class C12381b {

    /* renamed from: a */
    public final Map f37210a;

    /* renamed from: b */
    public final boolean f37211b;

    /* renamed from: c */
    public final List f37212c;

    /* renamed from: com.google.gson.internal.b$a */
    /* loaded from: classes5.dex */
    public class a implements InterfaceC12434e {
        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            return new TreeSet();
        }
    }

    /* renamed from: com.google.gson.internal.b$b */
    /* loaded from: classes5.dex */
    public class b implements InterfaceC12434e {
        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            return new LinkedHashSet();
        }
    }

    /* renamed from: com.google.gson.internal.b$c */
    /* loaded from: classes5.dex */
    public class c implements InterfaceC12434e {
        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            return new ArrayDeque();
        }
    }

    /* renamed from: com.google.gson.internal.b$d */
    public class d implements InterfaceC12434e {
        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            return new ArrayList();
        }
    }

    /* renamed from: com.google.gson.internal.b$e */
    /* loaded from: classes5.dex */
    public class e implements InterfaceC12434e {
        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            return new ConcurrentSkipListMap();
        }
    }

    /* renamed from: com.google.gson.internal.b$f */
    /* loaded from: classes5.dex */
    public class f implements InterfaceC12434e {
        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            return new ConcurrentHashMap();
        }
    }

    /* renamed from: com.google.gson.internal.b$g */
    /* loaded from: classes5.dex */
    public class g implements InterfaceC12434e {
        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            return new TreeMap();
        }
    }

    /* renamed from: com.google.gson.internal.b$h */
    /* loaded from: classes5.dex */
    public class h implements InterfaceC12434e {
        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            return new LinkedHashMap();
        }
    }

    /* renamed from: com.google.gson.internal.b$i */
    public class i implements InterfaceC12434e {
        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            return new LinkedTreeMap();
        }
    }

    /* renamed from: com.google.gson.internal.b$j */
    public class j implements InterfaceC12434e {

        /* renamed from: a */
        public final /* synthetic */ Class f37213a;

        public j(Class cls) {
            this.f37213a = cls;
        }

        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            try {
                return AbstractC12439j.f37391a.mo44837d(this.f37213a);
            } catch (Exception e11) {
                throw new RuntimeException("Unable to create instance of " + this.f37213a + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e11);
            }
        }
    }

    /* renamed from: com.google.gson.internal.b$k */
    /* loaded from: classes5.dex */
    public class k implements InterfaceC12434e {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC12365e f37215a;

        /* renamed from: b */
        public final /* synthetic */ Type f37216b;

        public k(InterfaceC12365e interfaceC12365e, Type type) {
            this.f37215a = interfaceC12365e;
            this.f37216b = type;
        }

        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            return this.f37215a.mo44624a(this.f37216b);
        }
    }

    /* renamed from: com.google.gson.internal.b$l */
    /* loaded from: classes5.dex */
    public class l implements InterfaceC12434e {

        /* renamed from: a */
        public final /* synthetic */ String f37218a;

        public l(String str) {
            this.f37218a = str;
        }

        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            throw new JsonIOException(this.f37218a);
        }
    }

    /* renamed from: com.google.gson.internal.b$m */
    /* loaded from: classes5.dex */
    public class m implements InterfaceC12434e {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC12365e f37220a;

        /* renamed from: b */
        public final /* synthetic */ Type f37221b;

        public m(InterfaceC12365e interfaceC12365e, Type type) {
            this.f37220a = interfaceC12365e;
            this.f37221b = type;
        }

        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            return this.f37220a.mo44624a(this.f37221b);
        }
    }

    /* renamed from: com.google.gson.internal.b$n */
    /* loaded from: classes5.dex */
    public class n implements InterfaceC12434e {

        /* renamed from: a */
        public final /* synthetic */ String f37223a;

        public n(String str) {
            this.f37223a = str;
        }

        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            throw new JsonIOException(this.f37223a);
        }
    }

    /* renamed from: com.google.gson.internal.b$o */
    /* loaded from: classes5.dex */
    public class o implements InterfaceC12434e {

        /* renamed from: a */
        public final /* synthetic */ String f37225a;

        public o(String str) {
            this.f37225a = str;
        }

        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            throw new JsonIOException(this.f37225a);
        }
    }

    /* renamed from: com.google.gson.internal.b$p */
    /* loaded from: classes5.dex */
    public class p implements InterfaceC12434e {

        /* renamed from: a */
        public final /* synthetic */ Type f37227a;

        public p(Type type) {
            this.f37227a = type;
        }

        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            Type type = this.f37227a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumSet type: " + this.f37227a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f37227a.toString());
        }
    }

    /* renamed from: com.google.gson.internal.b$q */
    /* loaded from: classes5.dex */
    public class q implements InterfaceC12434e {

        /* renamed from: a */
        public final /* synthetic */ Type f37228a;

        public q(Type type) {
            this.f37228a = type;
        }

        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            Type type = this.f37228a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumMap type: " + this.f37228a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return new EnumMap((Class) type2);
            }
            throw new JsonIOException("Invalid EnumMap type: " + this.f37228a.toString());
        }
    }

    /* renamed from: com.google.gson.internal.b$r */
    /* loaded from: classes5.dex */
    public class r implements InterfaceC12434e {

        /* renamed from: a */
        public final /* synthetic */ String f37229a;

        public r(String str) {
            this.f37229a = str;
        }

        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            throw new JsonIOException(this.f37229a);
        }
    }

    /* renamed from: com.google.gson.internal.b$s */
    /* loaded from: classes5.dex */
    public class s implements InterfaceC12434e {

        /* renamed from: a */
        public final /* synthetic */ String f37230a;

        public s(String str) {
            this.f37230a = str;
        }

        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            throw new JsonIOException(this.f37230a);
        }
    }

    /* renamed from: com.google.gson.internal.b$t */
    public class t implements InterfaceC12434e {

        /* renamed from: a */
        public final /* synthetic */ Constructor f37231a;

        public t(Constructor constructor) {
            this.f37231a = constructor;
        }

        @Override // com.google.gson.internal.InterfaceC12434e
        /* renamed from: a */
        public Object mo44695a() {
            try {
                return this.f37231a.newInstance(null);
            } catch (IllegalAccessException e11) {
                throw AbstractC19390a.m62133e(e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC19390a.m62131c(this.f37231a) + "' with no args", e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC19390a.m62131c(this.f37231a) + "' with no args", e13.getCause());
            }
        }
    }

    public C12381b(Map map, boolean z11, List list) {
        this.f37210a = map;
        this.f37211b = z11;
        this.f37212c = list;
    }

    /* renamed from: a */
    public static String m44689a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName();
    }

    /* renamed from: c */
    public static InterfaceC12434e m44690c(Class cls, ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResult) throws NoSuchMethodException, SecurityException {
        String strM62141m;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResult2 = ReflectionAccessFilter$FilterResult.ALLOW;
            if (reflectionAccessFilter$FilterResult == reflectionAccessFilter$FilterResult2 || (AbstractC12437h.m44827a(declaredConstructor, null) && (reflectionAccessFilter$FilterResult != ReflectionAccessFilter$FilterResult.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (reflectionAccessFilter$FilterResult != reflectionAccessFilter$FilterResult2 || (strM62141m = AbstractC19390a.m62141m(declaredConstructor)) == null) ? new t(declaredConstructor) : new s(strM62141m);
            }
            return new r("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static InterfaceC12434e m44691d(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new a() : Set.class.isAssignableFrom(cls) ? new b() : Queue.class.isAssignableFrom(cls) ? new c() : new d();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new e() : ConcurrentMap.class.isAssignableFrom(cls) ? new f() : SortedMap.class.isAssignableFrom(cls) ? new g() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(TypeToken.m44861b(((ParameterizedType) type).getActualTypeArguments()[0]).m44863d())) ? new i() : new h();
        }
        return null;
    }

    /* renamed from: e */
    public static InterfaceC12434e m44692e(Type type, Class cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new p(type);
        }
        if (cls == EnumMap.class) {
            return new q(type);
        }
        return null;
    }

    /* renamed from: b */
    public InterfaceC12434e m44693b(TypeToken typeToken) throws NoSuchMethodException, SecurityException {
        Type typeM44864e = typeToken.m44864e();
        Class clsM44863d = typeToken.m44863d();
        InterfaceC12365e interfaceC12365e = (InterfaceC12365e) this.f37210a.get(typeM44864e);
        if (interfaceC12365e != null) {
            return new k(interfaceC12365e, typeM44864e);
        }
        InterfaceC12365e interfaceC12365e2 = (InterfaceC12365e) this.f37210a.get(clsM44863d);
        if (interfaceC12365e2 != null) {
            return new m(interfaceC12365e2, typeM44864e);
        }
        InterfaceC12434e interfaceC12434eM44692e = m44692e(typeM44864e, clsM44863d);
        if (interfaceC12434eM44692e != null) {
            return interfaceC12434eM44692e;
        }
        ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResultM44828b = AbstractC12437h.m44828b(this.f37212c, clsM44863d);
        InterfaceC12434e interfaceC12434eM44690c = m44690c(clsM44863d, reflectionAccessFilter$FilterResultM44828b);
        if (interfaceC12434eM44690c != null) {
            return interfaceC12434eM44690c;
        }
        InterfaceC12434e interfaceC12434eM44691d = m44691d(typeM44864e, clsM44863d);
        if (interfaceC12434eM44691d != null) {
            return interfaceC12434eM44691d;
        }
        String strM44689a = m44689a(clsM44863d);
        if (strM44689a != null) {
            return new n(strM44689a);
        }
        if (reflectionAccessFilter$FilterResultM44828b == ReflectionAccessFilter$FilterResult.ALLOW) {
            return m44694f(clsM44863d);
        }
        return new o("Unable to create instance of " + clsM44863d + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    /* renamed from: f */
    public final InterfaceC12434e m44694f(Class cls) {
        if (this.f37211b) {
            return new j(cls);
        }
        return new l("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public String toString() {
        return this.f37210a.toString();
    }
}
