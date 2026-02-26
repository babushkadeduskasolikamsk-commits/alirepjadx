package com.google.firebase.perf.config;

import android.content.Context;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.google.firebase.perf.util.AbstractC12208k;
import com.google.firebase.perf.util.C12201d;
import com.google.firebase.perf.util.C12202e;
import r40.AbstractC20657a;
import w40.C22673a;

/* renamed from: com.google.firebase.perf.config.a */
/* loaded from: classes.dex */
public class C12159a {

    /* renamed from: d */
    public static final C22673a f36611d = C22673a.m72213e();

    /* renamed from: e */
    public static volatile C12159a f36612e;

    /* renamed from: a */
    public final RemoteConfigManager f36613a;

    /* renamed from: b */
    public C12201d f36614b;

    /* renamed from: c */
    public C12181w f36615c;

    public C12159a(RemoteConfigManager remoteConfigManager, C12201d c12201d, C12181w c12181w) {
        this.f36613a = remoteConfigManager == null ? RemoteConfigManager.getInstance() : remoteConfigManager;
        this.f36614b = c12201d == null ? new C12201d() : c12201d;
        this.f36615c = c12181w == null ? C12181w.m43775e() : c12181w;
    }

    /* renamed from: g */
    public static synchronized C12159a m43689g() {
        try {
            if (f36612e == null) {
                f36612e = new C12159a(null, null, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36612e;
    }

    /* renamed from: A */
    public long m43690A() {
        C12172n c12172nM43757e = C12172n.m43757e();
        C12202e c12202eM43720p = m43720p(c12172nM43757e);
        if (c12202eM43720p.m43881d() && m43702M(((Long) c12202eM43720p.m43880c()).longValue())) {
            return ((Long) c12202eM43720p.m43880c()).longValue();
        }
        C12202e c12202eM43727w = m43727w(c12172nM43757e);
        if (c12202eM43727w.m43881d() && m43702M(((Long) c12202eM43727w.m43880c()).longValue())) {
            this.f36615c.m43783j(c12172nM43757e.mo43684a(), ((Long) c12202eM43727w.m43880c()).longValue());
            return ((Long) c12202eM43727w.m43880c()).longValue();
        }
        C12202e c12202eM43709d = m43709d(c12172nM43757e);
        return (c12202eM43709d.m43881d() && m43702M(((Long) c12202eM43709d.m43880c()).longValue())) ? ((Long) c12202eM43709d.m43880c()).longValue() : c12172nM43757e.m43758d().longValue();
    }

    /* renamed from: B */
    public long m43691B() {
        C12173o c12173oM43759e = C12173o.m43759e();
        C12202e c12202eM43720p = m43720p(c12173oM43759e);
        if (c12202eM43720p.m43881d() && m43699J(((Long) c12202eM43720p.m43880c()).longValue())) {
            return ((Long) c12202eM43720p.m43880c()).longValue();
        }
        C12202e c12202eM43727w = m43727w(c12173oM43759e);
        if (c12202eM43727w.m43881d() && m43699J(((Long) c12202eM43727w.m43880c()).longValue())) {
            this.f36615c.m43783j(c12173oM43759e.mo43684a(), ((Long) c12202eM43727w.m43880c()).longValue());
            return ((Long) c12202eM43727w.m43880c()).longValue();
        }
        C12202e c12202eM43709d = m43709d(c12173oM43759e);
        return (c12202eM43709d.m43881d() && m43699J(((Long) c12202eM43709d.m43880c()).longValue())) ? ((Long) c12202eM43709d.m43880c()).longValue() : c12173oM43759e.m43760d().longValue();
    }

    /* renamed from: C */
    public long m43692C() {
        C12174p c12174pM43761f = C12174p.m43761f();
        C12202e c12202eM43720p = m43720p(c12174pM43761f);
        if (c12202eM43720p.m43881d() && m43699J(((Long) c12202eM43720p.m43880c()).longValue())) {
            return ((Long) c12202eM43720p.m43880c()).longValue();
        }
        C12202e c12202eM43727w = m43727w(c12174pM43761f);
        if (c12202eM43727w.m43881d() && m43699J(((Long) c12202eM43727w.m43880c()).longValue())) {
            this.f36615c.m43783j(c12174pM43761f.mo43684a(), ((Long) c12202eM43727w.m43880c()).longValue());
            return ((Long) c12202eM43727w.m43880c()).longValue();
        }
        C12202e c12202eM43709d = m43709d(c12174pM43761f);
        return (c12202eM43709d.m43881d() && m43699J(((Long) c12202eM43709d.m43880c()).longValue())) ? ((Long) c12202eM43709d.m43880c()).longValue() : this.f36613a.isLastFetchFailed() ? c12174pM43761f.m43763e().longValue() : c12174pM43761f.m43762d().longValue();
    }

    /* renamed from: D */
    public double m43693D() {
        C12175q c12175qM43764f = C12175q.m43764f();
        C12202e c12202eM43719o = m43719o(c12175qM43764f);
        if (c12202eM43719o.m43881d()) {
            double dDoubleValue = ((Double) c12202eM43719o.m43880c()).doubleValue() / 100.0d;
            if (m43701L(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        C12202e c12202eM43726v = m43726v(c12175qM43764f);
        if (c12202eM43726v.m43881d() && m43701L(((Double) c12202eM43726v.m43880c()).doubleValue())) {
            this.f36615c.m43782i(c12175qM43764f.mo43684a(), ((Double) c12202eM43726v.m43880c()).doubleValue());
            return ((Double) c12202eM43726v.m43880c()).doubleValue();
        }
        C12202e c12202eM43708c = m43708c(c12175qM43764f);
        return (c12202eM43708c.m43881d() && m43701L(((Double) c12202eM43708c.m43880c()).doubleValue())) ? ((Double) c12202eM43708c.m43880c()).doubleValue() : this.f36613a.isLastFetchFailed() ? c12175qM43764f.m43766e().doubleValue() : c12175qM43764f.m43765d().doubleValue();
    }

    /* renamed from: E */
    public long m43694E() {
        C12176r c12176rM43767e = C12176r.m43767e();
        C12202e c12202eM43727w = m43727w(c12176rM43767e);
        if (c12202eM43727w.m43881d() && m43697H(((Long) c12202eM43727w.m43880c()).longValue())) {
            this.f36615c.m43783j(c12176rM43767e.mo43684a(), ((Long) c12202eM43727w.m43880c()).longValue());
            return ((Long) c12202eM43727w.m43880c()).longValue();
        }
        C12202e c12202eM43709d = m43709d(c12176rM43767e);
        return (c12202eM43709d.m43881d() && m43697H(((Long) c12202eM43709d.m43880c()).longValue())) ? ((Long) c12202eM43709d.m43880c()).longValue() : c12176rM43767e.m43768d().longValue();
    }

    /* renamed from: F */
    public long m43695F() {
        C12177s c12177sM43769e = C12177s.m43769e();
        C12202e c12202eM43727w = m43727w(c12177sM43769e);
        if (c12202eM43727w.m43881d() && m43697H(((Long) c12202eM43727w.m43880c()).longValue())) {
            this.f36615c.m43783j(c12177sM43769e.mo43684a(), ((Long) c12202eM43727w.m43880c()).longValue());
            return ((Long) c12202eM43727w.m43880c()).longValue();
        }
        C12202e c12202eM43709d = m43709d(c12177sM43769e);
        return (c12202eM43709d.m43881d() && m43697H(((Long) c12202eM43709d.m43880c()).longValue())) ? ((Long) c12202eM43709d.m43880c()).longValue() : c12177sM43769e.m43770d().longValue();
    }

    /* renamed from: G */
    public double m43696G() {
        C12178t c12178tM43771f = C12178t.m43771f();
        C12202e c12202eM43726v = m43726v(c12178tM43771f);
        if (c12202eM43726v.m43881d() && m43701L(((Double) c12202eM43726v.m43880c()).doubleValue())) {
            this.f36615c.m43782i(c12178tM43771f.mo43684a(), ((Double) c12202eM43726v.m43880c()).doubleValue());
            return ((Double) c12202eM43726v.m43880c()).doubleValue();
        }
        C12202e c12202eM43708c = m43708c(c12178tM43771f);
        return (c12202eM43708c.m43881d() && m43701L(((Double) c12202eM43708c.m43880c()).doubleValue())) ? ((Double) c12202eM43708c.m43880c()).doubleValue() : this.f36613a.isLastFetchFailed() ? c12178tM43771f.m43773e().doubleValue() : c12178tM43771f.m43772d().doubleValue();
    }

    /* renamed from: H */
    public final boolean m43697H(long j11) {
        return j11 >= 0;
    }

    /* renamed from: I */
    public final boolean m43698I(String str) {
        if (str.trim().isEmpty()) {
            return false;
        }
        for (String str2 : str.split(FixedSizeBlockingDeque.SEPERATOR_1)) {
            if (str2.trim().equals(AbstractC20657a.f60820b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: J */
    public final boolean m43699J(long j11) {
        return j11 >= 0;
    }

    /* renamed from: K */
    public boolean m43700K() {
        Boolean boolM43714j = m43714j();
        return (boolM43714j == null || boolM43714j.booleanValue()) && m43717m();
    }

    /* renamed from: L */
    public final boolean m43701L(double d11) {
        return 0.0d <= d11 && d11 <= 1.0d;
    }

    /* renamed from: M */
    public final boolean m43702M(long j11) {
        return j11 > 0;
    }

    /* renamed from: N */
    public final boolean m43703N(long j11) {
        return j11 > 0;
    }

    /* renamed from: O */
    public void m43704O(Context context) {
        f36611d.m72221i(AbstractC12208k.m43888b(context));
        this.f36615c.m43781h(context);
    }

    /* renamed from: P */
    public void m43705P(C12201d c12201d) {
        this.f36614b = c12201d;
    }

    /* renamed from: a */
    public String m43706a() {
        String strM43682f;
        ConfigurationConstants$LogSourceName configurationConstants$LogSourceNameM43681e = ConfigurationConstants$LogSourceName.m43681e();
        if (AbstractC20657a.f60819a.booleanValue()) {
            return configurationConstants$LogSourceNameM43681e.m43686d();
        }
        String strMo43685c = configurationConstants$LogSourceNameM43681e.mo43685c();
        long jLongValue = strMo43685c != null ? ((Long) this.f36613a.getRemoteConfigValueOrDefault(strMo43685c, -1L)).longValue() : -1L;
        String strMo43684a = configurationConstants$LogSourceNameM43681e.mo43684a();
        if (!ConfigurationConstants$LogSourceName.m43683g(jLongValue) || (strM43682f = ConfigurationConstants$LogSourceName.m43682f(jLongValue)) == null) {
            C12202e c12202eM43710e = m43710e(configurationConstants$LogSourceNameM43681e);
            return c12202eM43710e.m43881d() ? (String) c12202eM43710e.m43880c() : configurationConstants$LogSourceNameM43681e.m43686d();
        }
        this.f36615c.m43784k(strMo43684a, strM43682f);
        return strM43682f;
    }

    /* renamed from: b */
    public final C12202e m43707b(AbstractC12179u abstractC12179u) {
        return this.f36615c.m43776b(abstractC12179u.mo43684a());
    }

    /* renamed from: c */
    public final C12202e m43708c(AbstractC12179u abstractC12179u) {
        return this.f36615c.m43777c(abstractC12179u.mo43684a());
    }

    /* renamed from: d */
    public final C12202e m43709d(AbstractC12179u abstractC12179u) {
        return this.f36615c.m43779f(abstractC12179u.mo43684a());
    }

    /* renamed from: e */
    public final C12202e m43710e(AbstractC12179u abstractC12179u) {
        return this.f36615c.m43780g(abstractC12179u.mo43684a());
    }

    /* renamed from: f */
    public double m43711f() {
        C12163e c12163eM43737e = C12163e.m43737e();
        C12202e c12202eM43719o = m43719o(c12163eM43737e);
        if (c12202eM43719o.m43881d()) {
            double dDoubleValue = ((Double) c12202eM43719o.m43880c()).doubleValue() / 100.0d;
            if (m43701L(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        C12202e c12202eM43726v = m43726v(c12163eM43737e);
        if (c12202eM43726v.m43881d() && m43701L(((Double) c12202eM43726v.m43880c()).doubleValue())) {
            this.f36615c.m43782i(c12163eM43737e.mo43684a(), ((Double) c12202eM43726v.m43880c()).doubleValue());
            return ((Double) c12202eM43726v.m43880c()).doubleValue();
        }
        C12202e c12202eM43708c = m43708c(c12163eM43737e);
        return (c12202eM43708c.m43881d() && m43701L(((Double) c12202eM43708c.m43880c()).doubleValue())) ? ((Double) c12202eM43708c.m43880c()).doubleValue() : c12163eM43737e.m43738d().doubleValue();
    }

    /* renamed from: h */
    public boolean m43712h() {
        C12162d c12162dM43735e = C12162d.m43735e();
        C12202e c12202eM43718n = m43718n(c12162dM43735e);
        if (c12202eM43718n.m43881d()) {
            return ((Boolean) c12202eM43718n.m43880c()).booleanValue();
        }
        C12202e c12202eM43725u = m43725u(c12162dM43735e);
        if (c12202eM43725u.m43881d()) {
            this.f36615c.m43785l(c12162dM43735e.mo43684a(), ((Boolean) c12202eM43725u.m43880c()).booleanValue());
            return ((Boolean) c12202eM43725u.m43880c()).booleanValue();
        }
        C12202e c12202eM43707b = m43707b(c12162dM43735e);
        return c12202eM43707b.m43881d() ? ((Boolean) c12202eM43707b.m43880c()).booleanValue() : c12162dM43735e.m43736d().booleanValue();
    }

    /* renamed from: i */
    public Boolean m43713i() {
        C12160b c12160bM43731e = C12160b.m43731e();
        C12202e c12202eM43718n = m43718n(c12160bM43731e);
        return c12202eM43718n.m43881d() ? (Boolean) c12202eM43718n.m43880c() : c12160bM43731e.m43733d();
    }

    /* renamed from: j */
    public Boolean m43714j() {
        if (m43713i().booleanValue()) {
            return Boolean.FALSE;
        }
        C12161c c12161cM43734d = C12161c.m43734d();
        C12202e c12202eM43707b = m43707b(c12161cM43734d);
        if (c12202eM43707b.m43881d()) {
            return (Boolean) c12202eM43707b.m43880c();
        }
        C12202e c12202eM43718n = m43718n(c12161cM43734d);
        if (c12202eM43718n.m43881d()) {
            return (Boolean) c12202eM43718n.m43880c();
        }
        return null;
    }

    /* renamed from: k */
    public final boolean m43715k() {
        C12169k c12169kM43750e = C12169k.m43750e();
        C12202e c12202eM43707b = m43707b(c12169kM43750e);
        C12202e c12202eM43725u = m43725u(c12169kM43750e);
        if (!c12202eM43725u.m43881d()) {
            return c12202eM43707b.m43881d() ? ((Boolean) c12202eM43707b.m43880c()).booleanValue() : c12169kM43750e.m43751d().booleanValue();
        }
        if (this.f36613a.isLastFetchFailed()) {
            return false;
        }
        Boolean bool = (Boolean) c12202eM43725u.m43880c();
        if (c12202eM43707b == null || !c12202eM43707b.m43881d() || c12202eM43707b.m43880c() != bool) {
            this.f36615c.m43785l(c12169kM43750e.mo43684a(), bool.booleanValue());
        }
        return bool.booleanValue();
    }

    /* renamed from: l */
    public final boolean m43716l() {
        C12168j c12168jM43748e = C12168j.m43748e();
        C12202e c12202eM43710e = m43710e(c12168jM43748e);
        C12202e c12202eM43728x = m43728x(c12168jM43748e);
        if (!c12202eM43728x.m43881d()) {
            return c12202eM43710e.m43881d() ? m43698I((String) c12202eM43710e.m43880c()) : m43698I(c12168jM43748e.m43749d());
        }
        String str = (String) c12202eM43728x.m43880c();
        if (c12202eM43710e == null || !c12202eM43710e.m43881d() || !((String) c12202eM43710e.m43880c()).equals(str)) {
            this.f36615c.m43784k(c12168jM43748e.mo43684a(), str);
        }
        return m43698I(str);
    }

    /* renamed from: m */
    public boolean m43717m() {
        return m43715k() && !m43716l();
    }

    /* renamed from: n */
    public final C12202e m43718n(AbstractC12179u abstractC12179u) {
        return this.f36614b.m43873b(abstractC12179u.mo43732b());
    }

    /* renamed from: o */
    public final C12202e m43719o(AbstractC12179u abstractC12179u) {
        return this.f36614b.m43874c(abstractC12179u.mo43732b());
    }

    /* renamed from: p */
    public final C12202e m43720p(AbstractC12179u abstractC12179u) {
        return this.f36614b.m43876e(abstractC12179u.mo43732b());
    }

    /* renamed from: q */
    public long m43721q() {
        C12164f c12164fM43739e = C12164f.m43739e();
        C12202e c12202eM43727w = m43727w(c12164fM43739e);
        if (c12202eM43727w.m43881d() && m43697H(((Long) c12202eM43727w.m43880c()).longValue())) {
            this.f36615c.m43783j(c12164fM43739e.mo43684a(), ((Long) c12202eM43727w.m43880c()).longValue());
            return ((Long) c12202eM43727w.m43880c()).longValue();
        }
        C12202e c12202eM43709d = m43709d(c12164fM43739e);
        return (c12202eM43709d.m43881d() && m43697H(((Long) c12202eM43709d.m43880c()).longValue())) ? ((Long) c12202eM43709d.m43880c()).longValue() : c12164fM43739e.m43740d().longValue();
    }

    /* renamed from: r */
    public long m43722r() {
        C12165g c12165gM43741e = C12165g.m43741e();
        C12202e c12202eM43727w = m43727w(c12165gM43741e);
        if (c12202eM43727w.m43881d() && m43697H(((Long) c12202eM43727w.m43880c()).longValue())) {
            this.f36615c.m43783j(c12165gM43741e.mo43684a(), ((Long) c12202eM43727w.m43880c()).longValue());
            return ((Long) c12202eM43727w.m43880c()).longValue();
        }
        C12202e c12202eM43709d = m43709d(c12165gM43741e);
        return (c12202eM43709d.m43881d() && m43697H(((Long) c12202eM43709d.m43880c()).longValue())) ? ((Long) c12202eM43709d.m43880c()).longValue() : c12165gM43741e.m43742d().longValue();
    }

    /* renamed from: s */
    public double m43723s() {
        C12166h c12166hM43743f = C12166h.m43743f();
        C12202e c12202eM43726v = m43726v(c12166hM43743f);
        if (c12202eM43726v.m43881d() && m43701L(((Double) c12202eM43726v.m43880c()).doubleValue())) {
            this.f36615c.m43782i(c12166hM43743f.mo43684a(), ((Double) c12202eM43726v.m43880c()).doubleValue());
            return ((Double) c12202eM43726v.m43880c()).doubleValue();
        }
        C12202e c12202eM43708c = m43708c(c12166hM43743f);
        return (c12202eM43708c.m43881d() && m43701L(((Double) c12202eM43708c.m43880c()).doubleValue())) ? ((Double) c12202eM43708c.m43880c()).doubleValue() : this.f36613a.isLastFetchFailed() ? c12166hM43743f.m43745e().doubleValue() : c12166hM43743f.m43744d().doubleValue();
    }

    /* renamed from: t */
    public long m43724t() {
        C12167i c12167iM43746e = C12167i.m43746e();
        C12202e c12202eM43727w = m43727w(c12167iM43746e);
        if (c12202eM43727w.m43881d() && m43703N(((Long) c12202eM43727w.m43880c()).longValue())) {
            this.f36615c.m43783j(c12167iM43746e.mo43684a(), ((Long) c12202eM43727w.m43880c()).longValue());
            return ((Long) c12202eM43727w.m43880c()).longValue();
        }
        C12202e c12202eM43709d = m43709d(c12167iM43746e);
        return (c12202eM43709d.m43881d() && m43703N(((Long) c12202eM43709d.m43880c()).longValue())) ? ((Long) c12202eM43709d.m43880c()).longValue() : c12167iM43746e.m43747d().longValue();
    }

    /* renamed from: u */
    public final C12202e m43725u(AbstractC12179u abstractC12179u) {
        return this.f36613a.getBoolean(abstractC12179u.mo43685c());
    }

    /* renamed from: v */
    public final C12202e m43726v(AbstractC12179u abstractC12179u) {
        return this.f36613a.getDouble(abstractC12179u.mo43685c());
    }

    /* renamed from: w */
    public final C12202e m43727w(AbstractC12179u abstractC12179u) {
        return this.f36613a.getLong(abstractC12179u.mo43685c());
    }

    /* renamed from: x */
    public final C12202e m43728x(AbstractC12179u abstractC12179u) {
        return this.f36613a.getString(abstractC12179u.mo43685c());
    }

    /* renamed from: y */
    public long m43729y() {
        C12170l c12170lM43752e = C12170l.m43752e();
        C12202e c12202eM43720p = m43720p(c12170lM43752e);
        if (c12202eM43720p.m43881d() && m43699J(((Long) c12202eM43720p.m43880c()).longValue())) {
            return ((Long) c12202eM43720p.m43880c()).longValue();
        }
        C12202e c12202eM43727w = m43727w(c12170lM43752e);
        if (c12202eM43727w.m43881d() && m43699J(((Long) c12202eM43727w.m43880c()).longValue())) {
            this.f36615c.m43783j(c12170lM43752e.mo43684a(), ((Long) c12202eM43727w.m43880c()).longValue());
            return ((Long) c12202eM43727w.m43880c()).longValue();
        }
        C12202e c12202eM43709d = m43709d(c12170lM43752e);
        return (c12202eM43709d.m43881d() && m43699J(((Long) c12202eM43709d.m43880c()).longValue())) ? ((Long) c12202eM43709d.m43880c()).longValue() : c12170lM43752e.m43753d().longValue();
    }

    /* renamed from: z */
    public long m43730z() {
        C12171m c12171mM43754f = C12171m.m43754f();
        C12202e c12202eM43720p = m43720p(c12171mM43754f);
        if (c12202eM43720p.m43881d() && m43699J(((Long) c12202eM43720p.m43880c()).longValue())) {
            return ((Long) c12202eM43720p.m43880c()).longValue();
        }
        C12202e c12202eM43727w = m43727w(c12171mM43754f);
        if (c12202eM43727w.m43881d() && m43699J(((Long) c12202eM43727w.m43880c()).longValue())) {
            this.f36615c.m43783j(c12171mM43754f.mo43684a(), ((Long) c12202eM43727w.m43880c()).longValue());
            return ((Long) c12202eM43727w.m43880c()).longValue();
        }
        C12202e c12202eM43709d = m43709d(c12171mM43754f);
        return (c12202eM43709d.m43881d() && m43699J(((Long) c12202eM43709d.m43880c()).longValue())) ? ((Long) c12202eM43709d.m43880c()).longValue() : this.f36613a.isLastFetchFailed() ? c12171mM43754f.m43756e().longValue() : c12171mM43754f.m43755d().longValue();
    }
}
