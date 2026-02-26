package uc0;

import android.os.Build;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.android.netutil.UtilTool;
import org.android.spdy.SpdyAgent;
import org.android.spdy.spduLog;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: uc0.c */
/* loaded from: classes3.dex */
public abstract class AbstractC22204c {

    /* renamed from: a */
    public static final List f65872a = new ArrayList();

    /* renamed from: b */
    public static volatile boolean f65873b = true;

    /* renamed from: c */
    public static volatile boolean f65874c = true;

    /* renamed from: d */
    public static volatile boolean f65875d = true;

    /* renamed from: e */
    public static CopyOnWriteArrayList f65876e = null;

    /* renamed from: f */
    public static CopyOnWriteArrayList f65877f = null;

    /* renamed from: g */
    public static CopyOnWriteArrayList f65878g = null;

    /* renamed from: h */
    public static volatile boolean f65879h = true;

    /* renamed from: i */
    public static CopyOnWriteArrayList f65880i = null;

    /* renamed from: j */
    public static volatile long f65881j = 5000;

    /* renamed from: k */
    public static volatile long f65882k = 6000;

    /* renamed from: l */
    public static volatile boolean f65883l = true;

    /* renamed from: m */
    public static volatile boolean f65884m = true;

    /* renamed from: n */
    public static volatile boolean f65885n = true;

    /* renamed from: o */
    public static volatile long f65886o = 2500;

    /* renamed from: p */
    public static volatile long f65887p = DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS;

    /* renamed from: q */
    public static volatile ConcurrentHashMap f65888q = null;

    /* renamed from: r */
    public static volatile long f65889r = 1500;

    /* renamed from: s */
    public static volatile long f65890s = DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS;

    /* renamed from: t */
    public static volatile ConcurrentHashMap f65891t = null;

    /* renamed from: u */
    public static volatile boolean f65892u = true;

    /* renamed from: v */
    public static CopyOnWriteArrayList f65893v = null;

    /* renamed from: w */
    public static CopyOnWriteArrayList f65894w = null;

    /* renamed from: x */
    public static volatile ConcurrentHashMap f65895x = null;

    /* renamed from: y */
    public static volatile long f65896y = 604800000;

    /* renamed from: z */
    public static volatile boolean f65897z = true;

    /* renamed from: A */
    public static volatile boolean f65856A = false;

    /* renamed from: B */
    public static volatile boolean f65857B = true;

    /* renamed from: C */
    public static volatile boolean f65858C = true;

    /* renamed from: D */
    public static volatile boolean f65859D = true;

    /* renamed from: E */
    public static volatile boolean f65860E = true;

    /* renamed from: F */
    public static volatile boolean f65861F = true;

    /* renamed from: G */
    public static volatile boolean f65862G = false;

    /* renamed from: H */
    public static volatile boolean f65863H = false;

    /* renamed from: I */
    public static volatile boolean f65864I = false;

    /* renamed from: J */
    public static volatile boolean f65865J = false;

    /* renamed from: K */
    public static volatile boolean f65866K = false;

    /* renamed from: L */
    public static volatile boolean f65867L = false;

    /* renamed from: M */
    public static volatile boolean f65868M = false;

    /* renamed from: N */
    public static volatile boolean f65869N = false;

    /* renamed from: O */
    public static volatile boolean f65870O = false;

    /* renamed from: P */
    public static volatile boolean f65871P = false;

    /* renamed from: A */
    public static boolean m70752A() {
        return f65867L;
    }

    /* renamed from: A0 */
    public static void m70753A0(boolean z11) {
        f65870O = z11;
        SpdyAgent.configSwitchValueByKey(17L, z11 ? 1 : 0, 0.0d, null);
    }

    /* renamed from: B */
    public static boolean m70754B() {
        return f65892u;
    }

    /* renamed from: B0 */
    public static void m70755B0(boolean z11) {
        f65884m = z11;
        SpdyAgent.configSwitchValueByKey(16L, z11 ? 1 : 0, 0.0d, null);
    }

    /* renamed from: C */
    public static boolean m70756C() {
        return f65874c;
    }

    /* renamed from: C0 */
    public static void m70757C0(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            try {
                int i11 = new JSONObject(str).getInt("tunnel_quic_cc_type");
                SpdyAgent.configSwitchValueByKey(18L, i11, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "tunnel_quic_cc_type=" + i11, new Object[0]);
            } catch (Exception unused) {
            }
        } catch (Exception e11) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[parseTunnelParameterConfigAndSet] error", e11);
        }
    }

    /* renamed from: D */
    public static boolean m70758D() {
        return f65857B;
    }

    /* renamed from: D0 */
    public static void m70759D0(boolean z11) {
        f65883l = z11;
    }

    /* renamed from: E */
    public static boolean m70760E() {
        return f65858C;
    }

    /* renamed from: E0 */
    public static void m70761E0(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            JSONArray jSONArray = new JSONArray(str);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getString(i11);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f65876e = copyOnWriteArrayList;
        } catch (Exception e11) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setConnectFastTimeoutHostWhiteList] error", e11);
        }
    }

    /* renamed from: F */
    public static boolean m70762F() {
        return f65871P;
    }

    /* renamed from: G */
    public static boolean m70763G() {
        return f65859D;
    }

    /* renamed from: H */
    public static boolean m70764H() {
        return f65865J;
    }

    /* renamed from: I */
    public static boolean m70765I() {
        return f65885n;
    }

    /* renamed from: J */
    public static boolean m70766J() {
        return f65873b;
    }

    /* renamed from: K */
    public static boolean m70767K() {
        return f65864I;
    }

    /* renamed from: L */
    public static boolean m70768L() {
        return f65870O;
    }

    /* renamed from: M */
    public static boolean m70769M() {
        return f65883l;
    }

    /* renamed from: N */
    public static void m70770N(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                boolean z11 = jSONObject.getBoolean("path_stats_converter_enable");
                SpdyAgent.configSwitchValueByKey(3L, z11 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "path_stats_converter_enable=" + z11, new Object[0]);
            } catch (Exception unused) {
            }
            try {
                int i11 = jSONObject.getInt("path_keep_alive_time");
                SpdyAgent.configSwitchValueByKey(5L, i11, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "path_keep_alive_time=" + i11, new Object[0]);
            } catch (Exception unused2) {
            }
            try {
                int i12 = jSONObject.getInt("scheduler_type");
                SpdyAgent.configSwitchValueByKey(6L, i12, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "scheduler_type=" + i12, new Object[0]);
            } catch (Exception unused3) {
            }
            try {
                int i13 = jSONObject.getInt("reinjection_type");
                SpdyAgent.configSwitchValueByKey(7L, i13, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "reinjection_type=" + i13, new Object[0]);
            } catch (Exception unused4) {
            }
            try {
                int i14 = jSONObject.getInt("mp_enable_reinjection_type");
                SpdyAgent.configSwitchValueByKey(8L, i14, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "mp_enable_reinjection_type=" + i14, new Object[0]);
            } catch (Exception unused5) {
            }
            try {
                double d11 = jSONObject.getDouble("reinj_deadline_srtt_factor");
                SpdyAgent.configSwitchValueByKey(9L, 0, d11, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "reinj_deadline_srtt_factor=" + d11, new Object[0]);
            } catch (Exception unused6) {
            }
            try {
                int i15 = jSONObject.getInt("path_recovery_send_count");
                SpdyAgent.configSwitchValueByKey(10L, i15, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "path_recovery_send_count=" + i15, new Object[0]);
            } catch (Exception unused7) {
            }
            try {
                int i16 = jSONObject.getInt("path_recovery_max_pto_count");
                SpdyAgent.configSwitchValueByKey(11L, i16, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "path_recovery_max_pto_count=" + i16, new Object[0]);
            } catch (Exception unused8) {
            }
            try {
                int i17 = jSONObject.getInt("path_recovery_wait_time");
                SpdyAgent.configSwitchValueByKey(12L, i17, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "path_recovery_wait_time=" + i17, new Object[0]);
            } catch (Exception unused9) {
            }
            try {
                boolean z12 = jSONObject.getBoolean("enable_path_info");
                SpdyAgent.configSwitchValueByKey(27L, z12 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "enable_path_info=" + z12, new Object[0]);
            } catch (Exception unused10) {
            }
            try {
                m70775S(jSONObject.getBoolean("enable_amdc_mp"));
            } catch (Exception unused11) {
            }
        } catch (Exception e11) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[parseMpquicParameterConfigAndSet] error", e11);
        }
    }

    /* renamed from: O */
    public static void m70771O(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Long lValueOf = Long.valueOf(jSONObject.optLong("ack_frequency"));
            SpdyAgent.configSwitchValueByKey(19L, lValueOf.intValue(), 0.0d, null);
            Long lValueOf2 = Long.valueOf(jSONObject.optLong("max_ack_delay_ms"));
            SpdyAgent.configSwitchValueByKey(20L, lValueOf2.intValue(), 0.0d, null);
            Long lValueOf3 = Long.valueOf(jSONObject.optLong("datagram_redundancy"));
            SpdyAgent.configSwitchValueByKey(21L, lValueOf3.intValue(), 0.0d, null);
            Long lValueOf4 = Long.valueOf(jSONObject.optLong("datagram_redundant_probe_us"));
            SpdyAgent.configSwitchValueByKey(22L, lValueOf4.intValue(), 0.0d, null);
            try {
                boolean z11 = jSONObject.getBoolean("enable_pmtu");
                SpdyAgent.configSwitchValueByKey(26L, z11 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "enable_pmtu=" + z11, new Object[0]);
            } catch (Exception unused) {
            }
            try {
                boolean z12 = jSONObject.getBoolean("enable_mp_bg_opt");
                SpdyAgent.configSwitchValueByKey(28L, z12 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "enable_mp_bg_opt=" + z12, new Object[0]);
            } catch (Exception unused2) {
            }
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setAccsParameterConfig]", "ack_frequency", lValueOf, "max_ack_delay_ms", lValueOf2, "redundancy", lValueOf3, "redundant_probe_us", lValueOf4);
        } catch (Exception e11) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setAccsParameterConfig] error", e11);
        }
    }

    /* renamed from: P */
    public static void m70772P(boolean z11) {
        f65897z = z11;
    }

    /* renamed from: Q */
    public static void m70773Q(boolean z11) {
        f65860E = z11;
    }

    /* renamed from: R */
    public static void m70774R(boolean z11) {
        f65869N = z11;
    }

    /* renamed from: S */
    public static void m70775S(boolean z11) {
        f65861F = z11;
    }

    /* renamed from: T */
    public static void m70776T(boolean z11) {
        f65875d = z11;
    }

    /* renamed from: U */
    public static void m70777U(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            JSONArray jSONArray = new JSONArray(str);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getString(i11);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f65878g = copyOnWriteArrayList;
        } catch (Exception e11) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setBackgroundMultiNetworkBrandBlockList] error", e11);
        }
    }

    /* renamed from: V */
    public static void m70778V(boolean z11) {
        f65866K = z11;
    }

    /* renamed from: W */
    public static void m70779W(boolean z11) {
        f65856A = z11;
    }

    /* renamed from: X */
    public static void m70780X(boolean z11) {
        f65862G = z11;
    }

    /* renamed from: Y */
    public static void m70781Y(boolean z11) {
        f65879h = z11;
    }

    /* renamed from: Z */
    public static void m70782Z(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            JSONArray jSONArray = new JSONArray(str);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getString(i11);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f65880i = copyOnWriteArrayList;
        } catch (Exception e11) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setConnectFastTimeoutHostWhiteList] error", e11);
        }
    }

    /* renamed from: a */
    public static long m70783a() {
        return f65890s;
    }

    /* renamed from: a0 */
    public static void m70784a0(boolean z11) {
        f65863H = z11;
    }

    /* renamed from: b */
    public static long m70785b() {
        return f65887p;
    }

    /* renamed from: b0 */
    public static void m70786b0(boolean z11) {
        SpdyAgent.configSwitchValueByKey(15L, z11 ? 1 : 0, 0.0d, null);
        spduLog.Tloge("tnetsdk.SwitchConfig", null, "http3_opt_enable=" + z11, new Object[0]);
    }

    /* renamed from: c */
    public static long m70787c() {
        return f65896y;
    }

    /* renamed from: c0 */
    public static void m70788c0(boolean z11) {
        SpdyAgent.configSwitchValueByKey(24L, z11 ? 1 : 0, 0.0d, null);
    }

    /* renamed from: d */
    public static long m70789d() {
        return f65881j;
    }

    /* renamed from: d0 */
    public static void m70790d0(boolean z11) {
        SpdyAgent.configSwitchValueByKey(1L, z11 ? 1 : 0, 0.0d, null);
    }

    /* renamed from: e */
    public static long m70791e() {
        return f65889r;
    }

    /* renamed from: e0 */
    public static void m70792e0(long j11) {
        SpdyAgent.configSwitchValueByKey(14L, (int) j11, 0.0d, null);
    }

    /* renamed from: f */
    public static long m70793f() {
        return f65886o;
    }

    /* renamed from: f0 */
    public static void m70794f0(boolean z11) {
        f65868M = z11;
    }

    /* renamed from: g */
    public static long m70795g() {
        return f65882k;
    }

    /* renamed from: g0 */
    public static void m70796g0(boolean z11) {
        f65867L = z11;
    }

    /* renamed from: h */
    public static boolean m70797h() {
        return f65897z;
    }

    /* renamed from: h0 */
    public static void m70798h0(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            f65894w = null;
            return;
        }
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            JSONArray jSONArray = new JSONArray(str);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getString(i11);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f65894w = copyOnWriteArrayList;
        } catch (Exception e11) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setMpquicConnecAddSpeedHostWhiteList] error", e11);
        }
    }

    /* renamed from: i */
    public static boolean m70799i() {
        return f65860E;
    }

    /* renamed from: i0 */
    public static void m70800i0(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            f65893v = null;
            return;
        }
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            JSONArray jSONArray = new JSONArray(str);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getString(i11);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f65893v = copyOnWriteArrayList;
        } catch (Exception e11) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setMpquicConnectCompensateHostWhiteList] error", e11);
        }
    }

    /* renamed from: j */
    public static boolean m70801j() {
        return f65869N;
    }

    /* renamed from: j0 */
    public static void m70802j0(boolean z11) {
        f65892u = z11;
    }

    /* renamed from: k */
    public static boolean m70803k() {
        return f65861F;
    }

    /* renamed from: k0 */
    public static void m70804k0(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            f65895x = null;
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if ("*".equals(obj)) {
                        concurrentHashMap.put(next, f65872a);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i11 = 0; i11 < length; i11++) {
                            Object obj2 = jSONArray.get(i11);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception e11) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setMpquicRequestAddSpeedWhiteURL] parse jsonObject failed", e11);
        }
        f65895x = concurrentHashMap;
    }

    /* renamed from: l */
    public static boolean m70805l() {
        return f65875d;
    }

    /* renamed from: l0 */
    public static void m70806l0(boolean z11) {
        f65874c = z11;
    }

    /* renamed from: m */
    public static boolean m70807m() {
        return f65866K;
    }

    /* renamed from: m0 */
    public static void m70808m0(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            JSONArray jSONArray = new JSONArray(str);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getString(i11);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f65877f = copyOnWriteArrayList;
        } catch (Exception e11) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setMultiNetworkHarmonyWhiteList] error", e11);
        }
    }

    /* renamed from: n */
    public static boolean m70809n() {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, "isChannelMemOptEnable", "isChannelMemOptEnable", Boolean.valueOf(f65856A), "getProcessName", UtilTool.getProcessName());
        return f65856A && ILaunchRuntime.PROCESS_CHANNEL.equals(UtilTool.getProcessName());
    }

    /* renamed from: n0 */
    public static void m70810n0(boolean z11) {
        f65857B = z11;
    }

    /* renamed from: o */
    public static boolean m70811o() {
        return f65862G;
    }

    /* renamed from: o0 */
    public static void m70812o0(long j11) {
        if (j11 > 0) {
            f65896y = j11;
        }
    }

    /* renamed from: p */
    public static boolean m70813p() {
        return f65879h;
    }

    /* renamed from: p0 */
    public static void m70814p0(boolean z11) {
        SpdyAgent.configSwitchValueByKey(25L, z11 ? 1 : 0, 0.0d, null);
    }

    /* renamed from: q */
    public static boolean m70815q() {
        return f65863H;
    }

    /* renamed from: q0 */
    public static void m70816q0(long j11) {
        if (j11 > 20000) {
            j11 = 20000;
        }
        if (j11 > 0) {
            f65881j = j11;
        }
    }

    /* renamed from: r */
    public static boolean m70817r() {
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = f65878g;
            if (copyOnWriteArrayList == null) {
                return false;
            }
            if (copyOnWriteArrayList.contains("*")) {
                return true;
            }
            return f65878g.contains(Build.BRAND.toLowerCase());
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: r0 */
    public static void m70818r0(boolean z11) {
        f65858C = z11;
    }

    /* renamed from: s */
    public static boolean m70819s(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = f65880i) == null) {
            return false;
        }
        if (copyOnWriteArrayList.contains("*")) {
            return true;
        }
        return f65880i.contains(str);
    }

    /* renamed from: s0 */
    public static void m70820s0(boolean z11) {
        f65871P = z11;
    }

    /* renamed from: t */
    public static boolean m70821t(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = f65894w) == null) {
            return false;
        }
        if (copyOnWriteArrayList.contains("*")) {
            return true;
        }
        return f65894w.contains(str);
    }

    /* renamed from: t0 */
    public static void m70822t0(boolean z11) {
        f65859D = z11;
    }

    /* renamed from: u */
    public static boolean m70823u(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = f65893v) == null) {
            return false;
        }
        if (copyOnWriteArrayList.contains("*")) {
            return true;
        }
        return f65893v.contains(str);
    }

    /* renamed from: u0 */
    public static void m70824u0(String str) throws JSONException {
        char c11;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        if (TextUtils.isEmpty(str)) {
            f65888q = null;
            f65891t = null;
            return;
        }
        try {
            JSONArray jSONArray3 = new JSONArray(str);
            int i11 = 0;
            while (i11 < jSONArray3.length()) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                JSONObject jSONObject = jSONArray3.getJSONObject(i11);
                String string = jSONObject.getString("type");
                if (TextUtils.isEmpty(string)) {
                    jSONArray = jSONArray3;
                } else {
                    long jOptLong = jSONObject.optLong("request_idle_time");
                    long jOptLong2 = jSONObject.optLong("body_idle_time");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("url");
                    if (jSONObjectOptJSONObject == null) {
                        jSONArray = jSONArray3;
                    } else {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object obj = jSONObjectOptJSONObject.get(next);
                            if ("*".equals(obj)) {
                                concurrentHashMap.put(next, f65872a);
                            } else {
                                if (obj instanceof JSONArray) {
                                    JSONArray jSONArray4 = (JSONArray) obj;
                                    int length = jSONArray4.length();
                                    ArrayList arrayList = new ArrayList(length);
                                    int i12 = 0;
                                    while (i12 < length) {
                                        try {
                                            Object obj2 = jSONArray4.get(i12);
                                            jSONArray2 = jSONArray3;
                                            try {
                                                if (obj2 instanceof String) {
                                                    arrayList.add((String) obj2);
                                                }
                                                i12++;
                                                jSONArray3 = jSONArray2;
                                            } catch (Exception unused) {
                                            }
                                        } catch (Exception unused2) {
                                            jSONArray2 = jSONArray3;
                                        }
                                    }
                                    jSONArray2 = jSONArray3;
                                    if (!arrayList.isEmpty()) {
                                        concurrentHashMap.put(next, arrayList);
                                    }
                                }
                                jSONArray3 = jSONArray2;
                            }
                            jSONArray2 = jSONArray3;
                            jSONArray3 = jSONArray2;
                        }
                        jSONArray = jSONArray3;
                        c11 = 0;
                        try {
                            if ("fast".equalsIgnoreCase(string)) {
                                if (jOptLong > 0) {
                                    f65889r = jOptLong;
                                }
                                if (jOptLong2 > 0) {
                                    f65890s = jOptLong2;
                                }
                                if (!concurrentHashMap.isEmpty()) {
                                    f65891t = concurrentHashMap;
                                }
                            } else if (Constants.NORMAL.equalsIgnoreCase(string)) {
                                if (jOptLong > 0) {
                                    f65886o = jOptLong;
                                }
                                if (jOptLong2 > 0) {
                                    f65887p = jOptLong2;
                                }
                                if (!concurrentHashMap.isEmpty()) {
                                    f65888q = concurrentHashMap;
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            Object[] objArr = new Object[1];
                            objArr[c11] = e;
                            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setRequestFastTimeoutWhiteURL] parse jsonObject failed", objArr);
                            return;
                        }
                    }
                }
                i11++;
                jSONArray3 = jSONArray;
            }
        } catch (Exception e12) {
            e = e12;
            c11 = 0;
        }
    }

    /* renamed from: v */
    public static boolean m70825v(URL url) {
        ConcurrentHashMap concurrentHashMap = f65895x;
        if (url != null && concurrentHashMap != null) {
            try {
                List list = (List) concurrentHashMap.get(url.getHost());
                if (list == null) {
                    return false;
                }
                if (list == f65872a) {
                    return true;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (url.getPath().startsWith((String) it.next())) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: v0 */
    public static void m70826v0(boolean z11) {
        f65865J = z11;
    }

    /* renamed from: w */
    public static boolean m70827w(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList = f65877f;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return false;
        }
        return f65877f.contains(str) || f65877f.contains("*");
    }

    /* renamed from: w0 */
    public static void m70828w0(boolean z11) {
        f65885n = z11;
        SpdyAgent.configSwitchValueByKey(2L, z11 ? 1 : 0, 0.0d, null);
    }

    /* renamed from: x */
    public static boolean m70829x(URL url, String str) {
        List list;
        if (url != null && str != null && !TextUtils.isEmpty(str)) {
            try {
                ConcurrentHashMap concurrentHashMap = "fast".equalsIgnoreCase(str) ? f65891t : Constants.NORMAL.equalsIgnoreCase(str) ? f65888q : null;
                if (concurrentHashMap == null || (list = (List) concurrentHashMap.get(url.getHost())) == null) {
                    return false;
                }
                if (list == f65872a) {
                    return true;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (url.getPath().startsWith((String) it.next())) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: x0 */
    public static void m70830x0(boolean z11) {
        f65873b = z11;
    }

    /* renamed from: y */
    public static boolean m70831y(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = f65876e) == null) {
            return false;
        }
        if (copyOnWriteArrayList.contains("*")) {
            return true;
        }
        return f65876e.contains(str);
    }

    /* renamed from: y0 */
    public static void m70832y0(long j11) {
        if (j11 > 20000) {
            j11 = 20000;
        }
        if (j11 > 0) {
            f65882k = j11;
        }
    }

    /* renamed from: z */
    public static boolean m70833z() {
        return f65868M;
    }

    /* renamed from: z0 */
    public static void m70834z0(boolean z11) {
        f65864I = z11;
    }
}
