package p423n4;

import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* renamed from: n4.h */
/* loaded from: classes3.dex */
public abstract class AbstractC19382h {

    /* renamed from: n4.h$a */
    public static class a {

        /* renamed from: a */
        public static final InterfaceC19383i f56863a = AbstractC19382h.m62116a();
    }

    /* renamed from: a */
    public static InterfaceC19383i m62116a() {
        try {
            return new C19384j((WebViewProviderFactoryBoundaryInterface) BoundaryInterfaceReflectionUtil.castToSuppLibClass(WebViewProviderFactoryBoundaryInterface.class, m62117b()));
        } catch (ClassNotFoundException unused) {
            return new C19379e();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: b */
    public static InvocationHandler m62117b() {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, m62119d()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    /* renamed from: c */
    public static InterfaceC19383i m62118c() {
        return a.f56863a;
    }

    /* renamed from: d */
    public static ClassLoader m62119d() {
        return Build.VERSION.SDK_INT >= 28 ? AbstractC19377c.m62110a() : m62120e().getClass().getClassLoader();
    }

    /* renamed from: e */
    public static Object m62120e() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
