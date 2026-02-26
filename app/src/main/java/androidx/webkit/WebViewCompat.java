package androidx.webkit;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebSettings;
import androidx.annotation.RequiresOptIn;
import androidx.webkit.InterfaceC2876b;
import androidx.webkit.WebViewCompat;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationTargetException;
import java.util.WeakHashMap;
import p423n4.AbstractC19376b;
import p423n4.AbstractC19381g;
import p423n4.AbstractC19382h;
import p423n4.InterfaceC19383i;

/* loaded from: classes.dex */
public abstract class WebViewCompat {

    /* renamed from: a */
    public static final Uri f10425a = Uri.parse("*");

    /* renamed from: b */
    public static final Uri f10426b = Uri.parse("");

    /* renamed from: c */
    public static boolean f10427c = true;

    /* renamed from: d */
    public static final WeakHashMap f10428d = new WeakHashMap();

    @Target({ElementType.METHOD, ElementType.TYPE, ElementType.FIELD})
    @RequiresOptIn
    @Retention(RetentionPolicy.CLASS)
    /* loaded from: classes3.dex */
    public @interface ExperimentalAsyncStartUp {
    }

    @Target({ElementType.METHOD, ElementType.TYPE, ElementType.FIELD})
    @RequiresOptIn
    @Retention(RetentionPolicy.CLASS)
    /* loaded from: classes3.dex */
    public @interface ExperimentalCacheProvider {
    }

    @Target({ElementType.METHOD, ElementType.TYPE, ElementType.FIELD})
    @RequiresOptIn
    @Retention(RetentionPolicy.CLASS)
    /* loaded from: classes3.dex */
    public @interface ExperimentalSaveState {
    }

    @Target({ElementType.METHOD, ElementType.TYPE, ElementType.FIELD})
    @RequiresOptIn
    @Retention(RetentionPolicy.CLASS)
    /* loaded from: classes3.dex */
    public @interface ExperimentalUrlPrerender {
    }

    /* renamed from: androidx.webkit.WebViewCompat$b */
    /* loaded from: classes3.dex */
    public static class C2873b implements InterfaceC2876b {
        public C2873b() {
        }
    }

    /* renamed from: androidx.webkit.WebViewCompat$c */
    /* loaded from: classes3.dex */
    public interface InterfaceC2874c {
        /* renamed from: a */
        void mo13566a(InterfaceC2876b interfaceC2876b);
    }

    /* renamed from: b */
    public static /* synthetic */ void m13556b(C2875a c2875a, final InterfaceC2874c interfaceC2874c, Context context) {
        AbstractC19382h.m62119d();
        if (AbstractC19381g.f56840m0.mo62108d()) {
            m13561g().mo62111a(c2875a, new InterfaceC2874c() { // from class: m4.b
                @Override // androidx.webkit.WebViewCompat.InterfaceC2874c
                /* renamed from: a */
                public final void mo13566a(InterfaceC2876b interfaceC2876b) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: m4.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC2874c.mo13566a(interfaceC2876b);
                        }
                    });
                }
            });
            return;
        }
        if (c2875a.m13569b()) {
            WebSettings.getDefaultUserAgent(context.getApplicationContext());
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: m4.c
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC2874c.mo13566a(new WebViewCompat.C2873b());
            }
        });
    }

    /* renamed from: e */
    public static PackageInfo m13559e() {
        if (Build.VERSION.SDK_INT >= 26) {
            return AbstractC19376b.m62109a();
        }
        try {
            return m13562h();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static PackageInfo m13560f(Context context) {
        PackageInfo packageInfoM13559e = m13559e();
        return packageInfoM13559e != null ? packageInfoM13559e : m13563i(context);
    }

    /* renamed from: g */
    public static InterfaceC19383i m13561g() {
        return AbstractC19382h.m62118c();
    }

    /* renamed from: h */
    public static PackageInfo m13562h() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    /* renamed from: i */
    public static PackageInfo m13563i(Context context) {
        try {
            String str = Build.VERSION.SDK_INT <= 23 ? (String) Class.forName("android.webkit.WebViewFactory").getMethod("getWebViewPackageName", null).invoke(null, null) : (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
            if (str == null) {
                return null;
            }
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public static boolean m13564j() {
        if (AbstractC19381g.f56807S.mo62108d()) {
            return m13561g().getStatics().isMultiProcessEnabled();
        }
        throw AbstractC19381g.m62113a();
    }

    /* renamed from: k */
    public static void m13565k(final Context context, final C2875a c2875a, final InterfaceC2874c interfaceC2874c) {
        c2875a.m13568a().execute(new Runnable() { // from class: m4.a
            @Override // java.lang.Runnable
            public final void run() {
                WebViewCompat.m13556b(c2875a, interfaceC2874c, context);
            }
        });
    }
}
