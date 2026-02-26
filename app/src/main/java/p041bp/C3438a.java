package p041bp;

import android.content.Context;
import android.os.Build;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import p546r7.AbstractC20679a;
import p745xh.C22991a;
import q40.C20364a;
import r30.AbstractC20650a;

/* renamed from: bp.a */
/* loaded from: classes.dex */
public final class C3438a implements InterfaceC8163a {

    /* renamed from: a */
    public static final C3438a f12033a = new C3438a();

    /* renamed from: a */
    public final void m15313a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EventCenter.m30729a().m30735g(this, EventType.build("SettingsEvent", 1000), EventType.build("SettingsEvent", 1002));
        m15314b(context);
    }

    /* renamed from: b */
    public final void m15314b(Context context) {
        Pair pairM57998to = TuplesKt.m57998to("device_id", AbstractC20679a.m66169c(context));
        Pair pairM57998to2 = TuplesKt.m57998to("login_id", AbstractC8160a.m30716a());
        Pair pairM57998to3 = TuplesKt.m57998to("platform", "Android");
        Pair pairM57998to4 = TuplesKt.m57998to("versionCode", "782");
        Pair pairM57998to5 = TuplesKt.m57998to("android_sdk_version", String.valueOf(Build.VERSION.SDK_INT));
        Pair pairM57998to6 = TuplesKt.m57998to("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
        String strFindLocaleWrapped = Env.findLocaleWrapped();
        Intrinsics.checkNotNullExpressionValue(strFindLocaleWrapped, "findLocaleWrapped(...)");
        String upperCase = strFindLocaleWrapped.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        for (Map.Entry entry : MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, pairM57998to6, TuplesKt.m57998to(CommonUrlParts.LOCALE, upperCase)).entrySet()) {
            AbstractC20650a.m66089a(C20364a.f59966a).m42950b((String) entry.getKey(), (String) entry.getValue());
        }
    }

    @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
    public void onEventHandler(@Nullable EventBean eventBean) {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        m15314b(contextM30717b);
        C22991a.f68269m.m72875J();
    }
}
