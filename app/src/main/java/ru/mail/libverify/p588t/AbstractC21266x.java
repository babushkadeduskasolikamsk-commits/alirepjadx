package ru.mail.libverify.p588t;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.taobao.accs.common.Constants;
import hh0.AbstractC15131a;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.mail.libverify.p580n.InterfaceC21179e;
import ru.mail.libverify.p582o0.AbstractC21229m;
import sf0.C21529a;
import sf0.C21530b;
import uf0.InterfaceC22236o;
import yg0.C23216e;

/* renamed from: ru.mail.libverify.t.x */
/* loaded from: classes6.dex */
public abstract class AbstractC21266x {
    /* renamed from: a */
    public static final Boolean m68316a(Context context) throws ClassNotFoundException {
        Boolean bool;
        try {
            Class<?> cls = Class.forName("miui.telephony.TelephonyManager");
            bool = (Boolean) Class.forName("miui.telephony.TelephonyManagerEx").getMethod("isDualVolteSupported", null).invoke(cls.getMethod("getDefault", null).invoke(cls, null), null);
        } catch (Exception e11) {
            AbstractC15131a.m52857f("ExtendedPhoneInfo", "Failed to read dual4g info: " + e11);
            bool = null;
        }
        if (bool == null) {
            return null;
        }
        if (!bool.booleanValue()) {
            return Boolean.FALSE;
        }
        int i11 = Settings.Global.getInt(context.getContentResolver(), "dual_4g_mode_enabled", -1);
        if (i11 == -1) {
            return null;
        }
        return Boolean.valueOf(i11 == 1);
    }

    /* renamed from: b */
    public static final String m68317b(C23216e c23216e, InterfaceC22236o interfaceC22236o, InterfaceC21179e interfaceC21179e) throws JSONException {
        c23216e.getTimeProvider();
        System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        m68322g(jSONObject, "batteryLevel", new C21247e(c23216e));
        m68322g(jSONObject, "defaultLocale", C21248f.f63071a);
        m68322g(jSONObject, "applicationInfo", new C21249g(c23216e, interfaceC21179e));
        m68322g(jSONObject, "device", C21250h.f63074a);
        m68322g(jSONObject, "deviceId", new C21251i(c23216e));
        m68322g(jSONObject, "networkInfo", new C21252j(c23216e, interfaceC22236o));
        m68322g(jSONObject, Constants.KEY_OS_VERSION, C21253k.f63078a);
        m68322g(jSONObject, "permissions", new C21254l(c23216e));
        m68322g(jSONObject, "simCardsInfo", new C21255m(c23216e));
        jSONObject.put("platform", "Android");
        return jSONObject.toString();
    }

    /* renamed from: c */
    public static final JSONObject m68318c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        m68322g(jSONObject, CommonUrlParts.MANUFACTURER, C21245c.f63068a);
        m68322g(jSONObject, "model", C21246d.f63069a);
        return jSONObject;
    }

    /* renamed from: d */
    public static final JSONObject m68319d(Context context, C21529a c21529a) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (C21530b c21530b : c21529a.m69090k()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("operator", c21530b.m69102f());
                jSONObject2.put("operatorName", c21530b.m69105i());
                jSONObject2.put("countryId", c21530b.m69106j());
                jSONObject2.put("roaming", c21530b.m69109m());
                jSONObject2.put("networkOperator", c21530b.m69100d());
                jSONObject2.put("networkOperatorName", c21530b.m69101e());
                jSONObject2.put("networkCountryId", c21530b.m69097a());
                jSONObject2.put("slotIndex", c21530b.m69108l());
                jSONArray.put(jSONObject2);
            } catch (Throwable th2) {
                AbstractC15131a.m52858g("ExtendedPhoneInfo", "failed to get sim card info", th2);
            }
        }
        m68322g(jSONObject, "simCount", new C21261s(c21529a));
        m68322g(jSONObject, "simSlotsCount", new C21262t(c21529a));
        m68322g(jSONObject, "isDual4gSupported", new C21263u(context));
        jSONObject.put("simList", jSONArray);
        return jSONObject;
    }

    /* renamed from: e */
    public static final JSONObject m68320e(Context context, InterfaceC22236o interfaceC22236o) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        m68322g(jSONObject, "isVoiceCapable", new C21256n(context));
        m68322g(jSONObject, "roaming", new C21257o(context));
        m68322g(jSONObject, "data", new C21258p(context));
        m68322g(jSONObject, "hasVpnConnection", new C21259q(interfaceC22236o));
        m68322g(jSONObject, "hasCellularConnection", new C21260r(context, interfaceC22236o));
        return jSONObject;
    }

    /* renamed from: f */
    public static final JSONObject m68321f(Context context, boolean z11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        m68322g(jSONObject, "kotlinVersion", C21241a.f63064a);
        if (z11) {
            m68322g(jSONObject, "signatures", new C21243b(context));
        }
        return jSONObject;
    }

    /* renamed from: g */
    public static final void m68322g(JSONObject jSONObject, String str, Function0 function0) throws JSONException {
        Object objInvoke;
        try {
            objInvoke = function0.invoke();
        } catch (Throwable unused) {
            objInvoke = "undefined";
        }
        if (objInvoke != null) {
            jSONObject.put(str, objInvoke);
        }
    }

    /* renamed from: h */
    public static final JSONObject m68323h(Context context) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_NETWORK_STATE", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.READ_PHONE_STATE", "android.permission.READ_SMS", "android.permission.RECEIVE_SMS"})) {
            jSONObject.put(StringsKt.removePrefix(str, (CharSequence) "android.permission."), AbstractC21229m.m68283m(context, str));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            jSONObject.put("READ_PHONE_NUMBERS", AbstractC21229m.m68283m(context, "android.permission.READ_PHONE_NUMBERS"));
        }
        jSONObject.put("getCellularSignalLevel", AbstractC21229m.m68283m(context, "android.permission.ACCESS_COARSE_LOCATION") || AbstractC21229m.m68283m(context, "android.permission.ACCESS_FINE_LOCATION"));
        return jSONObject;
    }
}
