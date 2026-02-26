package p806z6;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.Fragment;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4748a;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.utils.C5294f;
import com.aliexpress.service.nav.Nav;
import com.google.gson.C12444j;
import com.google.gson.C12445k;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import p470or.AbstractC19845a;
import p470or.AbstractC19846b;

/* renamed from: z6.a */
/* loaded from: classes3.dex */
public final class C23338a {

    /* renamed from: a */
    public static final C23338a f69485a = new C23338a();

    /* renamed from: b */
    public static final List f69486b = CollectionsKt.listOf((Object[]) new String[]{"AEUIPresentAnimaitonDisableUserInfoKey", "back_reload_hint", "__alias", "from"});

    /* renamed from: e */
    public static final void m73856e(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Nav navM30740h = Nav.m30740h(activity);
        Intrinsics.checkNotNullExpressionValue(navM30740h, "from(...)");
        AbstractC19846b.m64086a(navM30740h, new AbstractC19845a.g(intent != null ? intent.getExtras() : null, intent != null ? AbstractC4748a.m19842d(intent) : null));
    }

    /* renamed from: f */
    public static final void m73857f(Activity activity) {
        MixerArgs.Builder builderM73858a;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Bundle extras = activity.getIntent().getExtras();
        Nav.m30740h(activity).m30750D((extras == null || (builderM73858a = f69485a.m73858a(extras)) == null) ? null : builderM73858a.m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN));
        activity.finish();
    }

    /* renamed from: a */
    public final MixerArgs.Builder m73858a(Bundle bundle) throws UnsupportedEncodingException {
        Map mapM73859b = m73859b(bundle);
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21561n().m21517b());
        builder.m20733n(mapM73859b);
        builder.m20734o(f69485a.m73860c(bundle));
        return builder;
    }

    /* renamed from: b */
    public final Map m73859b(Bundle bundle) throws UnsupportedEncodingException {
        String str;
        String string;
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        Set<String> setKeySet = bundle.keySet();
        if (setKeySet == null) {
            setKeySet = SetsKt.emptySet();
        }
        Iterator<String> it = setKeySet.iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (!f69486b.contains(next)) {
                try {
                    String string2 = bundle.getString(next);
                    if (string2 == null) {
                        Intrinsics.checkNotNull(next);
                    } else {
                        Intrinsics.checkNotNull(next);
                        String strEncode = URLEncoder.encode(string2, Constants.ENCODING);
                        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                    }
                } catch (UnsupportedEncodingException e11) {
                    Log.e("SearchSuggestNavigator", "Could not encode param '" + next + "': " + bundle.getString(next), e11);
                }
            }
        }
        mapCreateMapBuilder.put("analyticsPageName", "Search");
        CharSequence charSequence = bundle.getCharSequence("query");
        if (charSequence != null && (string = charSequence.toString()) != null) {
            str = string;
        }
        mapCreateMapBuilder.put("query", str);
        return MapsKt.build(mapCreateMapBuilder);
    }

    /* renamed from: c */
    public final String m73860c(Bundle bundle) {
        C12445k c12445k = new C12445k();
        Set<String> setKeySet = bundle.keySet();
        if (setKeySet == null) {
            setKeySet = SetsKt.emptySet();
        }
        for (String str : setKeySet) {
            if (!f69486b.contains(str)) {
                try {
                    String string = bundle.getString(str);
                    if (string == null) {
                        c12445k.m44846r(str, C12444j.f37409a);
                    } else {
                        c12445k.m44847s(str, URLEncoder.encode(string, Constants.ENCODING));
                    }
                } catch (UnsupportedEncodingException e11) {
                    Log.e("SearchSuggestNavigator", "Could not encode param '" + str + "': " + bundle.getString(str), e11);
                }
            }
        }
        String string2 = c12445k.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    /* renamed from: d */
    public final Fragment m73861d(Bundle extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        return AerMixerFragment.Companion.m20700b(AerMixerFragment.INSTANCE, m73858a(extras).m20722b(), false, false, 6, null);
    }
}
