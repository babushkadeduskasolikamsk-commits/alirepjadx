package mtopsdk.common.util;

import android.content.Context;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.TBSdkLog;
import ya0.AbstractC23171c;

/* renamed from: mtopsdk.common.util.d */
/* loaded from: classes3.dex */
public class C19214d {

    /* renamed from: V */
    public static C19214d f56058V;

    /* renamed from: W */
    public static Map f56059W;

    /* renamed from: a */
    public Map f56081a = null;

    /* renamed from: b */
    public boolean f56082b = true;

    /* renamed from: c */
    public boolean f56083c = false;

    /* renamed from: d */
    public long f56084d = 24;

    /* renamed from: e */
    public boolean f56085e = true;

    /* renamed from: f */
    public boolean f56086f = true;

    /* renamed from: g */
    public boolean f56087g = true;

    /* renamed from: h */
    public boolean f56088h = true;

    /* renamed from: i */
    public boolean f56089i = false;

    /* renamed from: j */
    public boolean f56090j = false;

    /* renamed from: k */
    public boolean f56091k = true;

    /* renamed from: l */
    public long f56092l = 10;

    /* renamed from: m */
    public String f56093m = "";

    /* renamed from: n */
    public String f56094n = "";

    /* renamed from: o */
    public String f56095o = "";

    /* renamed from: p */
    public String f56096p = "";

    /* renamed from: q */
    public boolean f56097q = true;

    /* renamed from: r */
    public String f56098r = "";

    /* renamed from: s */
    public String f56099s = "";

    /* renamed from: t */
    public String f56100t = "";

    /* renamed from: u */
    public long f56101u = 8192;

    /* renamed from: v */
    public int f56102v = 1024;

    /* renamed from: w */
    public String f56103w = "";

    /* renamed from: x */
    public String f56104x = "";

    /* renamed from: y */
    public long f56105y = 20;

    /* renamed from: z */
    public int f56106z = 6;

    /* renamed from: A */
    public boolean f56060A = false;

    /* renamed from: B */
    public int f56061B = -1;

    /* renamed from: C */
    public int f56062C = -1;

    /* renamed from: D */
    public boolean f56063D = true;

    /* renamed from: E */
    public boolean f56064E = true;

    /* renamed from: F */
    public boolean f56065F = true;

    /* renamed from: G */
    public boolean f56066G = false;

    /* renamed from: H */
    public boolean f56067H = true;

    /* renamed from: I */
    public boolean f56068I = true;

    /* renamed from: J */
    public boolean f56069J = true;

    /* renamed from: K */
    public final Set f56070K = new HashSet();

    /* renamed from: L */
    public final Set f56071L = new HashSet();

    /* renamed from: M */
    public boolean f56072M = true;

    /* renamed from: N */
    public boolean f56073N = false;

    /* renamed from: O */
    public boolean f56074O = true;

    /* renamed from: P */
    public boolean f56075P = false;

    /* renamed from: Q */
    public boolean f56076Q = false;

    /* renamed from: R */
    public boolean f56077R = true;

    /* renamed from: S */
    public String f56078S = "";

    /* renamed from: T */
    public String f56079T = "";

    /* renamed from: U */
    public boolean f56080U = true;

    static {
        HashMap map = new HashMap();
        f56059W = map;
        map.put("2G", 32768);
        f56059W.put("3G", 65536);
        f56059W.put("4G", 524288);
        f56059W.put("WIFI", 524288);
        f56059W.put("UNKONWN", 131072);
        f56059W.put("NET_NO", 131072);
    }

    /* renamed from: a */
    public static C19214d m61582a() {
        if (f56058V == null) {
            synchronized (C19214d.class) {
                try {
                    if (f56058V == null) {
                        f56058V = new C19214d();
                    }
                } finally {
                }
            }
        }
        return f56058V;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x027a A[Catch: all -> 0x0337, TryCatch #2 {all -> 0x0337, blocks: (B:59:0x026a, B:61:0x027a, B:62:0x0280, B:64:0x0290, B:65:0x0296, B:67:0x02a6, B:68:0x02ac, B:70:0x02e4), top: B:80:0x026a }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0290 A[Catch: all -> 0x0337, TryCatch #2 {all -> 0x0337, blocks: (B:59:0x026a, B:61:0x027a, B:62:0x0280, B:64:0x0290, B:65:0x0296, B:67:0x02a6, B:68:0x02ac, B:70:0x02e4), top: B:80:0x026a }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a6 A[Catch: all -> 0x0337, TryCatch #2 {all -> 0x0337, blocks: (B:59:0x026a, B:61:0x027a, B:62:0x0280, B:64:0x0290, B:65:0x0296, B:67:0x02a6, B:68:0x02ac, B:70:0x02e4), top: B:80:0x026a }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02e4 A[Catch: all -> 0x0337, TRY_LEAVE, TryCatch #2 {all -> 0x0337, blocks: (B:59:0x026a, B:61:0x027a, B:62:0x0280, B:64:0x0290, B:65:0x0296, B:67:0x02a6, B:68:0x02ac, B:70:0x02e4), top: B:80:0x026a }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m61583b(android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 853
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mtopsdk.common.util.C19214d.m61583b(android.content.Context):void");
    }

    /* renamed from: c */
    public void m61584c(Context context) {
        String strM61566a = C19212b.m61565b().m61566a(context, "MtopConfigStore", "", "isWidgetUseLocalData");
        if (AbstractC23171c.m73458e(strM61566a)) {
            this.f56076Q = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strM61566a);
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.RemoteConfig", "[isWidgetUseLocalData]remote isWidgetUseLocalDataStr=" + strM61566a + ",isWidgetUseLocalData=" + this.f56076Q);
            }
        }
    }
}
