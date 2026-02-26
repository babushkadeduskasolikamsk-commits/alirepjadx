package nb0;

import android.content.Context;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.C19214d;
import mtopsdk.common.util.TBSdkLog;
import p315j$.util.concurrent.ConcurrentHashMap;
import ya0.AbstractC23171c;
import ya0.C23170b;

/* renamed from: nb0.d */
/* loaded from: classes3.dex */
public class C19421d {

    /* renamed from: m */
    public static final C19421d f57005m = new C19421d();

    /* renamed from: n */
    public static final C19214d f57006n = C19214d.m61582a();

    /* renamed from: o */
    public static final C23170b f57007o = C23170b.m73453a();

    /* renamed from: p */
    public static volatile Map f57008p = new ConcurrentHashMap(8);

    /* renamed from: q */
    public static final Map f57009q;

    /* renamed from: r */
    public static final HashSet f57010r;

    /* renamed from: a */
    public volatile Set f57011a = null;

    /* renamed from: b */
    public volatile Set f57012b = null;

    /* renamed from: c */
    public volatile Set f57013c = null;

    /* renamed from: d */
    public volatile Set f57014d = null;

    /* renamed from: e */
    public volatile Set f57015e = null;

    /* renamed from: f */
    public volatile Set f57016f = null;

    /* renamed from: g */
    public boolean f57017g = false;

    /* renamed from: h */
    public boolean f57018h = false;

    /* renamed from: i */
    public volatile Set f57019i = null;

    /* renamed from: j */
    public boolean f57020j = false;

    /* renamed from: k */
    public boolean f57021k = false;

    /* renamed from: l */
    public volatile Set f57022l = null;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(8);
        f57009q = concurrentHashMap;
        HashSet hashSet = new HashSet(8);
        f57010r = hashSet;
        concurrentHashMap.put("NETWORK_ERROR_MAPPING", "网络竟然崩溃了");
        concurrentHashMap.put("FLOW_LIMIT_ERROR_MAPPING", "前方拥挤，亲稍等再试试");
        concurrentHashMap.put("SERVICE_ERROR_MAPPING", "服务竟然出错了");
        hashSet.add("FAIL_SYS_ACCESS_TOKEN_EXPIRED");
        hashSet.add("FAIL_SYS_ILLEGAL_ACCESS_TOKEN");
    }

    /* renamed from: o */
    public static C19421d m62241o() {
        return f57005m;
    }

    /* renamed from: A */
    public boolean m62242A() {
        return this.f57018h;
    }

    /* renamed from: B */
    public boolean m62243B() {
        return f57006n.f56088h;
    }

    /* renamed from: C */
    public boolean m62244C() {
        return f57007o.f68782a && f57006n.f56082b;
    }

    /* renamed from: D */
    public boolean m62245D() {
        return f57007o.f68786e && f57006n.f56087g;
    }

    /* renamed from: E */
    public boolean m62246E() {
        return f57007o.f68784c && f57006n.f56085e;
    }

    /* renamed from: F */
    public boolean m62247F() {
        return f57007o.f68787f && f57006n.f56089i;
    }

    /* renamed from: G */
    public boolean m62248G() {
        return f57006n.f56076Q;
    }

    /* renamed from: H */
    public boolean m62249H() {
        return f57006n.f56068I;
    }

    /* renamed from: a */
    public boolean m62250a() {
        return f57006n.f56065F;
    }

    /* renamed from: b */
    public boolean m62251b() {
        return f57006n.f56069J;
    }

    /* renamed from: c */
    public boolean m62252c() {
        return f57006n.f56066G;
    }

    /* renamed from: d */
    public boolean m62253d() {
        return f57006n.f56067H;
    }

    /* renamed from: e */
    public boolean m62254e() {
        return f57006n.f56075P;
    }

    /* renamed from: f */
    public boolean m62255f() {
        return f57006n.f56077R;
    }

    /* renamed from: g */
    public boolean m62256g() {
        return f57006n.f56074O;
    }

    /* renamed from: h */
    public boolean m62257h() {
        return f57006n.f56073N;
    }

    /* renamed from: i */
    public boolean m62258i() {
        return f57006n.f56064E;
    }

    /* renamed from: j */
    public long m62259j() {
        return f57006n.f56092l;
    }

    /* renamed from: k */
    public long m62260k() {
        return f57006n.f56105y;
    }

    /* renamed from: l */
    public long m62261l() {
        return f57006n.f56084d;
    }

    /* renamed from: m */
    public int m62262m() {
        return f57006n.f56102v;
    }

    /* renamed from: n */
    public long m62263n(String str) {
        if (!AbstractC23171c.m73456c(str)) {
            String str2 = (String) f57008p.get(str);
            if (!AbstractC23171c.m73456c(str2)) {
                try {
                    return Long.parseLong(str2);
                } catch (Exception e11) {
                    TBSdkLog.m61546d("mtopsdk.SwitchConfig", "[getIndividualApiLockInterval]parse individual apiLock interval error.apiKey=" + str + " ---" + e11.toString());
                    return 0L;
                }
            }
        }
        return 0L;
    }

    /* renamed from: p */
    public boolean m62264p() {
        return f57006n.f56063D;
    }

    /* renamed from: q */
    public long m62265q() {
        return f57006n.f56101u;
    }

    /* renamed from: r */
    public int m62266r() {
        return f57006n.f56106z;
    }

    /* renamed from: s */
    public final void m62267s(Context context) {
        try {
            Class<?> cls = Class.forName("com.taobao.android.ab.api.ABGlobal");
            Method method = cls.getMethod("isFeatureOpened", Context.class, String.class);
            this.f57017g = ((Boolean) method.invoke(cls, context, "mtop_ignorePrefetch")).booleanValue();
            this.f57018h = ((Boolean) method.invoke(cls, context, "mtop_sign_degraded")).booleanValue();
            this.f57020j = ((Boolean) method.invoke(cls, context, "mtop_js_bridge_timeout")).booleanValue();
            this.f57021k = ((Boolean) method.invoke(cls, context, "mtop_cancel_conn_read_timeout")).booleanValue();
            TBSdkLog.m61546d("mtopsdk.SwitchConfig", "[initABGlobal]enablePrefetchIgnore = " + this.f57017g + ", enableSignDegraded = " + this.f57018h + ", enableJsBridgeTimeout = " + this.f57020j + ", cancelDefaultConnTimeout = " + this.f57021k);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: t */
    public void m62268t(Context context) {
        m62267s(context);
    }

    /* renamed from: u */
    public boolean m62269u() {
        return f57006n.f56080U;
    }

    /* renamed from: v */
    public boolean m62270v() {
        return f57007o.f68783b && f57006n.f56083c;
    }

    /* renamed from: w */
    public boolean m62271w() {
        return this.f57021k;
    }

    /* renamed from: x */
    public boolean m62272x() {
        return this.f57020j;
    }

    /* renamed from: y */
    public boolean m62273y() {
        return f57006n.f56097q;
    }

    /* renamed from: z */
    public boolean m62274z() {
        return this.f57017g;
    }
}
