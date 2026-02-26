package hn;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alibaba.aliexpress.gundam.ocean.mtop.C4067b;
import com.alibaba.fastjson.JSON;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4748a;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.utils.C5294f;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p470or.AbstractC19845a;
import p470or.AbstractC19846b;

/* renamed from: hn.b */
/* loaded from: classes4.dex */
public final class C15183b {

    /* renamed from: a */
    public static final C15183b f44876a = new C15183b();

    /* renamed from: d */
    public static final void m52976d(Activity activity, Intent intent) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (intent == null || (bundle = intent.getExtras()) == null) {
            bundle = new Bundle();
        }
        Nav navM30740h = Nav.m30740h(activity);
        Intrinsics.checkNotNullExpressionValue(navM30740h, "from(...)");
        AbstractC19846b.m64086a(navM30740h, new AbstractC19845a.f(f44876a.m52977a(bundle, intent != null ? intent.getData() : null), intent != null ? AbstractC4748a.m19842d(intent) : null));
    }

    /* renamed from: a */
    public final Bundle m52977a(Bundle bundle, Uri uri) {
        if (uri != null) {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                if (!bundle.containsKey(str)) {
                    bundle.putString(str, uri.getQueryParameter(str));
                }
            }
        }
        return bundle;
    }

    /* renamed from: b */
    public final MixerArgs.Builder m52978b(Map map) {
        String strM17099b = C4067b.m17097c().m17099b("mtop", "aer.acs.aliexpress.ru");
        String jSONString = JSON.toJSONString(map);
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21559l().m21517b());
        builder.m20734o(jSONString);
        builder.m20729j(MapsKt.mapOf(TuplesKt.m57998to("x-reqbiz-ext", strM17099b)));
        Map mutableMap = MapsKt.toMutableMap(map);
        Intrinsics.checkNotNull(strM17099b);
        mutableMap.put("reqBizExt", strM17099b);
        builder.m20733n(mutableMap);
        builder.m20727h(new MixerArgs.Builder.C4989a("ProductList", true));
        return builder;
    }

    /* renamed from: c */
    public final Fragment m52979c(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return AerMixerFragment.Companion.m20700b(AerMixerFragment.INSTANCE, m52978b(new C15185d(activity).m52986e(bundle)).m20722b(), false, false, 6, null);
    }

    /* renamed from: e */
    public final void m52980e(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Bundle extras = activity.getIntent().getExtras();
        if (extras == null) {
            return;
        }
        m52977a(extras, activity.getIntent().getData());
        Nav.m30740h(activity).m30750D(m52978b(new C15185d(activity).m52986e(extras)).m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN));
        activity.finish();
    }
}
