package cd0;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4748a;
import com.aliexpress.aer.core.mixer.experimental.data.AbstractC4958a;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dd0.AbstractC14012a;
import dk.C14059a;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p271hi.AbstractC15138b;
import p470or.AbstractC19845a;
import p470or.AbstractC19846b;
import p790yq.AbstractC23254a;
import ru.aliexpress.aer.module.aer.pdp.redesign.analytics.CategoryViewAnalytics;
import ru.aliexpress.mixer.data.MixerRequestMeta;

/* renamed from: cd0.a */
/* loaded from: classes6.dex */
public final class C3665a {

    /* renamed from: a */
    public static final C3665a f12522a = new C3665a();

    /* renamed from: d */
    public static /* synthetic */ Fragment m15871d(C3665a c3665a, Bundle bundle, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        return c3665a.m15874c(bundle, str);
    }

    /* renamed from: a */
    public final Map m15872a(Bundle bundle) {
        Map mutableMap = MapsKt.toMutableMap(AbstractC15138b.m52869a(bundle));
        mutableMap.put("productId", AbstractC14012a.m49593a(bundle));
        mutableMap.remove("preloaded");
        if (m15877g(mutableMap)) {
            mutableMap.remove("channel");
        }
        String strM49710g = C14059a.m49704b().m49710g("outside_original_url", "");
        if (AbstractC8194m.m30886g(strM49710g)) {
            try {
                mutableMap.put("originalUrl", URLEncoder.encode(strM49710g, Constants.ENCODING));
            } catch (UnsupportedEncodingException unused) {
                AbstractC8190i.m30865c("PdpFullFusionNavigator", "unable to decode originalURL", new Object[0]);
            }
        }
        String string = bundle.getString("sku_id");
        if (AbstractC8194m.m30883d(string)) {
            string = bundle.getString("skuId");
        }
        if (AbstractC8194m.m30886g(string)) {
            mutableMap.put("skuId", string != null ? string : "");
        }
        String strM66770c = CategoryViewAnalytics.m66770c();
        if (AbstractC8194m.m30886g(strM66770c)) {
            mutableMap.put("categoryJson", strM66770c);
        }
        mutableMap.put("isTrafficSessionValid", String.valueOf(AbstractC23254a.m73617a()));
        return mutableMap;
    }

    /* renamed from: b */
    public final MixerArgs.Builder m15873b(Bundle bundle, String str) {
        MixerArgs.Builder builder = new MixerArgs.Builder("mobile-layout/pdp-v3");
        builder.m20732m(str);
        builder.m20731l(MixerRequestMeta.Method.POST);
        C3665a c3665a = f12522a;
        builder.m20728i(c3665a.m15872a(bundle));
        builder.m20727h(new MixerArgs.Builder.C4989a("Detail", true));
        builder.m20733n(c3665a.m15875e(bundle));
        return builder;
    }

    /* renamed from: c */
    public final Fragment m15874c(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return AerMixerFragment.Companion.m20700b(AerMixerFragment.INSTANCE, m15873b(bundle, str).m20722b(), false, false, 6, null);
    }

    /* renamed from: e */
    public final Map m15875e(Bundle bundle) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(AbstractC15138b.m52869a(bundle));
        linkedHashMap.putAll(AbstractC4958a.m20533a(bundle));
        linkedHashMap.remove("preloaded");
        if (m15877g(linkedHashMap)) {
            linkedHashMap.remove("channel");
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    public final void m15876f(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Nav navM30755I = Nav.m30740h(activity).m30755I(AbstractC1586d.m7068b(TuplesKt.m57998to(TrackUtil.TM_URL_AFF_KEY, intent != null ? intent.getDataString() : null)));
        Intrinsics.checkNotNullExpressionValue(navM30755I, "withExtras(...)");
        AbstractC19846b.m64086a(navM30755I, new AbstractC19845a.e(intent != null ? intent.getExtras() : null, intent != null ? AbstractC4748a.m19842d(intent) : null));
    }

    /* renamed from: g */
    public final boolean m15877g(Map map) {
        return !Intrinsics.areEqual(map.get("isFromApp"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES) && Intrinsics.areEqual(map.get("channel"), "choice");
    }
}
