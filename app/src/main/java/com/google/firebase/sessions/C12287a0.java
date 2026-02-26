package com.google.firebase.sessions;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.firebase.C12096f;
import com.google.firebase.sessions.api.SessionSubscriber;
import com.google.firebase.sessions.settings.SessionsSettings;
import e40.InterfaceC14144a;
import g40.C14746d;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.firebase.sessions.a0 */
/* loaded from: classes5.dex */
public final class C12287a0 {

    /* renamed from: a */
    public static final C12287a0 f36926a = new C12287a0();

    /* renamed from: b */
    public static final InterfaceC14144a f36927b;

    static {
        InterfaceC14144a interfaceC14144aM51880i = new C14746d().m51881j(C12292c.f36941a).m51882k(true).m51880i();
        Intrinsics.checkNotNullExpressionValue(interfaceC14144aM51880i, "JsonDataEncoderBuilder()…lues(true)\n      .build()");
        f36927b = interfaceC14144aM51880i;
    }

    /* renamed from: a */
    public final C12341z m44404a(C12096f firebaseApp, C12340y sessionDetails, SessionsSettings sessionsSettings, Map subscribers, String firebaseInstallationId, String firebaseAuthenticationToken) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        Intrinsics.checkNotNullParameter(sessionsSettings, "sessionsSettings");
        Intrinsics.checkNotNullParameter(subscribers, "subscribers");
        Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        return new C12341z(EventType.SESSION_START, new C12299f0(sessionDetails.m44561b(), sessionDetails.m44560a(), sessionDetails.m44562c(), sessionDetails.m44563d(), new C12296e(m44407d((SessionSubscriber) subscribers.get(SessionSubscriber.Name.PERFORMANCE)), m44407d((SessionSubscriber) subscribers.get(SessionSubscriber.Name.CRASHLYTICS)), sessionsSettings.m44502a()), firebaseInstallationId, firebaseAuthenticationToken), m44405b(firebaseApp));
    }

    /* renamed from: b */
    public final C12290b m44405b(C12096f firebaseApp) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Context contextM43498l = firebaseApp.m43498l();
        Intrinsics.checkNotNullExpressionValue(contextM43498l, "firebaseApp.applicationContext");
        String packageName = contextM43498l.getPackageName();
        PackageInfo packageInfo = contextM43498l.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        String strM43628c = firebaseApp.m43500p().m43628c();
        Intrinsics.checkNotNullExpressionValue(strM43628c, "firebaseApp.options.applicationId");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        LogEnvironment logEnvironment = LogEnvironment.LOG_ENVIRONMENT_PROD;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        String str = packageInfo.versionName;
        String str2 = str == null ? strValueOf : str;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        C12336u c12336u = C12336u.f37093a;
        Context contextM43498l2 = firebaseApp.m43498l();
        Intrinsics.checkNotNullExpressionValue(contextM43498l2, "firebaseApp.applicationContext");
        C12335t c12335tM44552d = c12336u.m44552d(contextM43498l2);
        Context contextM43498l3 = firebaseApp.m43498l();
        Intrinsics.checkNotNullExpressionValue(contextM43498l3, "firebaseApp.applicationContext");
        return new C12290b(strM43628c, MODEL, "2.1.2", RELEASE, logEnvironment, new C12286a(packageName, str2, strValueOf, MANUFACTURER, c12335tM44552d, c12336u.m44551c(contextM43498l3)));
    }

    /* renamed from: c */
    public final InterfaceC14144a m44406c() {
        return f36927b;
    }

    /* renamed from: d */
    public final DataCollectionState m44407d(SessionSubscriber sessionSubscriber) {
        return sessionSubscriber == null ? DataCollectionState.COLLECTION_SDK_NOT_INSTALLED : sessionSubscriber.mo43246a() ? DataCollectionState.COLLECTION_ENABLED : DataCollectionState.COLLECTION_DISABLED;
    }
}
