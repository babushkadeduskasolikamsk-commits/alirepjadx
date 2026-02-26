package com.p130vk.api.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import com.p130vk.api.sdk.exceptions.VKApiExecutionException;
import com.p130vk.api.sdk.internal.AbstractC13325a;
import com.p130vk.api.sdk.requests.C13353a;
import com.p130vk.api.sdk.utils.C13372i;
import com.p130vk.api.sdk.utils.DefaultUserAgent;
import com.p130vk.api.sdk.utils.VKUtils;
import d60.C13971a;
import d60.C13974d;
import d60.InterfaceC13973c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.vk.api.sdk.VK */
/* loaded from: classes.dex */
public final class C13292VK {

    /* renamed from: b */
    public static VKApiConfig f39591b;

    /* renamed from: c */
    public static VKApiManager f39592c;

    /* renamed from: d */
    public static C13974d f39593d;

    /* renamed from: f */
    public static int f39595f;

    /* renamed from: a */
    public static final C13292VK f39590a = new C13292VK();

    /* renamed from: e */
    public static final ArrayList f39594e = new ArrayList();

    /* renamed from: g */
    public static final Lazy f39596g = LazyKt.lazy(new Function0<C13372i>() { // from class: com.vk.api.sdk.VK$urlResolver$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C13372i invoke() {
            return new C13372i();
        }
    });

    /* renamed from: e */
    public static final void m47445e(InterfaceC13355s handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        f39594e.add(handler);
    }

    /* renamed from: f */
    public static final void m47446f(final AbstractC13325a request, final InterfaceC13323h interfaceC13323h) {
        Intrinsics.checkNotNullParameter(request, "request");
        VKScheduler.f39631a.m47512c().submit(new Runnable() { // from class: com.vk.api.sdk.d
            @Override // java.lang.Runnable
            public final void run() {
                C13292VK.m47448h(request, interfaceC13323h);
            }
        });
    }

    /* renamed from: g */
    public static /* synthetic */ void m47447g(AbstractC13325a abstractC13325a, InterfaceC13323h interfaceC13323h, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC13323h = null;
        }
        m47446f(abstractC13325a, interfaceC13323h);
    }

    /* renamed from: h */
    public static final void m47448h(AbstractC13325a request, final InterfaceC13323h interfaceC13323h) {
        Intrinsics.checkNotNullParameter(request, "$request");
        try {
            final Object objM47451k = m47451k(request);
            VKScheduler.m47510e(new Runnable() { // from class: com.vk.api.sdk.e
                @Override // java.lang.Runnable
                public final void run() {
                    C13292VK.m47449i(interfaceC13323h, objM47451k);
                }
            }, 0L, 2, null);
        } catch (Exception e11) {
            VKScheduler.m47510e(new Runnable() { // from class: com.vk.api.sdk.f
                @Override // java.lang.Runnable
                public final void run() {
                    C13292VK.m47450j(e11, interfaceC13323h);
                }
            }, 0L, 2, null);
        }
    }

    /* renamed from: i */
    public static final void m47449i(InterfaceC13323h interfaceC13323h, Object obj) {
        if (interfaceC13323h == null) {
            return;
        }
        interfaceC13323h.mo18915a(obj);
    }

    /* renamed from: j */
    public static final void m47450j(Exception e11, InterfaceC13323h interfaceC13323h) {
        Intrinsics.checkNotNullParameter(e11, "$e");
        if ((e11 instanceof VKApiExecutionException) && ((VKApiExecutionException) e11).isInvalidCredentialsError()) {
            f39590a.m47466q();
        }
        if (interfaceC13323h == null) {
            return;
        }
        interfaceC13323h.mo18916b(e11);
    }

    /* renamed from: k */
    public static final Object m47451k(AbstractC13325a cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        return cmd.m47544b(f39590a.m47463l());
    }

    /* renamed from: m */
    public static final String m47452m() {
        VKApiConfig vKApiConfig = f39591b;
        if (vKApiConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            vKApiConfig = null;
        }
        return vKApiConfig.m47488u();
    }

    /* renamed from: n */
    public static final int m47453n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return f39590a.m47463l().m47500f().m47471d();
        } catch (Exception unused) {
            return f39590a.m47464o(context);
        }
    }

    /* renamed from: r */
    public static final void m47454r(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C13292VK c13292vk = f39590a;
        m47461z(new VKApiConfig(context, c13292vk.m47464o(context), new C13330l(context), null, null, null, null, null, null, null, null, null, false, null, 0, null, null, null, null, 0L, null, null, null, null, null, 33554424, null));
        if (m47455s()) {
            c13292vk.m47462A();
        }
    }

    /* renamed from: s */
    public static final boolean m47455s() {
        C13974d c13974d = f39593d;
        if (c13974d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authManager");
            c13974d = null;
        }
        return c13974d.m49488d();
    }

    /* renamed from: t */
    public static final void m47456t(Activity activity, Collection scopes) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        C13974d c13974d = f39593d;
        if (c13974d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authManager");
            c13974d = null;
        }
        c13974d.m49489e(activity, scopes);
    }

    /* renamed from: u */
    public static final void m47457u() {
        C13974d c13974d = f39593d;
        if (c13974d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authManager");
            c13974d = null;
        }
        c13974d.m49485a();
        VKUtils.f39800a.m47763a();
    }

    /* renamed from: v */
    public static final boolean m47458v(int i11, int i12, Intent intent, InterfaceC13973c callback, boolean z11) {
        C13974d c13974d;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C13974d c13974d2 = f39593d;
        VKApiConfig vKApiConfig = null;
        if (c13974d2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authManager");
            c13974d = null;
        } else {
            c13974d = c13974d2;
        }
        VKApiConfig vKApiConfig2 = f39591b;
        if (vKApiConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            vKApiConfig = vKApiConfig2;
        }
        boolean zM49491g = c13974d.m49491g(vKApiConfig.m47472e(), i11, i12, intent, callback, z11);
        if (zM49491g && m47455s()) {
            f39590a.m47462A();
        }
        return zM49491g;
    }

    /* renamed from: w */
    public static /* synthetic */ boolean m47459w(int i11, int i12, Intent intent, InterfaceC13973c interfaceC13973c, boolean z11, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            z11 = true;
        }
        return m47458v(i11, i12, intent, interfaceC13973c, z11);
    }

    /* renamed from: x */
    public static final void m47460x(InterfaceC13355s handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        f39594e.remove(handler);
    }

    /* renamed from: z */
    public static final void m47461z(VKApiConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        f39591b = config;
        C13292VK c13292vk = f39590a;
        c13292vk.m47467y(new VKApiManager(config));
        f39593d = new C13974d(config.m47477j());
        c13292vk.m47463l().m47506l(VKApiCredentials.f39623c.m47494b(new Function0<C13971a>() { // from class: com.vk.api.sdk.VK$setConfig$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final C13971a invoke() {
                C13974d c13974d = C13292VK.f39593d;
                if (c13974d == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("authManager");
                    c13974d = null;
                }
                return c13974d.m49487c();
            }
        }));
    }

    /* renamed from: A */
    public final void m47462A() {
        m47447g(new C13353a("stats.trackVisitor"), null, 2, null);
    }

    /* renamed from: l */
    public final VKApiManager m47463l() {
        VKApiManager vKApiManager = f39592c;
        if (vKApiManager != null) {
            return vKApiManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("apiManager");
        return null;
    }

    /* renamed from: o */
    public final int m47464o(Context context) throws Resources.NotFoundException {
        int integer;
        int i11 = f39595f;
        if (i11 != 0) {
            return i11;
        }
        try {
            integer = context.getResources().getInteger(context.getResources().getIdentifier("com_vk_sdk_AppId", "integer", context.getPackageName()));
        } catch (Exception unused) {
            integer = 0;
        }
        if (integer == 0) {
            throw new RuntimeException("<integer name=\"com_vk_sdk_AppId\">your_app_id</integer> is not found in your resources.xml");
        }
        f39595f = integer;
        return integer;
    }

    /* renamed from: p */
    public final DefaultUserAgent m47465p() throws PackageManager.NameNotFoundException {
        VKApiConfig vKApiConfig = f39591b;
        if (vKApiConfig == null) {
            throw new RuntimeException("please call VK.initialize first!");
        }
        VKApiConfig vKApiConfig2 = null;
        if (vKApiConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            vKApiConfig = null;
        }
        PackageManager packageManager = vKApiConfig.m47472e().getPackageManager();
        VKApiConfig vKApiConfig3 = f39591b;
        if (vKApiConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            vKApiConfig3 = null;
        }
        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(vKApiConfig3.m47472e().getPackageName(), 128);
        Intrinsics.checkNotNullExpressionValue(applicationInfo, "config.context.packageMa…ageManager.GET_META_DATA)");
        String strValueOf = String.valueOf(applicationInfo.metaData.get("VKSdkVersion"));
        String strValueOf2 = String.valueOf(applicationInfo.metaData.get("VKSdkVersionCode"));
        VKUtils vKUtils = VKUtils.f39800a;
        VKApiConfig vKApiConfig4 = f39591b;
        if (vKApiConfig4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            vKApiConfig2 = vKApiConfig4;
        }
        return new DefaultUserAgent("VKAndroidSDK", strValueOf, strValueOf2, vKUtils.m47769h(vKApiConfig2.m47472e()));
    }

    /* renamed from: q */
    public final void m47466q() {
        C13974d c13974d = f39593d;
        if (c13974d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authManager");
            c13974d = null;
        }
        c13974d.m49485a();
        Iterator it = f39594e.iterator();
        while (it.hasNext()) {
            ((InterfaceC13355s) it.next()).mo18920a();
        }
    }

    /* renamed from: y */
    public final void m47467y(VKApiManager vKApiManager) {
        Intrinsics.checkNotNullParameter(vKApiManager, "<set-?>");
        f39592c = vKApiManager;
    }
}
