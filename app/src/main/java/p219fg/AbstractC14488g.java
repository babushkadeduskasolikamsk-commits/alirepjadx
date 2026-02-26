package p219fg;

import com.aliexpress.aer.core.analytics.aer.page.C4749b;
import com.aliexpress.aer.core.network.shared.util.NetworkRequestError;
import ge0.AbstractC14822d;
import ge0.C14821c;
import ge0.C14823e;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import p364kf.C17759a;
import p516qe.C20468e;
import p623te.C21850b;
import pe.C20170g;
import ru.aliexpress.mixer.experimental.data.dataSources.C20919c;
import ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody;
import ru.aliexpress.mixer.experimental.data.models.I18N;
import va0.AbstractC22454i;

/* renamed from: fg.g */
/* loaded from: classes.dex */
public abstract class AbstractC14488g {
    /* renamed from: a */
    public static final String m50988a(Map map, String str) {
        String str2;
        Iterator it = map.entrySet().iterator();
        do {
            str2 = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            if (StringsKt.equals(str3, str, true)) {
                str2 = str4;
            }
        } while (str2 == null);
        return str2;
    }

    /* renamed from: b */
    public static final C4749b m50989b(AbstractC14822d abstractC14822d) {
        String strM52021a;
        String strM66991f;
        Integer num;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        C20170g c20170g;
        C20170g c20170g2;
        JsonPrimitive jsonPrimitiveM71710m;
        JsonPrimitive jsonPrimitiveM71710m2;
        JsonPrimitive jsonPrimitiveM71710m3;
        JsonPrimitive jsonPrimitiveM71710m4;
        JsonPrimitive jsonPrimitiveM71710m5;
        JsonPrimitive jsonPrimitiveM71710m6;
        Intrinsics.checkNotNullParameter(abstractC14822d, "<this>");
        Integer num2 = null;
        if (abstractC14822d instanceof C14823e) {
            C20919c c20919cM52023a = ((C14823e) abstractC14822d).m52023a();
            MixerResponseBody mixerResponseBodyM66998a = c20919cM52023a.m66998a();
            strM66991f = mixerResponseBodyM66998a.getAlias();
            Integer numValueOf = Integer.valueOf(mixerResponseBodyM66998a.getLayout().getId());
            String strM67011f = mixerResponseBodyM66998a.getLayout().getName();
            String strM66990e = mixerResponseBodyM66998a.getAerAbTestIds();
            String strM50988a = m50988a(c20919cM52023a.m66999b(), "X-Aer-Trace-Id");
            String strM50988a2 = m50988a(c20919cM52023a.m66999b(), NetworkRequestError.EAGLEEYE_TRACE_ID);
            String strM67012g = C17759a.f52695a.m57876e() ? mixerResponseBodyM66998a.getLayout().getPageViewId() : null;
            String strM66995j = C17759a.m57800B0() ? mixerResponseBodyM66998a.getTime() : null;
            JsonObject jsonObjectM66994i = mixerResponseBodyM66998a.getResolveParameters();
            if (jsonObjectM66994i != null) {
                JsonElement jsonElement = (JsonElement) jsonObjectM66994i.get("UserID");
                String strMo59971b = (jsonElement == null || (jsonPrimitiveM71710m6 = AbstractC22454i.m71710m(jsonElement)) == null) ? null : jsonPrimitiveM71710m6.mo59971b();
                JsonElement jsonElement2 = (JsonElement) jsonObjectM66994i.get("user.settings.currency");
                String strMo59971b2 = (jsonElement2 == null || (jsonPrimitiveM71710m5 = AbstractC22454i.m71710m(jsonElement2)) == null) ? null : jsonPrimitiveM71710m5.mo59971b();
                JsonElement jsonElement3 = (JsonElement) jsonObjectM66994i.get("user.settings.city");
                String strMo59971b3 = (jsonElement3 == null || (jsonPrimitiveM71710m4 = AbstractC22454i.m71710m(jsonElement3)) == null) ? null : jsonPrimitiveM71710m4.mo59971b();
                JsonElement jsonElement4 = (JsonElement) jsonObjectM66994i.get("user.settings.region");
                String strMo59971b4 = (jsonElement4 == null || (jsonPrimitiveM71710m3 = AbstractC22454i.m71710m(jsonElement4)) == null) ? null : jsonPrimitiveM71710m3.mo59971b();
                JsonElement jsonElement5 = (JsonElement) jsonObjectM66994i.get("user.settings.province");
                String strMo59971b5 = (jsonElement5 == null || (jsonPrimitiveM71710m2 = AbstractC22454i.m71710m(jsonElement5)) == null) ? null : jsonPrimitiveM71710m2.mo59971b();
                JsonElement jsonElement6 = (JsonElement) jsonObjectM66994i.get("abtest_override");
                Boolean boolM71702e = (jsonElement6 == null || (jsonPrimitiveM71710m = AbstractC22454i.m71710m(jsonElement6)) == null) ? null : AbstractC22454i.m71702e(jsonPrimitiveM71710m);
                boolean login = C20468e.f60192a.m65461b().getLogin();
                I18N i18nM66992g = mixerResponseBodyM66998a.getI18n();
                c20170g2 = new C20170g(strMo59971b, null, i18nM66992g != null ? i18nM66992g.getLang() : null, login, strMo59971b2, strMo59971b4, strMo59971b5, strMo59971b3, null, null, strM66990e, null, boolM71702e, 2818, null);
            } else {
                c20170g2 = null;
            }
            if (strM66990e == null) {
                C21850b.f64903a.m69827h("Missing aerAbTestIds from mixer, layout: " + strM67011f);
            }
            str5 = strM50988a2;
            strM52021a = null;
            num = numValueOf;
            str = strM67011f;
            c20170g = c20170g2;
            str3 = strM66990e;
            str4 = strM50988a;
            str2 = strM67012g;
            str6 = strM66995j;
        } else {
            if (!(abstractC14822d instanceof C14821c)) {
                throw new NoWhenBranchMatchedException();
            }
            C14821c c14821c = (C14821c) abstractC14822d;
            Integer numM52022b = c14821c.m52022b();
            strM52021a = c14821c.m52021a();
            strM66991f = "Error";
            num = null;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            c20170g = null;
            num2 = numM52022b;
        }
        return new C4749b(strM66991f, null, null, num, str, str2, null, null, str3, str4, str5, null, false, false, false, null, str6, c20170g, MapsKt.mapOf(TuplesKt.m57998to("errorCode", num2), TuplesKt.m57998to("errorText", strM52021a)), null, 587974, null);
    }
}
