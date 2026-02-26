package fd0;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.aliexpress.masonry.track.AbstractC4088g;
import com.alibaba.fastjson.JSON;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.webview.presentation.activity.AerInAppBrowserActivity;
import com.aliexpress.service.nav.Nav;
import fd0.AbstractC14470b;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fd0.a */
/* loaded from: classes6.dex */
public final class C14469a {

    /* renamed from: a */
    public static final C14469a f42815a = new C14469a();

    /* renamed from: a */
    public final boolean m50936a(Uri uri) {
        return Intrinsics.areEqual(AbstractC4088g.m17176b(uri, "fusion"), "n");
    }

    /* renamed from: b */
    public final boolean m50937b(Intent intent, Activity activity, Uri uri) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        boolean zM50940e = m50936a(uri) ? m50940e(uri, activity, intent) : m50939d(uri, activity, intent);
        if (zM50940e && intent != null) {
            intent.setData(null);
        }
        return zM50940e;
    }

    /* renamed from: c */
    public final void m50938c(Intent intent, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Nav navM30740h = Nav.m30740h(activity);
        Intrinsics.checkNotNullExpressionValue(navM30740h, "from(...)");
        AbstractC14471c.m50947a(navM30740h, new AbstractC14470b.b(String.valueOf(intent != null ? intent.getData() : null)));
    }

    /* renamed from: d */
    public final boolean m50939d(Uri uri, Activity activity, Intent intent) {
        Uri data;
        MixerArgs.Builder.ScreenType screenType = Intrinsics.areEqual(AbstractC4088g.m17176b(uri, "fusionOpenFlowBottomSheet"), "y") ? MixerArgs.Builder.ScreenType.BOTTOM_SHEET : MixerArgs.Builder.ScreenType.FULLSCREEN;
        MixerArgs.Builder builder = new MixerArgs.Builder("mobile-layout" + uri.getPath());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            Intrinsics.checkNotNull(str);
            String strM17176b = AbstractC4088g.m17176b(uri, str);
            if (strM17176b != null) {
                linkedHashMap.put(str, strM17176b);
            }
        }
        builder.m20734o(JSON.toJSONString(new HashMap(linkedHashMap)));
        String string = (intent == null || (data = intent.getData()) == null) ? null : data.toString();
        if (string == null) {
            string = "";
        }
        linkedHashMap.put("shareURL", string);
        builder.m20733n(linkedHashMap);
        return Nav.m30740h(activity).m30750D(builder.m20723c(screenType));
    }

    /* renamed from: e */
    public final boolean m50940e(Uri uri, Activity activity, Intent intent) {
        Intent intent2 = new Intent(intent);
        intent2.setClass(activity, AerInAppBrowserActivity.class);
        intent2.setData(uri);
        activity.startActivity(intent2);
        return true;
    }
}
