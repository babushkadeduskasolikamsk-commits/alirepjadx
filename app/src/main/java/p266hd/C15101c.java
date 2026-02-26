package p266hd;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.AbstractC1528b;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor;
import com.aliexpress.aer.core.analytics.aer.OpenAppReason;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.module.navigation.service.UrlPreProcessUtil;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.orange.OConstant;
import dk.C14059a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p790yq.AbstractC23254a;

/* renamed from: hd.c */
/* loaded from: classes.dex */
public final class C15101c {

    /* renamed from: c */
    public static final a f44690c = new a(null);

    /* renamed from: a */
    public final TrafficService f44691a;

    /* renamed from: b */
    public final TrafficRedirectProcessor f44692b;

    /* renamed from: hd.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C15101c(TrafficService service, TrafficRedirectProcessor trafficRedirectProcessor) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(trafficRedirectProcessor, "trafficRedirectProcessor");
        this.f44691a = service;
        this.f44692b = trafficRedirectProcessor;
    }

    /* renamed from: a */
    public final String m52783a(Activity activity) {
        Uri uriM6727v = AbstractC1528b.m6727v(activity);
        String string = uriM6727v != null ? uriM6727v.toString() : null;
        return string == null ? "" : string;
    }

    /* renamed from: b */
    public final void m52784b(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        m52788f(activity, intent);
    }

    /* renamed from: c */
    public final void m52785c(Activity activity, String str) {
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to(TrackUtil.TM_URL_AFF_KEY, str));
        String strM52783a = m52783a(activity);
        if (StringsKt.contains$default((CharSequence) strM52783a, (CharSequence) "com.alibaba.aliexpresshd", false, 2, (Object) null)) {
            Map<String, String> affMap = TrackUtil.getAffMap();
            if (affMap != null && affMap.get("SrcApp") != null) {
                mapMutableMapOf.put("SrcApp", affMap.get("SrcApp"));
            }
            mapMutableMapOf.remove(TrackUtil.TM_URL_AFF_KEY);
        } else {
            mapMutableMapOf.put("SrcApp", strM52783a);
            C14059a.m49704b().m49714k("outside_original_url", str);
            AbstractC23254a.m73618b(true);
        }
        Map affMap2 = TrackUtil.getAffMap();
        if (affMap2 == null) {
            affMap2 = new LinkedHashMap();
        }
        affMap2.putAll(mapMutableMapOf);
        TrackUtil.setAffMap(affMap2);
    }

    /* renamed from: d */
    public final void m52786d(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        AbstractC8190i.m30867e("Traffic.BaseTrafficActivity", "parseTrafficIntent, action: " + action + " uri: " + data + " className: " + activity.getClass().getName(), new Object[0]);
        if (!Intrinsics.areEqual("android.intent.action.VIEW", action) || data == null) {
            return;
        }
        String string = data.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String activityReferrer = this.f44691a.getActivityReferrer(activity);
        m52790h(string, activityReferrer);
        m52785c(activity, string);
        if (!this.f44692b.m19327j(string) || m52787e(string)) {
            return;
        }
        TrafficRedirectProcessor.m19320o(this.f44692b, string, this.f44691a.getInstallReferrer(), activityReferrer, null, 8, null);
    }

    /* renamed from: e */
    public final boolean m52787e(String str) {
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{OConstant.HTTP, "https"});
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"s.click.aliexpress.com", UrlPreProcessUtil.S_CLICK_ALIEXPRESS_HOST, UrlPreProcessUtil.S_ALIEXPRESS_HOST});
        for (String str2 : listListOf) {
            Iterator it = listListOf2.iterator();
            while (it.hasNext()) {
                if (StringsKt.startsWith$default(str, str2 + "://" + ((String) it.next()), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m52788f(Activity activity, Intent intent) {
        String dataString;
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.VIEW") && (dataString = intent.getDataString()) != null) {
            Uri uriM6727v = AbstractC1528b.m6727v(activity);
            if (Intrinsics.areEqual(uriM6727v != null ? uriM6727v.getAuthority() : null, activity.getPackageName())) {
                return;
            }
            AbstractC4750c.m19865a().m19824n(StringsKt.startsWith$default(dataString, OConstant.HTTP, false, 2, (Object) null) ? OpenAppReason.FromUniversalLink : OpenAppReason.FromUrl, dataString);
            m52789g(dataString);
        }
    }

    /* renamed from: g */
    public final void m52789g(String str) {
        TrackUtil.shortExternalUrl = str;
        TrackUtil.externalUrl = str;
    }

    /* renamed from: h */
    public final void m52790h(String str, String str2) {
        TrackUtil.onCommitEvent("Traffic_Entrance_Outside", MapsKt.mapOf(TuplesKt.m57998to("url", str), TuplesKt.m57998to("srcApp", str2)));
    }
}
