package androidx.view;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;
import p483p3.C20045d;

/* renamed from: androidx.lifecycle.q0 */
/* loaded from: classes.dex */
public class C2169q0 {

    /* renamed from: a */
    public final C2177u0 f7862a;

    /* renamed from: b */
    public final b f7863b;

    /* renamed from: c */
    public final AbstractC20042a f7864c;

    /* renamed from: androidx.lifecycle.q0$b */
    public interface b {
        AbstractC2165o0 create(Class cls);

        AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a);
    }

    /* renamed from: androidx.lifecycle.q0$c */
    public static class c implements b {

        /* renamed from: b */
        public static c f7871b;

        /* renamed from: a */
        public static final a f7870a = new a(null);

        /* renamed from: c */
        public static final AbstractC20042a.b f7872c = a.C23499a.f7873a;

        /* renamed from: androidx.lifecycle.q0$c$a */
        public static final class a {

            /* renamed from: androidx.lifecycle.q0$c$a$a, reason: collision with other inner class name */
            public static final class C23499a implements AbstractC20042a.b {

                /* renamed from: a */
                public static final C23499a f7873a = new C23499a();
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final c m10414a() {
                if (c.f7871b == null) {
                    c.f7871b = new c();
                }
                c cVar = c.f7871b;
                Intrinsics.checkNotNull(cVar);
                return cVar;
            }

            public a() {
            }
        }

        @Override // androidx.view.C2169q0.b
        public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
            return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
        }

        @Override // androidx.view.C2169q0.b
        public AbstractC2165o0 create(Class modelClass) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            try {
                Object objNewInstance = modelClass.getDeclaredConstructor(null).newInstance(null);
                Intrinsics.checkNotNullExpressionValue(objNewInstance, "{\n                modelC…wInstance()\n            }");
                return (AbstractC2165o0) objNewInstance;
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e12);
            } catch (NoSuchMethodException e13) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e13);
            }
        }
    }

    /* renamed from: androidx.lifecycle.q0$d */
    public static class d {
        /* renamed from: a */
        public abstract void mo10315a(AbstractC2165o0 abstractC2165o0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2169q0(C2177u0 store, b factory) {
        this(store, factory, null, 4, null);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }

    /* renamed from: a */
    public AbstractC2165o0 m10405a(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return m10406b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, modelClass);
    }

    /* renamed from: b */
    public AbstractC2165o0 m10406b(String key, Class modelClass) {
        AbstractC2165o0 abstractC2165o0Create;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        AbstractC2165o0 abstractC2165o0M10422b = this.f7862a.m10422b(key);
        if (!modelClass.isInstance(abstractC2165o0M10422b)) {
            C20045d c20045d = new C20045d(this.f7864c);
            c20045d.m64330c(c.f7872c, key);
            try {
                abstractC2165o0Create = this.f7863b.create(modelClass, c20045d);
            } catch (AbstractMethodError unused) {
                abstractC2165o0Create = this.f7863b.create(modelClass);
            }
            this.f7862a.m10424d(key, abstractC2165o0Create);
            return abstractC2165o0Create;
        }
        Object obj = this.f7863b;
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar != null) {
            Intrinsics.checkNotNull(abstractC2165o0M10422b);
            dVar.mo10315a(abstractC2165o0M10422b);
        }
        Intrinsics.checkNotNull(abstractC2165o0M10422b, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return abstractC2165o0M10422b;
    }

    /* renamed from: androidx.lifecycle.q0$a */
    public static class a extends c {

        /* renamed from: f */
        public static a f7866f;

        /* renamed from: d */
        public final Application f7868d;

        /* renamed from: e */
        public static final C23497a f7865e = new C23497a(null);

        /* renamed from: g */
        public static final AbstractC20042a.b f7867g = C23497a.C23498a.f7869a;

        /* renamed from: androidx.lifecycle.q0$a$a, reason: collision with other inner class name */
        public static final class C23497a {

            /* renamed from: androidx.lifecycle.q0$a$a$a, reason: collision with other inner class name */
            public static final class C23498a implements AbstractC20042a.b {

                /* renamed from: a */
                public static final C23498a f7869a = new C23498a();
            }

            public /* synthetic */ C23497a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final b m10410a(InterfaceC2179v0 owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                return owner instanceof InterfaceC2164o ? ((InterfaceC2164o) owner).mo1136b1() : c.f7870a.m10414a();
            }

            /* renamed from: b */
            public final a m10411b(Application application) {
                Intrinsics.checkNotNullParameter(application, "application");
                if (a.f7866f == null) {
                    a.f7866f = new a(application);
                }
                a aVar = a.f7866f;
                Intrinsics.checkNotNull(aVar);
                return aVar;
            }

            public C23497a() {
            }
        }

        public a(Application application, int i11) {
            this.f7868d = application;
        }

        @Override // androidx.view.C2169q0.c, androidx.view.C2169q0.b
        public AbstractC2165o0 create(Class modelClass, AbstractC20042a extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            if (this.f7868d != null) {
                return create(modelClass);
            }
            Application application = (Application) extras.mo64326a(f7867g);
            if (application != null) {
                return m10409e(modelClass, application);
            }
            if (AbstractC2138b.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.create(modelClass);
        }

        /* renamed from: e */
        public final AbstractC2165o0 m10409e(Class cls, Application application) {
            if (!AbstractC2138b.class.isAssignableFrom(cls)) {
                return super.create(cls);
            }
            try {
                AbstractC2165o0 abstractC2165o0 = (AbstractC2165o0) cls.getConstructor(Application.class).newInstance(application);
                Intrinsics.checkNotNullExpressionValue(abstractC2165o0, "{\n                try {\n…          }\n            }");
                return abstractC2165o0;
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (NoSuchMethodException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            } catch (InvocationTargetException e14) {
                throw new RuntimeException("Cannot create an instance of " + cls, e14);
            }
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            Intrinsics.checkNotNullParameter(application, "application");
        }

        @Override // androidx.view.C2169q0.c, androidx.view.C2169q0.b
        public AbstractC2165o0 create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Application application = this.f7868d;
            if (application != null) {
                return m10409e(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }

    public C2169q0(C2177u0 store, b factory, AbstractC20042a defaultCreationExtras) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
        this.f7862a = store;
        this.f7863b = factory;
        this.f7864c = defaultCreationExtras;
    }

    public /* synthetic */ C2169q0(C2177u0 c2177u0, b bVar, AbstractC20042a abstractC20042a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2177u0, bVar, (i11 & 4) != 0 ? AbstractC20042a.a.f58777b : abstractC20042a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2169q0(InterfaceC2179v0 owner) {
        this(owner.mo1134W(), a.f7865e.m10410a(owner), AbstractC2173s0.m10418a(owner));
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2169q0(InterfaceC2179v0 owner, b factory) {
        this(owner.mo1134W(), factory, AbstractC2173s0.m10418a(owner));
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }
}
