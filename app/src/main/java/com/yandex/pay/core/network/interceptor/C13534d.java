package com.yandex.pay.core.network.interceptor;

import android.content.Context;
import com.yandex.pay.core.network.common.Header;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;

/* renamed from: com.yandex.pay.core.network.interceptor.d */
/* loaded from: classes4.dex */
public final class C13534d implements InterfaceC19766u {

    /* renamed from: a */
    public final Context f40189a;

    /* renamed from: b */
    public final String f40190b;

    public C13534d(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        this.f40189a = context;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            str = "";
        }
        this.f40190b = str;
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C19770y.a aVarM63667a = chain.mo57731b().m63663i().m63667a(Header.SdkVersion.getValue(), "2.11.0").m63667a(Header.LibVersion.getValue(), "2.11.0");
        String value = Header.AppVersion.getValue();
        String clientVersionName = this.f40190b;
        Intrinsics.checkNotNullExpressionValue(clientVersionName, "clientVersionName");
        return chain.mo57730a(aVarM63667a.m63667a(value, clientVersionName).m63667a(Header.Platform.getValue(), ConstantDeviceInfo.APP_PLATFORM).m63667a(Header.PlatformSdk.getValue(), ConstantDeviceInfo.APP_PLATFORM).m63668b());
    }
}
