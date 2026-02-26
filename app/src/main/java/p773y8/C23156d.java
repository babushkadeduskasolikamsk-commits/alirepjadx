package p773y8;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.sync.C4244c;
import com.alibaba.analytics.core.sync.UploadMode;
import com.alibaba.openid.OpenDeviceId;
import com.alibaba.p065ut.abtest.internal.debug.DebugDO;
import com.p125uc.webview.export.extension.UCCore;
import com.p129ut.mini.UTAnalyticsDelegate;
import com.p129ut.mini.core.sign.IUTRequestAuthentication;
import com.taobao.orange.OrangeConfig;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import p037b9.C3330a;
import p037b9.C3332c;
import p151d9.C13991f;
import p182e9.AbstractC14187b;
import p182e9.C14193h;
import p212f9.AbstractC14458c;
import p244g9.C14784b;
import p244g9.C14791i;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17451b;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17471u;
import p326j9.AbstractC17472v;
import p326j9.AbstractC17476z;
import p326j9.C17475y;
import p413m9.AbstractC19057a;
import p489p9.C20107b;
import p808z8.AbstractC23354e;
import p808z8.AbstractC23357h;
import p808z8.C23350a;
import p808z8.C23351b;
import p808z8.C23353d;
import p808z8.C23355f;
import p808z8.C23360k;
import p808z8.C23362m;
import p808z8.C23363n;
import p808z8.C23364o;
import p808z8.C23365p;

/* renamed from: y8.d */
/* loaded from: classes4.dex */
public class C23156d {

    /* renamed from: H */
    public static final C23156d f68665H = new C23156d();

    /* renamed from: a */
    public String f68673a;

    /* renamed from: b */
    public Context f68674b = null;

    /* renamed from: c */
    public String f68675c = null;

    /* renamed from: d */
    public String f68676d = null;

    /* renamed from: e */
    public volatile IUTRequestAuthentication f68677e = null;

    /* renamed from: f */
    public String f68678f = null;

    /* renamed from: g */
    public String f68679g = null;

    /* renamed from: h */
    public String f68680h = null;

    /* renamed from: i */
    public String f68681i = null;

    /* renamed from: j */
    public String f68682j = null;

    /* renamed from: k */
    public String f68683k = null;

    /* renamed from: l */
    public boolean f68684l = false;

    /* renamed from: m */
    public String f68685m = null;

    /* renamed from: n */
    public Map f68686n = null;

    /* renamed from: o */
    public boolean f68687o = false;

    /* renamed from: p */
    public String f68688p = null;

    /* renamed from: q */
    public volatile boolean f68689q = false;

    /* renamed from: r */
    public C3330a f68690r = null;

    /* renamed from: s */
    public AbstractC23354e f68691s = null;

    /* renamed from: t */
    public volatile boolean f68692t = false;

    /* renamed from: u */
    public volatile String f68693u = null;

    /* renamed from: v */
    public volatile boolean f68694v = false;

    /* renamed from: w */
    public String f68695w = "";

    /* renamed from: x */
    public boolean f68696x = false;

    /* renamed from: y */
    public boolean f68697y = false;

    /* renamed from: z */
    public boolean f68698z = false;

    /* renamed from: A */
    public boolean f68666A = false;

    /* renamed from: B */
    public boolean f68667B = true;

    /* renamed from: C */
    public boolean f68668C = false;

    /* renamed from: D */
    public boolean f68669D = false;

    /* renamed from: E */
    public boolean f68670E = false;

    /* renamed from: F */
    public String f68671F = null;

    /* renamed from: G */
    public boolean f68672G = false;

    /* renamed from: y8.d$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC14187b.m50164b(C23156d.this.f68674b);
            } catch (Throwable unused) {
            }
            try {
                String oaid = OpenDeviceId.getOAID(C23156d.this.f68674b);
                if (TextUtils.isEmpty(oaid)) {
                    return;
                }
                C23156d.this.f68695w = oaid;
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: y8.d$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C23156d.this.m73372j0();
            C23156d.this.m73374k0();
        }
    }

    /* renamed from: K */
    public static boolean m73326K() {
        return true;
    }

    /* renamed from: o */
    public static C23156d m73331o() {
        return f68665H;
    }

    /* renamed from: A */
    public String m73332A() {
        return this.f68682j;
    }

    /* renamed from: B */
    public String m73333B() {
        return this.f68680h;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* renamed from: C */
    public synchronized void m73334C(Application application) {
        Context applicationContext = application.getApplicationContext();
        this.f68674b = applicationContext;
        if (applicationContext == null) {
            AbstractC17461k.m57063t("UTDC init failed", "context:null");
            return;
        }
        AbstractC17461k.m57056m(null, UCCore.LEGACY_EVENT_INIT, Boolean.valueOf(this.f68689q));
        if (this.f68689q) {
            AbstractC23357h.m73934a();
        } else {
            new Thread(new a()).start();
            try {
                C14784b.m51949b().m51951c();
            } catch (Throwable th2) {
                AbstractC17461k.m57051h(null, th2, new Object[0]);
            }
            try {
                C14791i.m51967a().m51968b();
            } catch (Throwable th3) {
                AbstractC17461k.m57051h(null, th3, new Object[0]);
            }
            m73382p();
            new C3332c(this.f68674b, "ut.db").m15083a();
            this.f68690r = new C3330a(this.f68674b, "ut.db");
            AbstractC14458c.m50918r(this.f68674b);
            if (OrangeConfig.class != 0) {
                this.f68691s = new C23362m();
            } else {
                this.f68691s = new C23360k();
            }
            this.f68691s.m73918g(C23364o.m73964e());
            this.f68691s.m73918g(C23365p.m73976d());
            this.f68691s.m73918g(new C23355f());
            this.f68691s.m73918g(C20107b.m64478h());
            this.f68691s.m73918g(C23363n.m73954g());
            try {
                this.f68691s.m73918g(C23353d.m73898h());
                C13991f.m49541b().m49545e();
                C23353d.m73898h().m73905k("sw_plugin", new C23351b());
                C23353d.m73898h().m73905k("audid", new C23350a());
            } catch (Throwable unused) {
            }
            this.f68691s.mo73923l();
            C14193h.m50201j().m50205k();
            AbstractC19057a.m61103c(application);
            UTAnalyticsDelegate.getInstance().initUT(application);
            m73335D();
            C4244c.m17898s().m17909v();
            C17475y.m57107c().m57110f(new b());
            this.f68689q = true;
        }
    }

    /* renamed from: D */
    public final void m73335D() {
        if (this.f68674b == null) {
            return;
        }
        AbstractC17461k.m57047d();
        SharedPreferences sharedPreferences = this.f68674b.getSharedPreferences("UTRealTimeDebug", 0);
        long j11 = sharedPreferences.getLong("debug_date", 0L);
        AbstractC17461k.m57049f("", "debugDate", Long.valueOf(j11));
        if (System.currentTimeMillis() - j11 <= 14400000) {
            HashMap map = new HashMap();
            map.put("debug_api_url", sharedPreferences.getString("debug_api_url", ""));
            map.put(DebugDO.COLUMN_DEBUG_KEY, sharedPreferences.getString(DebugDO.COLUMN_DEBUG_KEY, ""));
            m73383p0(map);
        }
    }

    /* renamed from: E */
    public synchronized boolean m73336E() {
        return this.f68696x;
    }

    /* renamed from: F */
    public boolean m73337F() {
        return this.f68694v;
    }

    /* renamed from: G */
    public boolean m73338G() {
        if (this.f68670E) {
            return this.f68669D;
        }
        Context contextM73373k = m73373k();
        if (contextM73373k == null) {
            return false;
        }
        if ("1".equalsIgnoreCase(AbstractC17449a.m56994f(contextM73373k, "package_type"))) {
            this.f68669D = true;
            this.f68670E = true;
        }
        return this.f68669D;
    }

    /* renamed from: H */
    public boolean m73339H() {
        return this.f68666A;
    }

    /* renamed from: I */
    public synchronized boolean m73340I() {
        return this.f68697y;
    }

    /* renamed from: J */
    public boolean m73341J() {
        return this.f68689q;
    }

    /* renamed from: L */
    public synchronized boolean m73342L() {
        return this.f68684l;
    }

    /* renamed from: M */
    public synchronized boolean m73343M() {
        return this.f68698z;
    }

    /* renamed from: N */
    public boolean m73344N() {
        return this.f68667B;
    }

    /* renamed from: O */
    public synchronized void m73345O() {
        this.f68684l = false;
    }

    /* renamed from: P */
    public synchronized void m73346P(boolean z11) {
        this.f68696x = z11;
    }

    /* renamed from: Q */
    public void m73347Q(String str) {
        this.f68679g = str;
    }

    /* renamed from: R */
    public void m73348R(String str) {
        AbstractC17461k.m57049f(null, str, str);
        this.f68678f = str;
    }

    /* renamed from: S */
    public void m73349S(boolean z11) {
        AbstractC17461k.m57060q(z11);
    }

    /* renamed from: T */
    public synchronized void m73350T(String str) {
        this.f68685m = str;
    }

    /* renamed from: U */
    public synchronized void m73351U() {
        this.f68687o = true;
        AbstractC19057a.f55508a = true;
    }

    /* renamed from: V */
    public void m73352V(boolean z11) {
        this.f68666A = z11;
    }

    /* renamed from: W */
    public synchronized void m73353W(boolean z11) {
        this.f68697y = z11;
    }

    /* renamed from: X */
    public final void m73354X(String str) {
        this.f68673a = str;
    }

    /* renamed from: Y */
    public synchronized void m73355Y() {
        this.f68684l = true;
    }

    /* renamed from: Z */
    public synchronized void m73356Z(boolean z11) {
        this.f68698z = z11;
    }

    /* renamed from: a0 */
    public void m73357a0(IUTRequestAuthentication iUTRequestAuthentication) {
        this.f68677e = iUTRequestAuthentication;
        if (iUTRequestAuthentication != null) {
            this.f68675c = iUTRequestAuthentication.getAppkey();
        }
    }

    /* renamed from: b0 */
    public synchronized void m73358b0(Map map) {
        this.f68686n = map;
    }

    /* renamed from: c0 */
    public void m73359c0(String str) {
        this.f68693u = str;
    }

    /* renamed from: d0 */
    public final void m73360d0(String str) {
        this.f68682j = str;
        if (AbstractC17472v.m57098f(str)) {
            return;
        }
        this.f68683k = str;
    }

    /* renamed from: e */
    public final boolean m73361e() {
        try {
            return this.f68674b.checkPermission("android.permission.WRITE_SETTINGS", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: e0 */
    public final void m73362e0(String str) {
        this.f68680h = str;
        if (AbstractC17472v.m57098f(str)) {
            return;
        }
        this.f68681i = str;
    }

    /* renamed from: f */
    public final boolean m73363f() {
        try {
            return this.f68674b.checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: f0 */
    public final void m73364f0(String str) {
        Context context = this.f68674b;
        if (context != null) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
                if (TextUtils.isEmpty(str)) {
                    editorEdit.putString("_openid", null);
                } else {
                    editorEdit.putString("_openid", new String(AbstractC17451b.m57000c(str.getBytes(Constants.ENCODING), 2)));
                }
                editorEdit.commit();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    public String m73365g() {
        Map mapM57112b;
        if (TextUtils.isEmpty(this.f68679g) && (mapM57112b = AbstractC17476z.m57112b(m73373k())) != null) {
            this.f68679g = (String) mapM57112b.get(LogField.APPVERSION);
        }
        return this.f68679g;
    }

    /* renamed from: g0 */
    public final void m73366g0(Map map) {
        if (this.f68674b == null) {
            return;
        }
        AbstractC17461k.m57048e("", map);
        SharedPreferences.Editor editorEdit = this.f68674b.getSharedPreferences("UTRealTimeDebug", 0).edit();
        if (map == null || !map.containsKey("debug_store")) {
            editorEdit.putLong("debug_date", 0L);
        } else {
            editorEdit.putString("debug_api_url", (String) map.get("debug_api_url"));
            editorEdit.putString(DebugDO.COLUMN_DEBUG_KEY, (String) map.get(DebugDO.COLUMN_DEBUG_KEY));
            editorEdit.putLong("debug_date", System.currentTimeMillis());
        }
        editorEdit.commit();
    }

    /* renamed from: h */
    public String m73367h() {
        return this.f68675c;
    }

    /* renamed from: h0 */
    public final void m73368h0(String str) {
        Context context;
        if (AbstractC17472v.m57098f(str) || (context = this.f68674b) == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
            editorEdit.putString("_luid", new String(AbstractC17451b.m57000c(str.getBytes(Constants.ENCODING), 2)));
            editorEdit.commit();
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public String m73369i() {
        if (TextUtils.isEmpty(this.f68678f)) {
            String strM57091a = AbstractC17471u.m57091a(m73373k(), "channel");
            if (!TextUtils.isEmpty(strM57091a)) {
                return strM57091a;
            }
        }
        return this.f68678f;
    }

    /* renamed from: i0 */
    public final void m73370i0(String str) {
        Context context;
        if (AbstractC17472v.m57098f(str) || (context = this.f68674b) == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
            editorEdit.putString("_lun", new String(AbstractC17451b.m57000c(str.getBytes(Constants.ENCODING), 2)));
            editorEdit.commit();
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: j */
    public AbstractC23354e m73371j() {
        return this.f68691s;
    }

    /* renamed from: j0 */
    public final void m73372j0() {
        try {
            Map mapM56993e = AbstractC17449a.m56993e(this.f68674b);
            if (mapM56993e == null || mapM56993e.size() <= 0) {
                return;
            }
            HashMap map = new HashMap();
            map.put(LogField.EVENTID.toString(), "1021");
            map.putAll(mapM56993e);
            UTAnalyticsDelegate.getInstance().transferLog(map);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: k */
    public Context m73373k() {
        return this.f68674b;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m73374k0() {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p773y8.C23156d.m73374k0():void");
    }

    /* renamed from: l */
    public C3330a m73375l() {
        return this.f68690r;
    }

    /* renamed from: l0 */
    public void m73376l0() {
        this.f68692t = true;
    }

    /* renamed from: m */
    public synchronized String m73377m() {
        return this.f68685m;
    }

    /* renamed from: m0 */
    public void m73378m0() {
        m73345O();
        m73350T(null);
        C4244c.m17898s().m17908u(UploadMode.INTERVAL);
        m73366g0(null);
        this.f68694v = false;
    }

    /* renamed from: n */
    public synchronized boolean m73379n() {
        return this.f68687o;
    }

    /* renamed from: n0 */
    public void m73380n0() {
        this.f68667B = false;
    }

    /* renamed from: o0 */
    public void m73381o0() {
        m73349S(true);
    }

    /* renamed from: p */
    public final void m73382p() {
        SharedPreferences sharedPreferences = this.f68674b.getSharedPreferences("UTCommon", 0);
        String string = sharedPreferences.getString("_lun", "");
        if (!AbstractC17472v.m57098f(string)) {
            try {
                this.f68681i = new String(AbstractC17451b.m56998a(string.getBytes(), 2), Constants.ENCODING);
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
        String string2 = sharedPreferences.getString("_luid", "");
        if (!AbstractC17472v.m57098f(string2)) {
            try {
                this.f68683k = new String(AbstractC17451b.m56998a(string2.getBytes(), 2), Constants.ENCODING);
            } catch (UnsupportedEncodingException e12) {
                e12.printStackTrace();
            }
        }
        String string3 = sharedPreferences.getString("_openid", "");
        if (AbstractC17472v.m57098f(string3)) {
            return;
        }
        try {
            this.f68673a = new String(AbstractC17451b.m56998a(string3.getBytes(), 2), Constants.ENCODING);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: p0 */
    public void m73383p0(Map map) {
        AbstractC17461k.m57047d();
        if ("0".equalsIgnoreCase(C23353d.m73898h().m73902g("real_time_debug"))) {
            AbstractC17461k.m57063t("Variables", "Server Config turn off RealTimeDebug Mode!");
            return;
        }
        if (map != null && map.containsKey("debug_api_url") && map.containsKey(DebugDO.COLUMN_DEBUG_KEY)) {
            String str = (String) map.get("debug_api_url");
            String str2 = (String) map.get(DebugDO.COLUMN_DEBUG_KEY);
            if (!AbstractC17472v.m57098f(str) && !AbstractC17472v.m57098f(str2)) {
                m73355Y();
                m73350T(str2);
            }
            if (map.containsKey("debug_sampling_option")) {
                m73351U();
            }
            m73349S(true);
            C4244c.m17898s().m17908u(UploadMode.REALTIME);
        }
        m73366g0(map);
    }

    /* renamed from: q */
    public String m73384q() {
        return this.f68681i;
    }

    /* renamed from: q0 */
    public void m73385q0() {
        this.f68667B = true;
    }

    /* renamed from: r */
    public String m73386r() {
        return this.f68683k;
    }

    /* renamed from: r0 */
    public void m73387r0(String str, String str2, String str3) {
        m73362e0(str);
        m73389s0(str2, str3);
        m73370i0(str);
    }

    /* renamed from: s */
    public String m73388s() {
        return this.f68695w;
    }

    /* renamed from: s0 */
    public final void m73389s0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            m73360d0(null);
            m73354X(null);
        } else {
            if (TextUtils.isEmpty(str2) && str.equals(this.f68682j)) {
                return;
            }
            m73360d0(str);
            m73354X(str2);
            m73368h0(str);
            m73364f0(str2);
        }
    }

    /* renamed from: t */
    public String m73390t() {
        return this.f68673a;
    }

    /* renamed from: u */
    public String m73391u() {
        if (this.f68672G) {
            return this.f68671F;
        }
        Context contextM73373k = m73373k();
        if (contextM73373k == null) {
            return null;
        }
        String strM56994f = AbstractC17449a.m56994f(contextM73373k, "build_id");
        this.f68671F = strM56994f;
        this.f68672G = true;
        return strM56994f;
    }

    /* renamed from: v */
    public IUTRequestAuthentication m73392v() {
        return this.f68677e;
    }

    /* renamed from: w */
    public String m73393w() {
        return this.f68676d;
    }

    /* renamed from: x */
    public synchronized Map m73394x() {
        return this.f68686n;
    }

    /* renamed from: y */
    public String m73395y() {
        return this.f68693u;
    }

    /* renamed from: z */
    public String m73396z() {
        if (this.f68693u == null) {
            return null;
        }
        return "" + this.f68693u.hashCode();
    }
}
