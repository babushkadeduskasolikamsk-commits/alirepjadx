package com.p125uc.webview.export.internal.p127uc;

import android.content.Context;
import android.util.AttributeSet;
import com.p125uc.webview.export.WebResourceResponse;
import com.p125uc.webview.export.annotations.Reflection;
import com.p125uc.webview.export.extension.ARManager;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.ICookieManager;
import com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions;
import com.p125uc.webview.export.internal.interfaces.IGlobalSettings;
import com.p125uc.webview.export.internal.interfaces.IMimeTypeMap;
import com.p125uc.webview.export.internal.interfaces.IServiceWorkerController;
import com.p125uc.webview.export.internal.interfaces.IWebStorage;
import com.p125uc.webview.export.internal.interfaces.IWebView;
import com.p125uc.webview.export.internal.interfaces.UCMobileWebKit;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import com.p125uc.webview.export.internal.utility.ReflectionUtil;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class CoreFactory {

    /* renamed from: a */
    protected static C13228a f39368a;

    /* renamed from: b */
    protected static Runnable f39369b;

    /* renamed from: com.uc.webview.export.internal.uc.CoreFactory$a */
    public static class C13228a {

        /* renamed from: a */
        public final Class<?> f39370a;

        /* renamed from: b */
        final ReflectionUtil.BindingMethod<IGlobalSettings> f39371b;

        /* renamed from: c */
        final ReflectionUtil.BindingMethod<ICookieManager> f39372c;

        /* renamed from: d */
        final ReflectionUtil.BindingMethod<IServiceWorkerController> f39373d;

        /* renamed from: e */
        final ReflectionUtil.BindingMethod<UCMobileWebKit> f39374e;

        /* renamed from: f */
        final ReflectionUtil.BindingMethod<IGeolocationPermissions> f39375f;

        /* renamed from: g */
        final ReflectionUtil.BindingMethod<IWebStorage> f39376g;

        /* renamed from: h */
        final ReflectionUtil.BindingMethod<IMimeTypeMap> f39377h;

        /* renamed from: i */
        final ReflectionUtil.BindingMethod<IWebView> f39378i;

        /* renamed from: j */
        final ReflectionUtil.BindingMethod<IWebView> f39379j;

        /* renamed from: k */
        final ReflectionUtil.BindingMethod<UCMobileWebKit> f39380k;

        /* renamed from: l */
        final ReflectionUtil.BindingMethod<Boolean> f39381l;

        /* renamed from: m */
        final ReflectionUtil.BindingMethod<Integer> f39382m;

        /* renamed from: n */
        final ReflectionUtil.BindingMethod<Object> f39383n;

        /* renamed from: o */
        final ReflectionUtil.BindingMethod<Object> f39384o;

        /* renamed from: p */
        final ReflectionUtil.BindingMethod<WebResourceResponse> f39385p;

        /* renamed from: q */
        final ReflectionUtil.BindingMethod<ARManager> f39386q;

        public C13228a() {
            ReflectionUtil.BindingMethod<IWebView> bindingMethod;
            Class<?> clsM47155a = m47155a();
            this.f39370a = clsM47155a;
            this.f39371b = new ReflectionUtil.BindingMethod<>(clsM47155a, "getGlobalSettings");
            this.f39372c = new ReflectionUtil.BindingMethod<>(clsM47155a, "getCookieManager");
            this.f39373d = new ReflectionUtil.BindingMethod<>(clsM47155a, "getServiceWorkerController");
            this.f39374e = new ReflectionUtil.BindingMethod<>(clsM47155a, "getUCMobileWebKit");
            this.f39375f = new ReflectionUtil.BindingMethod<>(clsM47155a, "getGeolocationPermissions");
            this.f39376g = new ReflectionUtil.BindingMethod<>(clsM47155a, "getWebStorage");
            this.f39377h = new ReflectionUtil.BindingMethod<>(clsM47155a, "getMimeTypeMap");
            this.f39378i = new ReflectionUtil.BindingMethod<>(clsM47155a, "createWebView", new Class[]{Context.class});
            ReflectionUtil.BindingMethod<ARManager> bindingMethod2 = null;
            try {
                bindingMethod = new ReflectionUtil.BindingMethod<>(clsM47155a, "createWebView", new Class[]{Context.class, AttributeSet.class});
            } catch (Throwable unused) {
                bindingMethod = null;
            }
            this.f39379j = bindingMethod;
            Class<?> cls = this.f39370a;
            Class cls2 = Boolean.TYPE;
            this.f39380k = new ReflectionUtil.BindingMethod<>(cls, "initUCMobileWebKit", new Class[]{Context.class, cls2, cls2});
            this.f39382m = new ReflectionUtil.BindingMethod<>(this.f39370a, "getCoreType");
            this.f39383n = new ReflectionUtil.BindingMethod<>(this.f39370a, "initSDK", new Class[]{Context.class});
            this.f39384o = new ReflectionUtil.BindingMethod<>(this.f39370a, "handlePerformanceTests", new Class[]{String.class});
            this.f39385p = new ReflectionUtil.BindingMethod<>(this.f39370a, "getResponseByUrl", new Class[]{String.class});
            try {
                bindingMethod2 = new ReflectionUtil.BindingMethod<>(this.f39370a, "getARManager");
            } catch (Throwable unused2) {
            }
            this.f39386q = bindingMethod2;
            this.f39381l = new ReflectionUtil.BindingMethod<>(this.f39370a, "initUCMobileWebkitCoreSoEnv", new Class[]{Context.class, HashMap.class});
        }

        /* renamed from: a */
        private static Class<?> m47155a() {
            try {
                return Class.forName("com.uc.webkit.sdk.CoreFactoryImpl", true, SDKFactory.f38979c);
            } catch (ClassNotFoundException e11) {
                throw new UCSetupException(4007, e11);
            }
        }
    }

    /* renamed from: a */
    public static void m47144a() {
        m47154h();
    }

    /* renamed from: b */
    public static IGlobalSettings m47148b() {
        return m47154h().f39371b.getInstance();
    }

    /* renamed from: c */
    public static IGeolocationPermissions m47149c() {
        return m47154h().f39375f.getInstance();
    }

    @Reflection
    public static IWebView createWebView(Context context, AttributeSet attributeSet) {
        return m47154h().f39379j == null ? m47154h().f39378i.invoke(new Object[]{context}) : m47154h().f39379j.invoke(new Object[]{context, attributeSet});
    }

    /* renamed from: d */
    public static IWebStorage m47150d() {
        return m47154h().f39376g.getInstance();
    }

    /* renamed from: e */
    public static IMimeTypeMap m47151e() {
        return m47154h().f39377h.getInstance();
    }

    /* renamed from: f */
    public static boolean m47152f() {
        return m47154h().f39379j != null;
    }

    /* renamed from: g */
    public static ARManager m47153g() {
        return m47154h().f39386q.invoke();
    }

    @Reflection
    public static ICookieManager getCookieManager() {
        return m47154h().f39372c.getInstance();
    }

    @Reflection
    public static Integer getCoreType() {
        return m47154h().f39382m.invoke();
    }

    @Reflection
    public static IServiceWorkerController getServiceWorkerController() {
        return m47154h().f39373d.getInstance();
    }

    @Reflection
    public static UCMobileWebKit getUCMobileWebKit() {
        return m47154h().f39374e.getInstance();
    }

    /* renamed from: h */
    private static synchronized C13228a m47154h() {
        try {
            if (f39368a == null) {
                C13233b.m47169a(145);
                f39368a = new C13228a();
                Runnable runnable = f39369b;
                if (runnable != null) {
                    runnable.run();
                }
                C13233b.m47169a(146);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f39368a;
    }

    @Reflection
    public static UCMobileWebKit initUCMobileWebKit(Context context, boolean z11, boolean z12) {
        return m47154h().f39380k.invoke(new Object[]{context, Boolean.valueOf(z11), Boolean.valueOf(z12)});
    }

    @Reflection
    public static boolean initUCMobileWebkitCoreSoEnv(Context context, HashMap<String, String> map) throws RuntimeException {
        return m47154h().f39381l.invoke(new Object[]{context, map}).booleanValue();
    }

    /* renamed from: a */
    public static void m47145a(Context context) {
        m47154h().f39383n.invoke(new Object[]{context});
    }

    /* renamed from: b */
    public static WebResourceResponse m47147b(String str) {
        return m47154h().f39385p.invoke(new Object[]{str});
    }

    /* renamed from: a */
    public static void m47146a(String str) {
        m47154h().f39384o.invoke(new Object[]{str});
    }
}
