package pd0;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pd0.b */
/* loaded from: classes6.dex */
public abstract class AbstractC20153b {

    /* renamed from: a */
    public static final Lazy f59109a = LazyKt.lazy(new Function0() { // from class: pd0.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractC20153b.m64595c();
        }
    });

    /* renamed from: b */
    public static final Object[] m64594b(Application application) {
        return (Object[]) m64598f().invoke(application, null);
    }

    /* renamed from: c */
    public static final Method m64595c() throws NoSuchMethodException, SecurityException {
        Method declaredMethod = Application.class.getDeclaredMethod("collectActivityLifecycleCallbacks", null);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* renamed from: d */
    public static final void m64596d(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (Build.VERSION.SDK_INT >= 29) {
            throw new IllegalArgumentException("Do not call this method on API29+ - system will do it for you");
        }
        Application application = activity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        Object[] objArrM64594b = m64594b(application);
        if (objArrM64594b != null) {
            for (Object obj : objArrM64594b) {
                AbstractC20154c abstractC20154c = obj instanceof AbstractC20154c ? (AbstractC20154c) obj : null;
                if (abstractC20154c != null) {
                    abstractC20154c.onActivityPostCreated(activity, bundle);
                }
            }
        }
    }

    /* renamed from: e */
    public static final void m64597e(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (Build.VERSION.SDK_INT >= 29) {
            throw new IllegalArgumentException("Do not call this method on API29+ - system will do it for you");
        }
        Application application = activity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        Object[] objArrM64594b = m64594b(application);
        if (objArrM64594b != null) {
            for (Object obj : objArrM64594b) {
                AbstractC20154c abstractC20154c = obj instanceof AbstractC20154c ? (AbstractC20154c) obj : null;
                if (abstractC20154c != null) {
                    abstractC20154c.onActivityPreCreated(activity, bundle);
                }
            }
        }
    }

    /* renamed from: f */
    public static final Method m64598f() {
        return (Method) f59109a.getValue();
    }
}
