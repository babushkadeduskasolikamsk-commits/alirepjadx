package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import io.appmetrica.analytics.networktasks.internal.IParamsAppender;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.gl */
/* loaded from: classes6.dex */
public final class C16289gl implements IParamsAppender {

    /* renamed from: a */
    public final C15573Dd f47781a;

    /* renamed from: b */
    public final InterfaceC15937Sc f47782b;

    public C16289gl(@NonNull C15573Dd c15573Dd, @NonNull InterfaceC15937Sc interfaceC15937Sc) {
        this.f47781a = c15573Dd;
        this.f47782b = interfaceC15937Sc;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.IParamsAppender
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void appendParams(@NonNull Uri.Builder builder, @NonNull C16389kl c16389kl) {
        C15797Mf c15797Mf;
        builder.path("analytics/startup");
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.DEVICE_ID), c16389kl.getDeviceId());
        m54895a(builder, C16278ga.f47728C.m54862f(), c16389kl);
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.APP_SET_ID), c16389kl.getAppSetId());
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.APP_SET_ID_SCOPE), c16389kl.getAppSetIdScope());
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.APP_PLATFORM), c16389kl.getAppPlatform());
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.PROTOCOL_VERSION), c16389kl.getProtocolVersion());
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.ANALYTICS_SDK_VERSION_NAME), c16389kl.getAnalyticsSdkVersionName());
        builder.appendQueryParameter(this.f47781a.m53736a("model"), c16389kl.getModel());
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.MANUFACTURER), c16389kl.getManufacturer());
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.OS_VERSION), c16389kl.getOsVersion());
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.SCREEN_WIDTH), String.valueOf(c16389kl.getScreenWidth()));
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.SCREEN_HEIGHT), String.valueOf(c16389kl.getScreenHeight()));
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.SCREEN_DPI), String.valueOf(c16389kl.getScreenDpi()));
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.SCALE_FACTOR), String.valueOf(c16389kl.getScaleFactor()));
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.LOCALE), c16389kl.getLocale());
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.DEVICE_TYPE), c16389kl.getDeviceType());
        builder.appendQueryParameter(this.f47781a.m53736a("queries"), String.valueOf(1));
        builder.appendQueryParameter(this.f47781a.m53736a("query_hosts"), String.valueOf(2));
        String strM53736a = this.f47781a.m53736a("features");
        List<String> listMo54100g = ((C15818Nc) this.f47782b).mo54100g();
        String[] strArr = {this.f47781a.m53736a("permissions_collecting"), this.f47781a.m53736a("features_collecting"), this.f47781a.m53736a("google_aid"), this.f47781a.m53736a("huawei_oaid"), this.f47781a.m53736a("sim_info"), this.f47781a.m53736a("ssl_pinning")};
        ArrayList arrayList = new ArrayList(listMo54100g);
        arrayList.addAll(Arrays.asList(strArr));
        builder.appendQueryParameter(strM53736a, StringUtils.wrapFeatures((String[]) arrayList.toArray(new String[0])));
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.APP_ID), c16389kl.getPackageName());
        builder.appendQueryParameter(this.f47781a.m53736a("app_debuggable"), ((C15883Q5) c16389kl).f46730a);
        if (c16389kl.f48070l) {
            String str = c16389kl.f48071m;
            if (!TextUtils.isEmpty(str)) {
                builder.appendQueryParameter(this.f47781a.m53736a("country_init"), str);
            }
        } else {
            builder.appendQueryParameter(this.f47781a.m53736a("detect_locale"), String.valueOf(1));
        }
        C15904R3 c15904r3 = c16389kl.f48067i;
        if (!AbstractC16391kn.m55075a(c15904r3.f46760a)) {
            builder.appendQueryParameter(this.f47781a.m53736a("distribution_customization"), String.valueOf(1));
            builder.appendQueryParameter(this.f47781a.m53736a("clids_set"), AbstractC15899Ql.m54160a(c15904r3.f46760a));
            int iOrdinal = c15904r3.f46761b.ordinal();
            builder.appendQueryParameter(this.f47781a.m53736a("clids_set_source"), iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? "" : "retail" : "satellite" : MtopJSBridge.MtopJSParam.API);
            String str2 = c16389kl.f48064f;
            String str3 = c16389kl.f48065g;
            if (TextUtils.isEmpty(str2) && (c15797Mf = c16389kl.f48073o.f46398b) != null) {
                str2 = c15797Mf.f46517a;
                str3 = c15797Mf.f46520d.f46459a;
            }
            if (!TextUtils.isEmpty(str2)) {
                builder.appendQueryParameter(this.f47781a.m53736a(Constants.INSTALL_REFERRER), str2);
                if (str3 == null) {
                    str3 = "null";
                }
                builder.appendQueryParameter(this.f47781a.m53736a("install_referrer_source"), str3);
            }
        }
        String uuid = c16389kl.getUuid();
        if (!TextUtils.isEmpty(uuid)) {
            builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.UUID), uuid);
        }
        builder.appendQueryParameter(this.f47781a.m53736a("time"), String.valueOf(1));
        builder.appendQueryParameter(this.f47781a.m53736a("stat_sending"), String.valueOf(1));
        builder.appendQueryParameter(this.f47781a.m53736a("retry_policy"), String.valueOf(1));
        builder.appendQueryParameter(this.f47781a.m53736a("cache_control"), String.valueOf(1));
        builder.appendQueryParameter(this.f47781a.m53736a("permissions_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.f47781a.m53736a("app_system_flag"), ((C15883Q5) c16389kl).f46731b);
        builder.appendQueryParameter(this.f47781a.m53736a("auto_inapp_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.f47781a.m53736a("attribution"), String.valueOf(1));
        builder.appendQueryParameter(this.f47781a.m53736a("startup_update"), String.valueOf(1));
        builder.appendQueryParameter(this.f47781a.m53736a("external_attribution"), String.valueOf(1));
        Map<String, Integer> mapMo54096c = ((C15818Nc) this.f47782b).mo54096c();
        for (String str4 : mapMo54096c.keySet()) {
            builder.appendQueryParameter(str4, String.valueOf(mapMo54096c.get(str4)));
        }
    }

    /* renamed from: a */
    public final void m54895a(@NonNull Uri.Builder builder, @NonNull DataSendingRestrictionController dataSendingRestrictionController, @NonNull C16389kl c16389kl) {
        AdvertisingIdsHolder advertisingIdsHolder = c16389kl.getAdvertisingIdsHolder();
        if (advertisingIdsHolder != null && !dataSendingRestrictionController.isRestrictedForReporter()) {
            AdTrackingInfoResult google = advertisingIdsHolder.getGoogle();
            if (!google.isValid()) {
                builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.ADV_ID), "");
            } else {
                builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.ADV_ID), google.mAdTrackingInfo.advId);
            }
            AdTrackingInfoResult huawei = advertisingIdsHolder.getHuawei();
            if (!huawei.isValid()) {
                builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.HUAWEI_OAID), "");
            } else {
                builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.HUAWEI_OAID), huawei.mAdTrackingInfo.advId);
            }
            AdTrackingInfoResult yandex = advertisingIdsHolder.getYandex();
            if (!yandex.isValid()) {
                builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.YANDEX_ADV_ID), "");
                return;
            } else {
                builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.YANDEX_ADV_ID), yandex.mAdTrackingInfo.advId);
                return;
            }
        }
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.ADV_ID), "");
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.HUAWEI_OAID), "");
        builder.appendQueryParameter(this.f47781a.m53736a(CommonUrlParts.YANDEX_ADV_ID), "");
    }
}
