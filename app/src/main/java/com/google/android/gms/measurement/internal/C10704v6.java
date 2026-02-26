package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.collection.C1377a;
import androidx.collection.C1401o;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.google.android.gms.internal.measurement.C9222ab;
import com.google.android.gms.internal.measurement.C9233b5;
import com.google.android.gms.internal.measurement.C9250c5;
import com.google.android.gms.internal.measurement.C9263d1;
import com.google.android.gms.internal.measurement.C9384k4;
import com.google.android.gms.internal.measurement.C9385k5;
import com.google.android.gms.internal.measurement.C9418m4;
import com.google.android.gms.internal.measurement.C9446nf;
import com.google.android.gms.internal.measurement.C9463of;
import com.google.android.gms.internal.measurement.C9489q7;
import com.google.android.gms.internal.measurement.C9537t4;
import com.google.android.gms.internal.measurement.C9540t7;
import com.google.android.gms.internal.measurement.C9586w4;
import com.google.android.gms.internal.measurement.C9618y4;
import com.google.android.gms.internal.measurement.C9634z4;
import com.google.android.gms.internal.measurement.InterfaceC9628ye;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzmq;
import d00.AbstractC13910m;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import org.android.agoo.common.Config;

/* renamed from: com.google.android.gms.measurement.internal.v6 */
/* loaded from: classes5.dex */
public final class C10704v6 extends AbstractC10647rd implements InterfaceC10505j {

    /* renamed from: d */
    public final Map f32235d;

    /* renamed from: e */
    public final Map f32236e;

    /* renamed from: f */
    public final Map f32237f;

    /* renamed from: g */
    public final Map f32238g;

    /* renamed from: h */
    public final Map f32239h;

    /* renamed from: i */
    public final Map f32240i;

    /* renamed from: j */
    public final C1401o f32241j;

    /* renamed from: k */
    public final InterfaceC9628ye f32242k;

    /* renamed from: l */
    public final Map f32243l;

    /* renamed from: m */
    public final Map f32244m;

    /* renamed from: n */
    public final Map f32245n;

    public C10704v6(C10472ge c10472ge) {
        super(c10472ge);
        this.f32235d = new C1377a();
        this.f32236e = new C1377a();
        this.f32237f = new C1377a();
        this.f32238g = new C1377a();
        this.f32239h = new C1377a();
        this.f32243l = new C1377a();
        this.f32244m = new C1377a();
        this.f32245n = new C1377a();
        this.f32240i = new C1377a();
        this.f32241j = new C10592o6(this, 20);
        this.f32242k = new C10608p6(this);
    }

    /* renamed from: u */
    public static final Map m37601u(C9250c5 c9250c5) {
        C1377a c1377a = new C1377a();
        if (c9250c5 != null) {
            for (C9385k5 c9385k5 : c9250c5.m34811G()) {
                c1377a.put(c9385k5.m35082C(), c9385k5.m35083D());
            }
        }
        return c1377a;
    }

    /* renamed from: v */
    public static final zzjj m37602v(int i11) {
        int i12 = i11 - 1;
        if (i12 == 1) {
            return zzjj.AD_STORAGE;
        }
        if (i12 == 2) {
            return zzjj.ANALYTICS_STORAGE;
        }
        if (i12 == 3) {
            return zzjj.AD_USER_DATA;
        }
        if (i12 != 4) {
            return null;
        }
        return zzjj.AD_PERSONALIZATION;
    }

    /* renamed from: A */
    public final void m37603A(String str) {
        mo36698h();
        this.f32244m.put(str, null);
    }

    /* renamed from: B */
    public final void m37604B(String str) {
        mo36698h();
        this.f32239h.remove(str);
    }

    /* renamed from: C */
    public final boolean m37605C(String str, byte[] bArr, String str2, String str3) {
        m37471j();
        mo36698h();
        AbstractC13910m.m49329f(str);
        C9233b5 c9233b5 = (C9233b5) m37630t(str, bArr).m35342p();
        m37628r(str, c9233b5);
        m37629s(str, (C9250c5) c9233b5.m35209r());
        this.f32239h.put(str, (C9250c5) c9233b5.m35209r());
        this.f32243l.put(str, c9233b5.m34757C());
        this.f32244m.put(str, str2);
        this.f32245n.put(str, str3);
        this.f32235d.put(str, m37601u((C9250c5) c9233b5.m35209r()));
        this.f31991b.m36984F0().m37529c0(str, new ArrayList(c9233b5.m34761y()));
        try {
            c9233b5.m34762z();
            bArr = ((C9250c5) c9233b5.m35209r()).m35036b();
        } catch (RuntimeException e11) {
            this.f31753a.mo36887a().m37583r().m37558c("Unable to serialize reduced-size config. Storing full config instead. appId", C10687u5.m37575x(str), e11);
        }
        C10649s c10649sM36984F0 = this.f31991b.m36984F0();
        AbstractC13910m.m49329f(str);
        c10649sM36984F0.mo36698h();
        c10649sM36984F0.m37471j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (c10649sM36984F0.m37549w0().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                c10649sM36984F0.f31753a.mo36887a().m37580o().m37557b("Failed to update remote config (got 0). appId", C10687u5.m37575x(str));
            }
        } catch (SQLiteException e12) {
            c10649sM36984F0.f31753a.mo36887a().m37580o().m37558c("Error storing remote config. appId", C10687u5.m37575x(str), e12);
        }
        c9233b5.m34755A();
        this.f32239h.put(str, (C9250c5) c9233b5.m35209r());
        return true;
    }

    /* renamed from: D */
    public final boolean m37606D(String str, String str2) {
        Boolean bool;
        mo36698h();
        m37627q(str);
        if (m37610H(str) && C10616pe.m37396N(str2)) {
            return true;
        }
        if (m37611I(str) && C10616pe.m37403r0(str2)) {
            return true;
        }
        Map map = (Map) this.f32237f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: E */
    public final boolean m37607E(String str, String str2) {
        Boolean bool;
        mo36698h();
        m37627q(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f32238g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: F */
    public final Set m37608F(String str) {
        mo36698h();
        m37627q(str);
        return (Set) this.f32236e.get(str);
    }

    /* renamed from: G */
    public final int m37609G(String str, String str2) {
        Integer num;
        mo36698h();
        m37627q(str);
        Map map = (Map) this.f32240i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    /* renamed from: H */
    public final boolean m37610H(String str) {
        return "1".equals(mo37066f(str, "measurement.upload.blacklist_internal"));
    }

    /* renamed from: I */
    public final boolean m37611I(String str) {
        return "1".equals(mo37066f(str, "measurement.upload.blacklist_public"));
    }

    /* renamed from: J */
    public final boolean m37612J(String str) {
        mo36698h();
        m37627q(str);
        Map map = this.f32236e;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains("device_model") || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    /* renamed from: K */
    public final boolean m37613K(String str) {
        mo36698h();
        m37627q(str);
        Map map = this.f32236e;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains(CommonUrlParts.OS_VERSION) || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    /* renamed from: L */
    public final boolean m37614L(String str) {
        mo36698h();
        m37627q(str);
        Map map = this.f32236e;
        return map.get(str) != null && ((Set) map.get(str)).contains(InsAccessToken.USER_ID);
    }

    /* renamed from: M */
    public final boolean m37615M(String str) {
        mo36698h();
        m37627q(str);
        Map map = this.f32236e;
        return map.get(str) != null && ((Set) map.get(str)).contains("google_signals");
    }

    /* renamed from: N */
    public final boolean m37616N(String str) {
        mo36698h();
        m37627q(str);
        Map map = this.f32236e;
        return map.get(str) != null && ((Set) map.get(str)).contains("app_instance_id");
    }

    /* renamed from: O */
    public final boolean m37617O(String str) {
        mo36698h();
        m37627q(str);
        Map map = this.f32236e;
        return map.get(str) != null && ((Set) map.get(str)).contains("enhanced_user_id");
    }

    /* renamed from: P */
    public final boolean m37618P(String str, zzjj zzjjVar) {
        mo36698h();
        m37627q(str);
        C9586w4 c9586w4M37620R = m37620R(str);
        if (c9586w4M37620R == null) {
            return false;
        }
        Iterator it = c9586w4M37620R.m35926C().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C9384k4 c9384k4 = (C9384k4) it.next();
            if (zzjjVar == m37602v(c9384k4.m35078D())) {
                if (c9384k4.m35079E() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: Q */
    public final zzjj m37619Q(String str, zzjj zzjjVar) {
        mo36698h();
        m37627q(str);
        C9586w4 c9586w4M37620R = m37620R(str);
        if (c9586w4M37620R == null) {
            return null;
        }
        for (C9418m4 c9418m4 : c9586w4M37620R.m35927D()) {
            if (zzjjVar == m37602v(c9418m4.m35154D())) {
                return m37602v(c9418m4.m35155E());
            }
        }
        return null;
    }

    /* renamed from: R */
    public final C9586w4 m37620R(String str) {
        mo36698h();
        m37627q(str);
        C9250c5 c9250c5M37631w = m37631w(str);
        if (c9250c5M37631w == null || !c9250c5M37631w.m34819O()) {
            return null;
        }
        return c9250c5M37631w.m34820P();
    }

    /* renamed from: S */
    public final boolean m37621S(String str) {
        mo36698h();
        m37627q(str);
        C9586w4 c9586w4M37620R = m37620R(str);
        return c9586w4M37620R == null || !c9586w4M37620R.m35929F() || c9586w4M37620R.m35930G();
    }

    /* renamed from: T */
    public final SortedSet m37622T(String str) {
        mo36698h();
        m37627q(str);
        TreeSet treeSet = new TreeSet();
        C9586w4 c9586w4M37620R = m37620R(str);
        if (c9586w4M37620R != null) {
            Iterator it = c9586w4M37620R.m35928E().iterator();
            while (it.hasNext()) {
                treeSet.add(((C9537t4) it.next()).m35599C());
            }
        }
        return treeSet;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10505j
    /* renamed from: f */
    public final String mo37066f(String str, String str2) {
        mo36698h();
        m37627q(str);
        Map map = (Map) this.f32235d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10647rd
    /* renamed from: l */
    public final boolean mo36860l() {
        return false;
    }

    /* renamed from: m */
    public final zzjh m37623m(String str, zzjj zzjjVar) {
        mo36698h();
        m37627q(str);
        C9586w4 c9586w4M37620R = m37620R(str);
        if (c9586w4M37620R == null) {
            return zzjh.UNINITIALIZED;
        }
        for (C9384k4 c9384k4 : c9586w4M37620R.m35931H()) {
            if (m37602v(c9384k4.m35078D()) == zzjjVar) {
                int iM35079E = c9384k4.m35079E() - 1;
                return iM35079E != 1 ? iM35079E != 2 ? zzjh.UNINITIALIZED : zzjh.DENIED : zzjh.GRANTED;
            }
        }
        return zzjh.UNINITIALIZED;
    }

    /* renamed from: n */
    public final boolean m37624n(String str) {
        mo36698h();
        m37627q(str);
        C9586w4 c9586w4M37620R = m37620R(str);
        if (c9586w4M37620R == null) {
            return false;
        }
        for (C9384k4 c9384k4 : c9586w4M37620R.m35926C()) {
            if (c9384k4.m35078D() == 3 && c9384k4.m35080F() == 3) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o */
    public final /* synthetic */ C9263d1 m37625o(String str) {
        m37471j();
        AbstractC13910m.m49329f(str);
        C10569n c10569nM37516P0 = this.f31991b.m36984F0().m37516P0(str);
        if (c10569nM37516P0 == null) {
            return null;
        }
        this.f31753a.mo36887a().m37588w().m37557b("Populate EES config from database on cache miss. appId", str);
        m37629s(str, m37630t(str, c10569nM37516P0.f31945a));
        return (C9263d1) this.f32241j.snapshot().get(str);
    }

    /* renamed from: p */
    public final /* synthetic */ Map m37626p() {
        return this.f32235d;
    }

    /* renamed from: q */
    public final void m37627q(String str) {
        m37471j();
        mo36698h();
        AbstractC13910m.m49329f(str);
        Map map = this.f32239h;
        if (map.get(str) == null) {
            C10569n c10569nM37516P0 = this.f31991b.m36984F0().m37516P0(str);
            if (c10569nM37516P0 != null) {
                C9233b5 c9233b5 = (C9233b5) m37630t(str, c10569nM37516P0.f31945a).m35342p();
                m37628r(str, c9233b5);
                this.f32235d.put(str, m37601u((C9250c5) c9233b5.m35209r()));
                map.put(str, (C9250c5) c9233b5.m35209r());
                m37629s(str, (C9250c5) c9233b5.m35209r());
                this.f32243l.put(str, c9233b5.m34757C());
                this.f32244m.put(str, c10569nM37516P0.f31946b);
                this.f32245n.put(str, c10569nM37516P0.f31947c);
                return;
            }
            this.f32235d.put(str, null);
            this.f32237f.put(str, null);
            this.f32236e.put(str, null);
            this.f32238g.put(str, null);
            map.put(str, null);
            this.f32243l.put(str, null);
            this.f32244m.put(str, null);
            this.f32245n.put(str, null);
            this.f32240i.put(str, null);
        }
    }

    /* renamed from: r */
    public final void m37628r(String str, C9233b5 c9233b5) {
        HashSet hashSet = new HashSet();
        C1377a c1377a = new C1377a();
        C1377a c1377a2 = new C1377a();
        C1377a c1377a3 = new C1377a();
        Iterator it = c9233b5.m34756B().iterator();
        while (it.hasNext()) {
            hashSet.add(((C9618y4) it.next()).m36172C());
        }
        for (int i11 = 0; i11 < c9233b5.m34758v(); i11++) {
            C9634z4 c9634z4 = (C9634z4) c9233b5.m34759w(i11).m35342p();
            if (c9634z4.m36234v().isEmpty()) {
                this.f31753a.mo36887a().m37583r().m37556a("EventConfig contained null event name");
            } else {
                String strM36234v = c9634z4.m36234v();
                String strM37251b = AbstractC10562m8.m37251b(c9634z4.m36234v());
                if (!TextUtils.isEmpty(strM37251b)) {
                    c9634z4.m36235w(strM37251b);
                    c9233b5.m34760x(i11, c9634z4);
                }
                if (c9634z4.m36236x() && c9634z4.m36237y()) {
                    c1377a.put(strM36234v, Boolean.TRUE);
                }
                if (c9634z4.m36238z() && c9634z4.m36231A()) {
                    c1377a2.put(c9634z4.m36234v(), Boolean.TRUE);
                }
                if (c9634z4.m36232B()) {
                    if (c9634z4.m36233C() < 2 || c9634z4.m36233C() > 65535) {
                        this.f31753a.mo36887a().m37583r().m37558c("Invalid sampling rate. Event name, sample rate", c9634z4.m36234v(), Integer.valueOf(c9634z4.m36233C()));
                    } else {
                        c1377a3.put(c9634z4.m36234v(), Integer.valueOf(c9634z4.m36233C()));
                    }
                }
            }
        }
        this.f32236e.put(str, hashSet);
        this.f32237f.put(str, c1377a);
        this.f32238g.put(str, c1377a2);
        this.f32240i.put(str, c1377a3);
    }

    /* renamed from: s */
    public final void m37629s(final String str, C9250c5 c9250c5) {
        if (c9250c5.m34816L() == 0) {
            this.f32241j.remove(str);
            return;
        }
        C10433e7 c10433e7 = this.f31753a;
        c10433e7.mo36887a().m37588w().m37557b("EES programs found", Integer.valueOf(c9250c5.m34816L()));
        C9540t7 c9540t7 = (C9540t7) c9250c5.m34815K().get(0);
        try {
            C9263d1 c9263d1 = new C9263d1();
            c9263d1.m34836a("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.u6
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new C9222ab("internal.remoteConfig", new C10624q6(this.f32204a, str));
                }
            });
            c9263d1.m34836a("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.r6
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    final C10704v6 c10704v6 = this.f32105a;
                    final String str2 = str;
                    return new C9463of("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.t6
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            C10704v6 c10704v62 = c10704v6;
                            C10649s c10649sM36984F0 = c10704v62.f31991b.m36984F0();
                            String str3 = str2;
                            C10384b6 c10384b6M37508L0 = c10649sM36984F0.m37508L0(str3);
                            HashMap map = new HashMap();
                            map.put("platform", ConstantDeviceInfo.APP_PLATFORM);
                            map.put("package_name", str3);
                            c10704v62.f31753a.m36904w().m37135A();
                            map.put("gmp_version", 130000L);
                            if (c10384b6M37508L0 != null) {
                                String strM36751D0 = c10384b6M37508L0.m36751D0();
                                if (strM36751D0 != null) {
                                    map.put(Config.PROPERTY_APP_VERSION, strM36751D0);
                                }
                                map.put("app_version_int", Long.valueOf(c10384b6M37508L0.m36755F0()));
                                map.put("dynamite_version", Long.valueOf(c10384b6M37508L0.m36784b()));
                            }
                            return map;
                        }
                    });
                }
            });
            c9263d1.m34836a("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.s6
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new C9446nf(this.f32147a.f32242k);
                }
            });
            c9263d1.m34841f(c9540t7);
            this.f32241j.put(str, c9263d1);
            c10433e7.mo36887a().m37588w().m37558c("EES program loaded for appId, activities", str, Integer.valueOf(c9540t7.m35602D().m35323D()));
            Iterator it = c9540t7.m35602D().m35322C().iterator();
            while (it.hasNext()) {
                c10433e7.mo36887a().m37588w().m37557b("EES program activity", ((C9489q7) it.next()).m35430C());
            }
        } catch (zzd unused) {
            this.f31753a.mo36887a().m37580o().m37557b("Failed to load EES program. appId", str);
        }
    }

    /* renamed from: t */
    public final C9250c5 m37630t(String str, byte[] bArr) {
        if (bArr == null) {
            return C9250c5.m34805T();
        }
        try {
            C9250c5 c9250c5 = (C9250c5) ((C9233b5) C10552le.m37219W(C9250c5.m34804S(), bArr)).m35209r();
            this.f31753a.mo36887a().m37588w().m37558c("Parsed config. version, gmp_app_id", c9250c5.m34807C() ? Long.valueOf(c9250c5.m34808D()) : null, c9250c5.m34809E() ? c9250c5.m34810F() : null);
            return c9250c5;
        } catch (zzmq e11) {
            this.f31753a.mo36887a().m37583r().m37558c("Unable to merge remote config. appId", C10687u5.m37575x(str), e11);
            return C9250c5.m34805T();
        } catch (RuntimeException e12) {
            this.f31753a.mo36887a().m37583r().m37558c("Unable to merge remote config. appId", C10687u5.m37575x(str), e12);
            return C9250c5.m34805T();
        }
    }

    /* renamed from: w */
    public final C9250c5 m37631w(String str) {
        m37471j();
        mo36698h();
        AbstractC13910m.m49329f(str);
        m37627q(str);
        return (C9250c5) this.f32239h.get(str);
    }

    /* renamed from: x */
    public final String m37632x(String str) {
        mo36698h();
        m37627q(str);
        return (String) this.f32243l.get(str);
    }

    /* renamed from: y */
    public final String m37633y(String str) {
        mo36698h();
        return (String) this.f32244m.get(str);
    }

    /* renamed from: z */
    public final String m37634z(String str) {
        mo36698h();
        return (String) this.f32245n.get(str);
    }
}
