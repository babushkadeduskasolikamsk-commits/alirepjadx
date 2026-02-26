package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import okhttp3.C19730t;
import okhttp3.C19769x;
import okhttp3.InterfaceC19693e;
import p315j$.util.Objects;
import p315j$.util.concurrent.ConcurrentHashMap;
import retrofit2.C20780a;
import retrofit2.InterfaceC20782c;
import retrofit2.InterfaceC20786g;

/* renamed from: retrofit2.v */
/* loaded from: classes6.dex */
public final class C20801v {

    /* renamed from: a */
    public final Map f61540a = new ConcurrentHashMap();

    /* renamed from: b */
    public final InterfaceC19693e.a f61541b;

    /* renamed from: c */
    public final C19730t f61542c;

    /* renamed from: d */
    public final List f61543d;

    /* renamed from: e */
    public final List f61544e;

    /* renamed from: f */
    public final Executor f61545f;

    /* renamed from: g */
    public final boolean f61546g;

    /* renamed from: retrofit2.v$a */
    public class a implements InvocationHandler {

        /* renamed from: a */
        public final C20797r f61547a = C20797r.m66566f();

        /* renamed from: b */
        public final Object[] f61548b = new Object[0];

        /* renamed from: c */
        public final /* synthetic */ Class f61549c;

        public a(Class cls) {
            this.f61549c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f61548b;
            }
            return this.f61547a.m66572h(method) ? this.f61547a.mo66571g(method, this.f61549c, obj, objArr) : C20801v.this.m66608c(method).mo66543a(objArr);
        }
    }

    public C20801v(InterfaceC19693e.a aVar, C19730t c19730t, List list, List list2, Executor executor, boolean z11) {
        this.f61541b = aVar;
        this.f61542c = c19730t;
        this.f61543d = list;
        this.f61544e = list2;
        this.f61545f = executor;
        this.f61546g = z11;
    }

    /* renamed from: a */
    public InterfaceC20782c m66606a(Type type, Annotation[] annotationArr) {
        return m66609d(null, type, annotationArr);
    }

    /* renamed from: b */
    public Object m66607b(Class cls) throws SecurityException {
        m66615j(cls);
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    /* renamed from: c */
    public AbstractC20802w m66608c(Method method) {
        AbstractC20802w abstractC20802wM66622b;
        AbstractC20802w abstractC20802w = (AbstractC20802w) this.f61540a.get(method);
        if (abstractC20802w != null) {
            return abstractC20802w;
        }
        synchronized (this.f61540a) {
            try {
                abstractC20802wM66622b = (AbstractC20802w) this.f61540a.get(method);
                if (abstractC20802wM66622b == null) {
                    abstractC20802wM66622b = AbstractC20802w.m66622b(this, method);
                    this.f61540a.put(method, abstractC20802wM66622b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC20802wM66622b;
    }

    /* renamed from: d */
    public InterfaceC20782c m66609d(InterfaceC20782c.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f61544e.indexOf(aVar) + 1;
        int size = this.f61544e.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            InterfaceC20782c interfaceC20782cMo66530a = ((InterfaceC20782c.a) this.f61544e.get(i11)).mo66530a(type, annotationArr, this);
            if (interfaceC20782cMo66530a != null) {
                return interfaceC20782cMo66530a;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                sb2.append("\n   * ");
                sb2.append(((InterfaceC20782c.a) this.f61544e.get(i12)).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f61544e.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(((InterfaceC20782c.a) this.f61544e.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: e */
    public InterfaceC20786g m66610e(InterfaceC20786g.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f61543d.indexOf(aVar) + 1;
        int size = this.f61543d.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            InterfaceC20786g interfaceC20786gMo66514c = ((InterfaceC20786g.a) this.f61543d.get(i11)).mo66514c(type, annotationArr, annotationArr2, this);
            if (interfaceC20786gMo66514c != null) {
                return interfaceC20786gMo66514c;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                sb2.append("\n   * ");
                sb2.append(((InterfaceC20786g.a) this.f61543d.get(i12)).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f61543d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(((InterfaceC20786g.a) this.f61543d.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: f */
    public InterfaceC20786g m66611f(InterfaceC20786g.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f61543d.indexOf(aVar) + 1;
        int size = this.f61543d.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            InterfaceC20786g interfaceC20786gMo66515d = ((InterfaceC20786g.a) this.f61543d.get(i11)).mo66515d(type, annotationArr, this);
            if (interfaceC20786gMo66515d != null) {
                return interfaceC20786gMo66515d;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                sb2.append("\n   * ");
                sb2.append(((InterfaceC20786g.a) this.f61543d.get(i12)).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f61543d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(((InterfaceC20786g.a) this.f61543d.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: g */
    public InterfaceC20786g m66612g(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return m66610e(null, type, annotationArr, annotationArr2);
    }

    /* renamed from: h */
    public InterfaceC20786g m66613h(Type type, Annotation[] annotationArr) {
        return m66611f(null, type, annotationArr);
    }

    /* renamed from: i */
    public InterfaceC20786g m66614i(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f61543d.size();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC20786g interfaceC20786gM66536e = ((InterfaceC20786g.a) this.f61543d.get(i11)).m66536e(type, annotationArr, this);
            if (interfaceC20786gM66536e != null) {
                return interfaceC20786gM66536e;
            }
        }
        return C20780a.d.f61385a;
    }

    /* renamed from: j */
    public final void m66615j(Class cls) throws SecurityException {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                sb2.append(cls2.getName());
                if (cls2 != cls) {
                    sb2.append(" which is an interface of ");
                    sb2.append(cls.getName());
                }
                throw new IllegalArgumentException(sb2.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        if (this.f61546g) {
            C20797r c20797rM66566f = C20797r.m66566f();
            for (Method method : cls.getDeclaredMethods()) {
                if (!c20797rM66566f.m66572h(method) && !Modifier.isStatic(method.getModifiers())) {
                    m66608c(method);
                }
            }
        }
    }

    /* renamed from: retrofit2.v$b */
    public static final class b {

        /* renamed from: a */
        public final C20797r f61551a;

        /* renamed from: b */
        public InterfaceC19693e.a f61552b;

        /* renamed from: c */
        public C19730t f61553c;

        /* renamed from: d */
        public final List f61554d;

        /* renamed from: e */
        public final List f61555e;

        /* renamed from: f */
        public Executor f61556f;

        /* renamed from: g */
        public boolean f61557g;

        public b(C20797r c20797r) {
            this.f61554d = new ArrayList();
            this.f61555e = new ArrayList();
            this.f61551a = c20797r;
        }

        /* renamed from: a */
        public b m66616a(InterfaceC20786g.a aVar) {
            List list = this.f61554d;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        /* renamed from: b */
        public b m66617b(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return m66618c(C19730t.m63290h(str));
        }

        /* renamed from: c */
        public b m66618c(C19730t c19730t) {
            Objects.requireNonNull(c19730t, "baseUrl == null");
            if ("".equals(c19730t.m63302n().get(r0.size() - 1))) {
                this.f61553c = c19730t;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + c19730t);
        }

        /* renamed from: d */
        public C20801v m66619d() {
            if (this.f61553c == null) {
                throw new IllegalStateException("Base URL required.");
            }
            InterfaceC19693e.a c19769x = this.f61552b;
            if (c19769x == null) {
                c19769x = new C19769x();
            }
            InterfaceC19693e.a aVar = c19769x;
            Executor executorMo66568b = this.f61556f;
            if (executorMo66568b == null) {
                executorMo66568b = this.f61551a.mo66568b();
            }
            Executor executor = executorMo66568b;
            ArrayList arrayList = new ArrayList(this.f61555e);
            arrayList.addAll(this.f61551a.m66567a(executor));
            ArrayList arrayList2 = new ArrayList(this.f61554d.size() + 1 + this.f61551a.m66570d());
            arrayList2.add(new C20780a());
            arrayList2.addAll(this.f61554d);
            arrayList2.addAll(this.f61551a.m66569c());
            return new C20801v(aVar, this.f61553c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor, this.f61557g);
        }

        /* renamed from: e */
        public b m66620e(InterfaceC19693e.a aVar) {
            Objects.requireNonNull(aVar, "factory == null");
            this.f61552b = aVar;
            return this;
        }

        /* renamed from: f */
        public b m66621f(C19769x c19769x) {
            Objects.requireNonNull(c19769x, "client == null");
            return m66620e(c19769x);
        }

        public b() {
            this(C20797r.m66566f());
        }
    }
}
