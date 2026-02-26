package p182e9;

import android.text.TextUtils;
import org.json.JSONObject;
import p326j9.AbstractC17457g;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17471u;
import p326j9.C17475y;
import p773y8.C23156d;

/* renamed from: e9.h */
/* loaded from: classes4.dex */
public class C14193h {

    /* renamed from: g */
    public static C14193h f41949g = new C14193h();

    /* renamed from: a */
    public long f41950a = 0;

    /* renamed from: b */
    public String f41951b = "http://";

    /* renamed from: c */
    public String f41952c = "acs.m.taobao.com";

    /* renamed from: d */
    public String f41953d = "/gw/mtop.common.getTimestamp/*";

    /* renamed from: e */
    public String f41954e = "http://acs.m.taobao.com/gw/mtop.common.getTimestamp/*";

    /* renamed from: f */
    public boolean f41955f = false;

    /* renamed from: e9.h$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = C14193h.this.f41952c;
            String strM57091a = AbstractC17471u.m57091a(C23156d.m73331o().m73373k(), "time_adjust_host");
            if (!TextUtils.isEmpty(strM57091a)) {
                str = strM57091a;
            }
            String str2 = C14193h.this.f41951b + str + C14193h.this.f41953d;
            AbstractC17457g.a aVarM57038a = AbstractC17457g.m57038a(1, str2, null, false);
            AbstractC17461k.m57049f("TimeStampAdjustMgr", "url", str2, "response", aVarM57038a);
            if (aVarM57038a == null || aVarM57038a.f50503b == null) {
                return;
            }
            try {
                byte[] bArr = aVarM57038a.f50503b;
                JSONObject jSONObjectOptJSONObject = new JSONObject(new String(bArr, 0, bArr.length)).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("t");
                    if (TextUtils.isEmpty(strOptString)) {
                        return;
                    }
                    try {
                        C14193h.this.f41950a = Long.parseLong(strOptString) - jCurrentTimeMillis;
                        C14193h.this.f41955f = true;
                        AbstractC17461k.m57049f("TimeStampAdjustMgr", "t", strOptString, "now", Long.valueOf(jCurrentTimeMillis), "diff", Long.valueOf(C14193h.this.f41950a));
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: j */
    public static C14193h m50201j() {
        return f41949g;
    }

    /* renamed from: g */
    public boolean m50202g() {
        return this.f41955f;
    }

    /* renamed from: h */
    public long m50203h() {
        return System.currentTimeMillis() + this.f41950a;
    }

    /* renamed from: i */
    public long m50204i(String str) throws NumberFormatException {
        long jCurrentTimeMillis;
        try {
            jCurrentTimeMillis = Long.parseLong(str);
        } catch (Exception e11) {
            AbstractC17461k.m57049f("TimeStampAdjustMgr", e11);
            jCurrentTimeMillis = 0;
        }
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return jCurrentTimeMillis + this.f41950a;
    }

    /* renamed from: k */
    public void m50205k() {
        C17475y.m57107c().m57108d(null, new a(), 0L);
    }
}
