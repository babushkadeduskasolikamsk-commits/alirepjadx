package sd0;

import android.app.Instrumentation;
import android.os.Build;
import androidx.core.util.InterfaceC1615j;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: sd0.h */
/* loaded from: classes3.dex */
public final class C21518h {

    /* renamed from: a */
    public static final C21518h f63774a = new C21518h();

    /* renamed from: b */
    public static final Lazy f63775b = LazyKt.lazy(new Function0() { // from class: sd0.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C21518h.m69045e();
        }
    });

    /* renamed from: c */
    public static final Lazy f63776c = LazyKt.lazy(new Function0() { // from class: sd0.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C21518h.m69046f();
        }
    });

    /* renamed from: d */
    public static final Lazy f63777d = LazyKt.lazy(new Function0() { // from class: sd0.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C21518h.m69048l();
        }
    });

    /* renamed from: e */
    public static final Class m69045e() {
        return Class.forName("android.app.ActivityThread");
    }

    /* renamed from: f */
    public static final InterfaceC1615j m69046f() throws NoSuchMethodException, SecurityException {
        final Method declaredMethod = f63774a.m69049h().getDeclaredMethod("currentActivityThread", null);
        declaredMethod.setAccessible(true);
        return new InterfaceC1615j() { // from class: sd0.g
            @Override // androidx.core.util.InterfaceC1615j
            public final Object get() {
                return C21518h.m69047g(declaredMethod);
            }
        };
    }

    /* renamed from: g */
    public static final Object m69047g(Method method) {
        return method.invoke(f63774a.m69049h(), null);
    }

    /* renamed from: l */
    public static final Field m69048l() throws NoSuchFieldException, SecurityException {
        Field declaredField = f63774a.m69049h().getDeclaredField("mInstrumentation");
        declaredField.setAccessible(true);
        return declaredField;
    }

    /* renamed from: h */
    public final Class m69049h() {
        return (Class) f63775b.getValue();
    }

    /* renamed from: i */
    public final InterfaceC1615j m69050i() {
        return (InterfaceC1615j) f63776c.getValue();
    }

    /* renamed from: j */
    public final Instrumentation m69051j() throws IllegalAccessException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT >= 30) {
            return null;
        }
        Object obj = m69052k().get(m69050i().get());
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.app.Instrumentation");
        return (Instrumentation) obj;
    }

    /* renamed from: k */
    public final Field m69052k() {
        return (Field) f63777d.getValue();
    }

    /* renamed from: m */
    public final void m69053m(Instrumentation instrumentation) throws IllegalAccessException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(instrumentation, "instrumentation");
        if (Build.VERSION.SDK_INT >= 30) {
            return;
        }
        m69052k().set(m69050i().get(), instrumentation);
    }
}
