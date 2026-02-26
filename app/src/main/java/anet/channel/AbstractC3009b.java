package anet.channel;

import android.text.TextUtils;
import anet.channel.strategy.C3056l;
import anet.channel.strategy.ConnProtocol;
import com.taobao.accs.common.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p508q5.AbstractC20367b;

/* renamed from: anet.channel.b */
/* loaded from: classes.dex */
public abstract class AbstractC3009b {

    /* renamed from: a */
    public static volatile boolean f10904a = false;

    /* renamed from: b */
    public static volatile boolean f10905b = true;

    /* renamed from: c */
    public static volatile boolean f10906c = true;

    /* renamed from: d */
    public static volatile boolean f10907d = true;

    /* renamed from: e */
    public static volatile boolean f10908e = false;

    /* renamed from: f */
    public static volatile boolean f10909f = false;

    /* renamed from: g */
    public static volatile long f10910g = 43200000;

    /* renamed from: h */
    public static volatile boolean f10911h = true;

    /* renamed from: i */
    public static volatile boolean f10912i = true;

    /* renamed from: j */
    public static boolean f10913j = true;

    /* renamed from: k */
    public static boolean f10914k = false;

    /* renamed from: l */
    public static volatile boolean f10915l = false;

    /* renamed from: m */
    public static volatile boolean f10916m = true;

    /* renamed from: n */
    public static volatile boolean f10917n = true;

    /* renamed from: o */
    public static volatile int f10918o = 10000;

    /* renamed from: A */
    public static void m14098A(boolean z11) {
        f10915l = z11;
    }

    /* renamed from: B */
    public static void m14099B(boolean z11) {
        f10907d = z11;
    }

    /* renamed from: a */
    public static int m14100a() {
        return f10918o;
    }

    /* renamed from: b */
    public static long m14101b() {
        return f10910g;
    }

    /* renamed from: c */
    public static boolean m14102c() {
        return f10904a;
    }

    /* renamed from: d */
    public static boolean m14103d() {
        return f10913j;
    }

    /* renamed from: e */
    public static boolean m14104e() {
        return f10914k;
    }

    /* renamed from: f */
    public static boolean m14105f() {
        return f10906c;
    }

    /* renamed from: g */
    public static boolean m14106g() {
        return f10905b;
    }

    /* renamed from: h */
    public static boolean m14107h() {
        return f10909f;
    }

    /* renamed from: i */
    public static boolean m14108i() {
        return f10912i;
    }

    /* renamed from: j */
    public static boolean m14109j() {
        return f10911h;
    }

    /* renamed from: k */
    public static boolean m14110k() {
        return f10917n;
    }

    /* renamed from: l */
    public static boolean m14111l() {
        return f10916m;
    }

    /* renamed from: m */
    public static boolean m14112m() {
        return f10908e;
    }

    /* renamed from: n */
    public static boolean m14113n() {
        return f10915l;
    }

    /* renamed from: o */
    public static boolean m14114o() {
        return f10907d;
    }

    /* renamed from: p */
    public static void m14115p(String str) throws JSONException {
        if (AbstractC3018e.m14186j() && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    String string = jSONObject.getString(Constants.KEY_HOST);
                    if (!AbstractC20367b.m65193a(string)) {
                        return;
                    }
                    C3056l.m14352b().m14354c(string, ConnProtocol.valueOf(jSONObject.getString("protocol"), jSONObject.getString("rtt"), jSONObject.getString("publicKey")));
                    if (jSONObject.getBoolean("isKeepAlive")) {
                        SessionCenter.getInstance().registerSessionInfo(C3024k.m14218a(string, true, false, null, null, null));
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: q */
    public static void m14116q(boolean z11) {
        f10904a = z11;
    }

    /* renamed from: r */
    public static void m14117r(boolean z11) {
        f10906c = z11;
    }

    /* renamed from: s */
    public static void m14118s(boolean z11) {
        f10905b = z11;
    }

    /* renamed from: t */
    public static void m14119t(boolean z11) {
        f10909f = z11;
    }

    /* renamed from: u */
    public static void m14120u(boolean z11) {
        f10912i = z11;
    }

    /* renamed from: v */
    public static void m14121v(long j11) {
        f10910g = j11;
    }

    /* renamed from: w */
    public static void m14122w(boolean z11) {
        f10911h = z11;
    }

    /* renamed from: x */
    public static void m14123x(boolean z11) {
        f10917n = z11;
    }

    /* renamed from: y */
    public static void m14124y(boolean z11) {
        f10916m = z11;
    }

    /* renamed from: z */
    public static void m14125z(boolean z11) {
        f10908e = z11;
    }
}
