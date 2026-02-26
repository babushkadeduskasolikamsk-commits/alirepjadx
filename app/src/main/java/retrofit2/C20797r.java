package retrofit2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: retrofit2.r */
/* loaded from: classes6.dex */
public class C20797r {

    /* renamed from: c */
    public static final C20797r f61482c = m66565e();

    /* renamed from: a */
    public final boolean f61483a;

    /* renamed from: b */
    public final Constructor f61484b;

    /* renamed from: retrofit2.r$a */
    public static final class a extends C20797r {

        /* renamed from: retrofit2.r$a$a, reason: collision with other inner class name */
        public static final class ExecutorC23821a implements Executor {

            /* renamed from: a */
            public final Handler f61485a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f61485a.post(runnable);
            }
        }

        public a() {
            super(Build.VERSION.SDK_INT >= 24);
        }

        @Override // retrofit2.C20797r
        /* renamed from: b */
        public Executor mo66568b() {
            return new ExecutorC23821a();
        }

        @Override // retrofit2.C20797r
        /* renamed from: g */
        public Object mo66571g(Method method, Class cls, Object obj, Object... objArr) {
            if (Build.VERSION.SDK_INT >= 26) {
                return super.mo66571g(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }
    }

    public C20797r(boolean z11) throws NoSuchMethodException, SecurityException {
        this.f61483a = z11;
        Constructor declaredConstructor = null;
        if (z11) {
            try {
                declaredConstructor = C20795p.m66563a().getDeclaredConstructor(Class.class, Integer.TYPE);
                declaredConstructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f61484b = declaredConstructor;
    }

    /* renamed from: e */
    public static C20797r m66565e() {
        return "Dalvik".equals(System.getProperty("java.vm.name")) ? new a() : new C20797r(true);
    }

    /* renamed from: f */
    public static C20797r m66566f() {
        return f61482c;
    }

    /* renamed from: a */
    public List m66567a(Executor executor) {
        C20787h c20787h = new C20787h(executor);
        return this.f61483a ? Arrays.asList(C20785f.f61388a, c20787h) : Collections.singletonList(c20787h);
    }

    /* renamed from: b */
    public Executor mo66568b() {
        return null;
    }

    /* renamed from: c */
    public List m66569c() {
        return this.f61483a ? Collections.singletonList(C20793n.f61435a) : Collections.EMPTY_LIST;
    }

    /* renamed from: d */
    public int m66570d() {
        return this.f61483a ? 1 : 0;
    }

    /* renamed from: g */
    public Object mo66571g(Method method, Class cls, Object obj, Object... objArr) {
        Constructor constructor = this.f61484b;
        return (constructor != null ? C20796q.m66564a(constructor.newInstance(cls, -1)) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    /* renamed from: h */
    public boolean m66572h(Method method) {
        return this.f61483a && method.isDefault();
    }
}
