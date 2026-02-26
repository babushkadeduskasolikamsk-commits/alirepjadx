package com.alibaba.analytics;

import android.app.Application;
import com.alibaba.analytics.InterfaceC4241b;
import com.alibaba.analytics.core.sync.C4244c;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.mtl.appmonitor.Transaction;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.p129ut.mini.UTAnalyticsDelegate;
import java.util.Map;
import p182e9.C14192g;
import p244g9.C14786d;
import p326j9.AbstractC17461k;
import p413m9.AbstractC19057a;
import p413m9.AbstractC19061e;
import p773y8.C23156d;
import p808z8.C23353d;

/* renamed from: com.alibaba.analytics.a */
/* loaded from: classes4.dex */
public class BinderC4240a extends InterfaceC4241b.a {

    /* renamed from: a */
    public static Application f14369a;

    public BinderC4240a(Application application) {
        f14369a = application;
    }

    /* renamed from: B2 */
    public static Application m17805B2() {
        return f14369a;
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: A */
    public void mo17806A(String str, String str2) {
        try {
            AbstractC19057a.m61109i(str, str2);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: A2 */
    public void mo17807A2(String str, String str2, String str3) {
        try {
            AbstractC19057a.a.m61120e(str, str2, str3);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: C */
    public void mo17808C(int i11) {
        try {
            AbstractC19057a.c.m61131d(i11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    /* renamed from: C2 */
    public final EventType m17809C2(int i11) {
        return EventType.getEventType(i11);
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: D0 */
    public void mo17810D0(Map map) {
        try {
            C23156d.m73331o().m73383p0(map);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: E */
    public void mo17811E() {
        try {
            C4244c.m17898s().m17904p();
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: I */
    public void mo17812I(String str, String str2) {
        try {
            AbstractC19057a.a.m61119d(str, str2);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: I0 */
    public void mo17813I0() {
        try {
            UTAnalyticsDelegate.getInstance().turnOnDebug();
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: L1 */
    public void mo17814L1(int i11) {
        try {
            AbstractC19057a.b.m61127e(i11);
        } catch (VerifyError e11) {
            AbstractC17461k.m57051h(null, e11, new Object[0]);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: M */
    public void mo17815M(String str, String str2, MeasureSet measureSet) {
        try {
            AbstractC19057a.m61104d(str, str2, measureSet);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: M0 */
    public void mo17816M0(int i11) {
        try {
            AbstractC19057a.b.m61126d(i11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: N0 */
    public void mo17817N0() {
        try {
            C23156d.m73331o().m73378m0();
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: O1 */
    public void mo17818O1(String str, String str2, double d11) {
        try {
            AbstractC19057a.d.m61134c(str, str2, d11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: Q */
    public void mo17819Q(int i11) {
        AbstractC19057a.c.m61130c(i11);
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: Q0 */
    public void mo17820Q0(String str, String str2, MeasureSet measureSet, boolean z11) {
        try {
            AbstractC19057a.m61107g(str, str2, measureSet, z11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: R0 */
    public void mo17821R0(String str, String str2, String str3, double d11, double d12, double d13) {
        AbstractC19057a.m61115o(str, str2, str3, d11, d12, d13);
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: T0 */
    public void mo17822T0(String str, String str2, double d11) {
        AbstractC19057a.c.m61129b(str, str2, d11);
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: T1 */
    public void mo17823T1(boolean z11, boolean z12, String str, String str2) {
        try {
            AbstractC19057a.m61110j(z11, z12, str, str2);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: U0 */
    public void mo17824U0(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
        try {
            AbstractC19057a.d.m61136e(str, str2, dimensionValueSet, measureValueSet);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: V0 */
    public void mo17825V0(String str) {
        try {
            UTAnalyticsDelegate.getInstance().setAppVersion(str);
        } catch (VerifyError e11) {
            AbstractC17461k.m57051h(null, e11, new Object[0]);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: V1 */
    public void mo17826V1(Map map) {
        try {
            UTAnalyticsDelegate.getInstance().setSessionProperties(map);
        } catch (VerifyError e11) {
            AbstractC17461k.m57051h(null, e11, new Object[0]);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: W0 */
    public void mo17827W0(Map map) {
        AbstractC17461k.m57047d();
        try {
            if (!C23156d.m73331o().m73341J()) {
                C23156d.m73331o().m73334C(f14369a);
            }
            UTAnalyticsDelegate.getInstance().transferLog(map);
        } catch (VerifyError e11) {
            AbstractC17461k.m57051h(null, e11, new Object[0]);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: Y1 */
    public void mo17828Y1(boolean z11) {
        try {
            AbstractC19057a.m61102b(z11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: Z0 */
    public void mo17829Z0(String str, String str2, String str3) {
        try {
            AbstractC19057a.d.m61132a(str, str2, str3);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: b2 */
    public void mo17830b2(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11) {
        try {
            AbstractC19057a.m61106f(str, str2, measureSet, dimensionSet, z11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: c2 */
    public boolean mo17831c2(String str, String str2) {
        try {
            return AbstractC19057a.a.m61116a(str, str2);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
            return false;
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: d0 */
    public String mo17832d0(String str) {
        try {
            return C14786d.m51953c().m51954b("selfcheck", str);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
            return null;
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: d2 */
    public void mo17833d2(String str, String str2, String str3, String str4) {
        try {
            AbstractC19057a.a.m61117b(str, str2, str3, str4);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    public void destroy() {
        try {
            AbstractC19057a.m61101a();
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: f0 */
    public void mo17834f0(int i11) {
        try {
            AbstractC19057a.m61111k(i11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: f1 */
    public void mo17835f1(int i11) {
        try {
            AbstractC19057a.d.m61139h(i11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: g2 */
    public void mo17836g2(String str, String str2, String str3) {
        try {
            AbstractC19057a.d.m61137f(str, str2, str3);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    public String getValue(String str) {
        try {
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
        if ("sw_plugin".equals(str)) {
            return C23353d.m73898h().m73902g(str);
        }
        if ("tpk_md5".equals(str)) {
            return C23156d.m73331o().m73396z();
        }
        if ("tpk_string".equals(str)) {
            return C23156d.m73331o().m73395y();
        }
        if (!"session_timestamp".equals(str)) {
            if ("autoExposure".equalsIgnoreCase(str)) {
                return C23353d.m73898h().m73902g(str);
            }
            return null;
        }
        return "" + C14192g.m50190a().m50191b();
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: h0 */
    public void mo17837h0(int i11) {
        try {
            AbstractC19057a.a.m61122g(i11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: h2 */
    public void mo17838h2() {
        try {
            AbstractC19057a.m61114n();
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: i1 */
    public void mo17839i1(int i11) {
        try {
            AbstractC19057a.d.m61138g(i11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    public void init() {
        try {
            mo17846o0();
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: j1 */
    public void mo17840j1(String str) {
        try {
            UTAnalyticsDelegate.getInstance().setChannel(str);
        } catch (VerifyError e11) {
            AbstractC17461k.m57051h(null, e11, new Object[0]);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: k2 */
    public void mo17841k2(int i11, int i12) {
        try {
            AbstractC19057a.m61113m(m17809C2(i11), i12);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: m */
    public boolean mo17842m(String str, String str2) {
        try {
            return AbstractC19057a.b.m61123a(str, str2);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
            return false;
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: m1 */
    public void mo17843m1() {
        try {
            UTAnalyticsDelegate.getInstance().saveCacheDataToLocal();
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: n1 */
    public void mo17844n1(String str, String str2, String str3, double d11) {
        try {
            AbstractC19057a.b.m61125c(str, str2, str3, d11);
        } catch (VerifyError e11) {
            AbstractC17461k.m57051h(null, e11, new Object[0]);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: o */
    public void mo17845o(String str, String str2, double d11) {
        try {
            AbstractC19057a.b.m61124b(str, str2, d11);
        } catch (VerifyError e11) {
            AbstractC17461k.m57051h(null, e11, new Object[0]);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: o0 */
    public void mo17846o0() {
        AbstractC17461k.m57049f("start..", new Object[0]);
        C23156d.m73331o().m73334C(f14369a);
        AbstractC17461k.m57049f("end..", new Object[0]);
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: p0 */
    public void mo17847p0() {
        try {
            UTAnalyticsDelegate.getInstance().sessionTimeout();
        } catch (VerifyError e11) {
            AbstractC17461k.m57051h(null, e11, new Object[0]);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: p1 */
    public void mo17848p1(String str) {
        try {
            AbstractC19057a.m61108h(str);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: r1 */
    public void mo17849r1(String str, String str2, String str3) {
        try {
            UTAnalyticsDelegate.getInstance().updateUserAccount(str, str2, str3);
        } catch (VerifyError e11) {
            AbstractC17461k.m57051h(null, e11, new Object[0]);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: r2 */
    public void mo17850r2(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet) {
        try {
            AbstractC19057a.m61105e(str, str2, measureSet, dimensionSet);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: s1 */
    public void mo17851s1(int i11) {
        try {
            AbstractC19057a.a.m61121f(i11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: t */
    public void mo17852t(Transaction transaction, String str) {
        try {
            AbstractC19061e.m61150c(transaction, str);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: u1 */
    public void mo17853u1(String str, String str2, String str3, String str4, String str5) {
        try {
            AbstractC19057a.a.m61118c(str, str2, str3, str4, str5);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: v */
    public boolean mo17854v(String str, String str2) {
        return AbstractC19057a.d.m61133b(str, str2);
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: v1 */
    public void mo17855v1(Map map) {
        try {
            UTAnalyticsDelegate.getInstance().updateSessionProperties(map);
        } catch (VerifyError e11) {
            AbstractC17461k.m57051h(null, e11, new Object[0]);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: w0 */
    public void mo17856w0(String str, String str2, DimensionValueSet dimensionValueSet, double d11) {
        try {
            AbstractC19057a.d.m61135d(str, str2, dimensionValueSet, d11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: w1 */
    public void mo17857w1(int i11) {
        try {
            AbstractC19057a.m61112l(i11);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: z */
    public void mo17858z(Transaction transaction, String str) {
        try {
            AbstractC19061e.m61149b(transaction, str);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.InterfaceC4241b
    /* renamed from: z2 */
    public boolean mo17859z2(String str, String str2) {
        return AbstractC19057a.c.m61128a(str, str2);
    }
}
