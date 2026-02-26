package com.p125uc.webview.export.internal.p127uc;

import com.p125uc.webview.export.annotations.Reflection;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import com.p125uc.webview.export.internal.utility.Log;
import com.p125uc.webview.export.internal.utility.ReflectionUtil;

/* loaded from: classes5.dex */
public class CoreClassPreLoader {

    @Reflection
    protected static LazyClass Lazy;

    @Reflection
    protected static Runnable sLazyUpdateCallback;

    public static class LazyClass {

        /* renamed from: a */
        final ReflectionUtil.BindingMethod<Boolean> f39366a;

        /* renamed from: b */
        ReflectionUtil.BindingMethod<Boolean> f39367b;

        @Reflection
        public final Class<?> sCoreClassLoaderImpl;

        public LazyClass(ClassLoader classLoader) {
            this.f39367b = null;
            Class<?> clsM47143a = m47143a(classLoader);
            this.sCoreClassLoaderImpl = clsM47143a;
            this.f39366a = new ReflectionUtil.BindingMethod<>(clsM47143a, "loadCoreClass", new Class[]{ClassLoader.class});
            try {
                this.f39367b = new ReflectionUtil.BindingMethod<>(clsM47143a, "loadCoreClassLevel", new Class[]{ClassLoader.class, Integer.class});
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        private static Class<?> m47143a(ClassLoader classLoader) {
            try {
                return Class.forName("com.uc.webkit.sdk.CoreClassPreLoaderImpl", true, classLoader);
            } catch (ClassNotFoundException e11) {
                throw new UCSetupException(4028, e11);
            }
        }
    }

    /* renamed from: a */
    public static boolean m47142a(ClassLoader classLoader) throws ClassNotFoundException {
        boolean z11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Class.forName("com.uc.webkit.sdk.CoreFactoryImpl", true, classLoader);
            Class.forName("com.uc.webkit.sdk.CoreClassPreLoaderImpl", true, classLoader);
            z11 = true;
        } catch (Exception unused) {
            z11 = false;
        }
        Log.m47245i("CoreClassPreLoader", "loadCoreClassUrgent result:" + z11 + ", cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        updateLazy(classLoader);
        ReflectionUtil.BindingMethod<Boolean> bindingMethod = Lazy.f39367b;
        return bindingMethod != null ? z11 & bindingMethod.invoke(new Object[]{classLoader, 3}).booleanValue() : z11;
    }

    @Reflection
    public static boolean loadCoreClass(ClassLoader classLoader) {
        return Lazy.f39366a.invoke(new Object[]{classLoader}).booleanValue();
    }

    @Reflection
    public static synchronized void updateLazy(ClassLoader classLoader) {
        if (Lazy == null) {
            Lazy = new LazyClass(classLoader);
            Runnable runnable = sLazyUpdateCallback;
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
