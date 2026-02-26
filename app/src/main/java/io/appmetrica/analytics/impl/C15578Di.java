package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import io.appmetrica.analytics.coreapi.internal.model.AppVersionInfo;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreapi.internal.model.SdkEnvironment;
import io.appmetrica.analytics.coreapi.internal.model.SdkInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.Di */
/* loaded from: classes6.dex */
public final class C15578Di implements SdkEnvironmentProvider {

    /* renamed from: a */
    public final Context f46019a;

    /* renamed from: b */
    public final C16604tb f46020b = new C16604tb();

    /* renamed from: c */
    public final CopyOnWriteArrayList f46021c = new CopyOnWriteArrayList();

    /* renamed from: d */
    public SdkEnvironment f46022d;

    /* renamed from: e */
    public String f46023e;

    public C15578Di(@NotNull Context context) {
        this.f46019a = context;
        this.f46022d = new SdkEnvironment(new AppVersionInfo(PackageManagerUtils.getAppVersionName(context), PackageManagerUtils.getAppVersionCodeString(context)), FrameworkDetector.framework(), new ScreenInfo(0, 0, 0, 0.0f), new SdkInfo("6.3.0", "50067115", AbstractC15603Ei.m53782a()), "phone", C16604tb.m55427a(context.getResources().getConfiguration()));
    }

    /* renamed from: a */
    public final synchronized void m53741a(@Nullable ScreenInfo screenInfo) {
        float f11;
        if (screenInfo != null) {
            try {
                if (!Intrinsics.areEqual(screenInfo, getSdkEnvironment().getScreenInfo())) {
                    String str = this.f46023e;
                    if (str == null) {
                        Context context = this.f46019a;
                        Point point = new Point(screenInfo.getWidth(), screenInfo.getHeight());
                        SafePackageManager safePackageManager = AbstractC16157be.f47389a;
                        try {
                            f11 = context.getResources().getDisplayMetrics().density;
                        } catch (Throwable unused) {
                            f11 = 0.0f;
                        }
                        if (f11 == 0.0f) {
                            str = "phone";
                        } else {
                            float f12 = point.x;
                            float f13 = point.y;
                            float fMin = Math.min(f12 / f11, f13 / f11);
                            float f14 = f11 * 160.0f;
                            float f15 = f12 / f14;
                            float f16 = f13 / f14;
                            double dSqrt = Math.sqrt((f16 * f16) + (f15 * f15));
                            str = (dSqrt < 15.0d || AbstractC16157be.f47389a.hasSystemFeature(context, "android.hardware.touchscreen")) ? (dSqrt >= 7.0d || fMin >= 600.0f) ? "tablet" : "phone" : "tv";
                        }
                    }
                    this.f46022d = SdkEnvironment.copy$default(getSdkEnvironment(), null, null, screenInfo, null, str, null, 43, null);
                    Iterator it = this.f46021c.iterator();
                    while (it.hasNext()) {
                        ((AbstractC16623u5) ((InterfaceC15553Ci) it.next())).m55473d();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public final void m53745b(@NotNull InterfaceC15553Ci interfaceC15553Ci) {
        this.f46021c.remove(interfaceC15553Ci);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider
    @NotNull
    public final SdkEnvironment getSdkEnvironment() {
        SdkEnvironment sdkEnvironment = this.f46022d;
        if (sdkEnvironment != null) {
            return sdkEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sdkEnvironment");
        return null;
    }

    /* renamed from: a */
    public final synchronized void m53743a(@Nullable String str) {
        if (str != null) {
            if (!Intrinsics.areEqual(str, this.f46023e)) {
                this.f46023e = str;
                if (!Intrinsics.areEqual(str, getSdkEnvironment().getDeviceType())) {
                    this.f46022d = SdkEnvironment.copy$default(getSdkEnvironment(), null, null, null, null, str, null, 47, null);
                    Iterator it = this.f46021c.iterator();
                    while (it.hasNext()) {
                        ((AbstractC16623u5) ((InterfaceC15553Ci) it.next())).m55473d();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final synchronized void m53744a(@Nullable String str, @Nullable String str2) {
        if (str == null) {
            try {
                str = getSdkEnvironment().getAppVersionInfo().getAppVersionName();
            } finally {
            }
        }
        if (str2 == null) {
            str2 = getSdkEnvironment().getAppVersionInfo().getAppBuildNumber();
        }
        AppVersionInfo appVersionInfo = getSdkEnvironment().getAppVersionInfo();
        if (!Intrinsics.areEqual(appVersionInfo.getAppVersionName(), str) || !Intrinsics.areEqual(appVersionInfo.getAppBuildNumber(), str2)) {
            this.f46022d = SdkEnvironment.copy$default(getSdkEnvironment(), new AppVersionInfo(str, str2), null, null, null, null, null, 62, null);
            Iterator it = this.f46021c.iterator();
            while (it.hasNext()) {
                ((AbstractC16623u5) ((InterfaceC15553Ci) it.next())).m55473d();
            }
        }
    }

    /* renamed from: a */
    public final synchronized void m53740a(@NotNull Configuration configuration) {
        this.f46020b.getClass();
        List listM55427a = C16604tb.m55427a(configuration);
        if (!Intrinsics.areEqual(getSdkEnvironment().getLocales(), listM55427a)) {
            this.f46022d = SdkEnvironment.copy$default(getSdkEnvironment(), null, null, null, null, null, listM55427a, 31, null);
            Iterator it = this.f46021c.iterator();
            while (it.hasNext()) {
                ((AbstractC16623u5) ((InterfaceC15553Ci) it.next())).m55473d();
            }
        }
    }

    /* renamed from: a */
    public final void m53742a(@NotNull InterfaceC15553Ci interfaceC15553Ci) {
        this.f46021c.add(interfaceC15553Ci);
    }
}
