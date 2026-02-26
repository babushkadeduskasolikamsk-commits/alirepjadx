package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.collection.C1377a;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.google.android.gms.internal.measurement.C9377je;
import com.google.android.gms.internal.measurement.zzko;
import com.google.android.gms.internal.measurement.zzkp;
import com.google.common.collect.AbstractC11593e1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.AbstractC11764j;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import d00.AbstractC13910m;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import p315j$.util.Comparator;
import p315j$.util.Objects;
import p315j$.util.function.Function$CC;

/* renamed from: com.google.android.gms.measurement.internal.na */
/* loaded from: classes5.dex */
public final class C10580na extends AbstractC10367a5 {

    /* renamed from: c */
    public C10755y9 f31967c;

    /* renamed from: d */
    public InterfaceC10610p8 f31968d;

    /* renamed from: e */
    public final Set f31969e;

    /* renamed from: f */
    public boolean f31970f;

    /* renamed from: g */
    public final AtomicReference f31971g;

    /* renamed from: h */
    public final Object f31972h;

    /* renamed from: i */
    public boolean f31973i;

    /* renamed from: j */
    public int f31974j;

    /* renamed from: k */
    public AbstractC10697v f31975k;

    /* renamed from: l */
    public AbstractC10697v f31976l;

    /* renamed from: m */
    public PriorityQueue f31977m;

    /* renamed from: n */
    public boolean f31978n;

    /* renamed from: o */
    public C10546l8 f31979o;

    /* renamed from: p */
    public final AtomicLong f31980p;

    /* renamed from: q */
    public long f31981q;

    /* renamed from: r */
    public final C10712ve f31982r;

    /* renamed from: s */
    public boolean f31983s;

    /* renamed from: t */
    public AbstractC10697v f31984t;

    /* renamed from: u */
    public SharedPreferences.OnSharedPreferenceChangeListener f31985u;

    /* renamed from: v */
    public AbstractC10697v f31986v;

    /* renamed from: w */
    public final InterfaceC10600oe f31987w;

    public C10580na(C10433e7 c10433e7) {
        super(c10433e7);
        this.f31969e = new CopyOnWriteArraySet();
        this.f31972h = new Object();
        this.f31973i = false;
        this.f31974j = 1;
        this.f31983s = true;
        this.f31987w = new C10579n9(this);
        this.f31971g = new AtomicReference();
        this.f31979o = C10546l8.f31906c;
        this.f31981q = -1L;
        this.f31980p = new AtomicLong(0L);
        this.f31982r = new C10712ve(c10433e7);
    }

    /* renamed from: A */
    public final void m37268A(String str, String str2, long j11, Object obj) {
        this.f31753a.mo36888b().m36705t(new RunnableC10435e9(this, str, str2, obj, j11));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37269B(java.lang.String r10, java.lang.String r11, java.lang.Object r12, long r13) {
        /*
            r9 = this;
            d00.AbstractC13910m.m49329f(r10)
            d00.AbstractC13910m.m49329f(r11)
            r9.mo36698h()
            r9.m36686j()
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r11)
            if (r0 == 0) goto L74
            boolean r0 = r12 instanceof java.lang.String
            java.lang.String r1 = "_npa"
            if (r0 == 0) goto L53
            r0 = r12
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L53
            java.util.Locale r11 = java.util.Locale.ENGLISH
            java.lang.String r11 = r0.toLowerCase(r11)
            r12 = 1
            java.lang.String r0 = "false"
            boolean r11 = r0.equals(r11)
            r2 = 1
            if (r12 == r11) goto L37
            r11 = 0
            goto L38
        L37:
            r11 = r2
        L38:
            com.google.android.gms.measurement.internal.e7 r4 = r9.f31753a
            java.lang.Long r12 = java.lang.Long.valueOf(r11)
            com.google.android.gms.measurement.internal.i6 r11 = r4.m36905x()
            com.google.android.gms.measurement.internal.h6 r11 = r11.f31797n
            long r4 = r12.longValue()
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 != 0) goto L4e
            java.lang.String r0 = "true"
        L4e:
            r11.m37058b(r0)
        L51:
            r11 = r1
            goto L63
        L53:
            if (r12 != 0) goto L63
            com.google.android.gms.measurement.internal.e7 r11 = r9.f31753a
            com.google.android.gms.measurement.internal.i6 r11 = r11.m36905x()
            com.google.android.gms.measurement.internal.h6 r11 = r11.f31797n
            java.lang.String r0 = "unset"
            r11.m37058b(r0)
            goto L51
        L63:
            com.google.android.gms.measurement.internal.e7 r0 = r9.f31753a
            com.google.android.gms.measurement.internal.u5 r0 = r0.mo36887a()
            com.google.android.gms.measurement.internal.s5 r0 = r0.m37588w()
            java.lang.String r1 = "Setting user property(FE)"
            java.lang.String r2 = "non_personalized_ads(_npa)"
            r0.m37558c(r1, r2, r12)
        L74:
            r4 = r11
            r7 = r12
            com.google.android.gms.measurement.internal.e7 r11 = r9.f31753a
            boolean r12 = r11.m36893g()
            if (r12 != 0) goto L8e
            com.google.android.gms.measurement.internal.e7 r10 = r9.f31753a
            com.google.android.gms.measurement.internal.u5 r10 = r10.mo36887a()
            com.google.android.gms.measurement.internal.s5 r10 = r10.m37588w()
            java.lang.String r11 = "User property not set since app measurement is disabled"
            r10.m37556a(r11)
            return
        L8e:
            boolean r11 = r11.m36899m()
            if (r11 != 0) goto L95
            return
        L95:
            com.google.android.gms.measurement.internal.e7 r11 = r9.f31753a
            com.google.android.gms.measurement.internal.zzpk r3 = new com.google.android.gms.measurement.internal.zzpk
            r8 = r10
            r5 = r13
            r3.<init>(r4, r5, r7, r8)
            com.google.android.gms.measurement.internal.oc r10 = r11.m36881J()
            r10.m37380o(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10580na.m37269B(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    /* renamed from: C */
    public final Map m37270C(String str, String str2, boolean z11) {
        C10433e7 c10433e7 = this.f31753a;
        if (c10433e7.mo36888b().m36701p()) {
            c10433e7.mo36887a().m37580o().m37556a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        c10433e7.mo36889c();
        if (C10441f.m36931a()) {
            c10433e7.mo36887a().m37580o().m37556a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f31753a.mo36888b().m36706u(atomicReference, 5000L, "get user properties", new RunnableC10547l9(this, atomicReference, null, str, str2, z11));
        List<zzpk> list = (List) atomicReference.get();
        if (list == null) {
            c10433e7.mo36887a().m37580o().m37557b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z11));
            return Collections.EMPTY_MAP;
        }
        C1377a c1377a = new C1377a(list.size());
        for (zzpk zzpkVar : list) {
            Object objM37712i = zzpkVar.m37712i();
            if (objM37712i != null) {
                c1377a.put(zzpkVar.f32569b, objM37712i);
            }
        }
        return c1377a;
    }

    /* renamed from: D */
    public final String m37271D() {
        return (String) this.f31971g.get();
    }

    /* renamed from: E */
    public final void m37272E(String str) {
        this.f31971g.set(str);
    }

    /* renamed from: F */
    public final void m37273F() {
        mo36698h();
        C10433e7 c10433e7 = this.f31753a;
        if (c10433e7.m36905x().f31804u.m36853a()) {
            c10433e7.mo36887a().m37587v().m37556a("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long jM36933a = c10433e7.m36905x().f31805v.m36933a();
        c10433e7.m36905x().f31805v.m36934b(1 + jM36933a);
        c10433e7.m36904w();
        if (jM36933a >= 5) {
            c10433e7.mo36887a().m37583r().m37556a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            c10433e7.m36905x().f31804u.m36854b(true);
        } else {
            if (this.f31984t == null) {
                this.f31984t = new C10467g9(this, this.f31753a);
            }
            this.f31984t.m37594b(0L);
        }
    }

    /* renamed from: G */
    public final void m37274G(long j11) {
        this.f31971g.set(null);
        this.f31753a.mo36888b().m36705t(new RunnableC10483h9(this, j11));
    }

    /* renamed from: H */
    public final void m37275H() {
        mo36698h();
        m36686j();
        if (this.f31753a.m36899m()) {
            C10433e7 c10433e7 = this.f31753a;
            C10521k c10521kM36904w = c10433e7.m36904w();
            c10521kM36904w.f31753a.mo36889c();
            Boolean boolM37144J = c10521kM36904w.m37144J("google_analytics_deferred_deep_link_enabled");
            if (boolM37144J != null && boolM37144J.booleanValue()) {
                c10433e7.mo36887a().m37587v().m37556a("Deferred Deep Link feature enabled.");
                c10433e7.mo36888b().m36705t(new Runnable() { // from class: com.google.android.gms.measurement.internal.ia
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f31818a.m37273F();
                    }
                });
            }
            this.f31753a.m36881J().m37384s();
            this.f31983s = false;
            C10496i6 c10496i6M36905x = c10433e7.m36905x();
            c10496i6M36905x.mo36698h();
            String string = c10496i6M36905x.m37080p().getString("previous_os_version", null);
            c10496i6M36905x.f31753a.m36882K().m37092l();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = c10496i6M36905x.m37080p().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            c10433e7.m36882K().m37092l();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            m37318t("auto", "_ou", bundle);
        }
    }

    /* renamed from: I */
    public final void m37276I(InterfaceC10610p8 interfaceC10610p8) {
        InterfaceC10610p8 interfaceC10610p82;
        mo36698h();
        m36686j();
        if (interfaceC10610p8 != null && interfaceC10610p8 != (interfaceC10610p82 = this.f31968d)) {
            AbstractC13910m.m49340q(interfaceC10610p82 == null, "EventInterceptor already set.");
        }
        this.f31968d = interfaceC10610p8;
    }

    /* renamed from: J */
    public final void m37277J(InterfaceC10626q8 interfaceC10626q8) {
        m36686j();
        AbstractC13910m.m49335l(interfaceC10626q8);
        if (this.f31969e.add(interfaceC10626q8)) {
            return;
        }
        this.f31753a.mo36887a().m37583r().m37556a("OnEventListener already registered");
    }

    /* renamed from: K */
    public final void m37278K(InterfaceC10626q8 interfaceC10626q8) {
        m36686j();
        AbstractC13910m.m49335l(interfaceC10626q8);
        if (this.f31969e.remove(interfaceC10626q8)) {
            return;
        }
        this.f31753a.mo36887a().m37583r().m37556a("OnEventListener had not been registered");
    }

    /* renamed from: L */
    public final int m37279L(String str) {
        AbstractC13910m.m49329f(str);
        this.f31753a.m36904w();
        return 25;
    }

    /* renamed from: M */
    public final void m37280M(Bundle bundle) {
        m37281N(bundle, this.f31753a.mo36891e().currentTimeMillis());
    }

    /* renamed from: N */
    public final void m37281N(Bundle bundle, long j11) {
        AbstractC13910m.m49335l(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString(CommonUrlParts.APP_ID))) {
            this.f31753a.mo36887a().m37583r().m37556a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove(CommonUrlParts.APP_ID);
        AbstractC13910m.m49335l(bundle2);
        AbstractC10530k8.m37168b(bundle2, CommonUrlParts.APP_ID, String.class, null);
        AbstractC10530k8.m37168b(bundle2, AerWebViewHeaders.HEADER_KEY_ORIGIN, String.class, null);
        AbstractC10530k8.m37168b(bundle2, "name", String.class, null);
        AbstractC10530k8.m37168b(bundle2, "value", Object.class, null);
        AbstractC10530k8.m37168b(bundle2, "trigger_event_name", String.class, null);
        AbstractC10530k8.m37168b(bundle2, "trigger_timeout", Long.class, 0L);
        AbstractC10530k8.m37168b(bundle2, "timed_out_event_name", String.class, null);
        AbstractC10530k8.m37168b(bundle2, "timed_out_event_params", Bundle.class, null);
        AbstractC10530k8.m37168b(bundle2, "triggered_event_name", String.class, null);
        AbstractC10530k8.m37168b(bundle2, "triggered_event_params", Bundle.class, null);
        AbstractC10530k8.m37168b(bundle2, "time_to_live", Long.class, 0L);
        AbstractC10530k8.m37168b(bundle2, "expired_event_name", String.class, null);
        AbstractC10530k8.m37168b(bundle2, "expired_event_params", Bundle.class, null);
        AbstractC13910m.m49329f(bundle2.getString("name"));
        AbstractC13910m.m49329f(bundle2.getString(AerWebViewHeaders.HEADER_KEY_ORIGIN));
        AbstractC13910m.m49335l(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j11);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        C10433e7 c10433e7 = this.f31753a;
        if (c10433e7.m36874C().m37457y0(string) != 0) {
            c10433e7.mo36887a().m37580o().m37557b("Invalid conditional user property name", c10433e7.m36875D().m37263c(string));
            return;
        }
        if (c10433e7.m36874C().m37456y(string, obj) != 0) {
            c10433e7.mo36887a().m37580o().m37558c("Invalid conditional user property value", c10433e7.m36875D().m37263c(string), obj);
            return;
        }
        Object objM37458z = c10433e7.m36874C().m37458z(string, obj);
        if (objM37458z == null) {
            c10433e7.mo36887a().m37580o().m37558c("Unable to normalize conditional user property value", c10433e7.m36875D().m37263c(string), obj);
            return;
        }
        AbstractC10530k8.m37167a(bundle2, objM37458z);
        long j12 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            c10433e7.m36904w();
            if (j12 > 15552000000L || j12 < 1) {
                c10433e7.mo36887a().m37580o().m37558c("Invalid conditional user property timeout", c10433e7.m36875D().m37263c(string), Long.valueOf(j12));
                return;
            }
        }
        long j13 = bundle2.getLong("time_to_live");
        c10433e7.m36904w();
        if (j13 > 15552000000L || j13 < 1) {
            c10433e7.mo36887a().m37580o().m37558c("Invalid conditional user property time to live", c10433e7.m36875D().m37263c(string), Long.valueOf(j13));
        } else {
            c10433e7.mo36888b().m36705t(new RunnableC10499i9(this, bundle2));
        }
    }

    /* renamed from: O */
    public final void m37282O(String str, String str2, Bundle bundle) {
        C10433e7 c10433e7 = this.f31753a;
        long jCurrentTimeMillis = c10433e7.mo36891e().currentTimeMillis();
        AbstractC13910m.m49329f(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        c10433e7.mo36888b().m36705t(new RunnableC10515j9(this, bundle2));
    }

    /* renamed from: P */
    public final ArrayList m37283P(String str, String str2) {
        C10433e7 c10433e7 = this.f31753a;
        if (c10433e7.mo36888b().m36701p()) {
            c10433e7.mo36887a().m37580o().m37556a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        c10433e7.mo36889c();
        if (C10441f.m36931a()) {
            c10433e7.mo36887a().m37580o().m37556a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f31753a.mo36888b().m36706u(atomicReference, 5000L, "get conditional user properties", new RunnableC10531k9(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return C10616pe.m37399h0(list);
        }
        c10433e7.mo36887a().m37580o().m37557b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    /* renamed from: Q */
    public final String m37284Q() {
        C10724wa c10724waM36921u = this.f31753a.m36880I().m36921u();
        if (c10724waM36921u != null) {
            return c10724waM36921u.f32289a;
        }
        return null;
    }

    /* renamed from: R */
    public final String m37285R() {
        C10724wa c10724waM36921u = this.f31753a.m36880I().m36921u();
        if (c10724waM36921u != null) {
            return c10724waM36921u.f32290b;
        }
        return null;
    }

    /* renamed from: S */
    public final /* synthetic */ void m37286S(SharedPreferences sharedPreferences, String str) {
        C10433e7 c10433e7 = this.f31753a;
        if (!c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32374a1)) {
            if (Objects.equals(str, "IABTCF_TCString")) {
                c10433e7.mo36887a().m37588w().m37556a("IABTCF_TCString change picked up in listener.");
                ((AbstractC10697v) AbstractC13910m.m49335l(this.f31986v)).m37594b(500L);
                return;
            }
            return;
        }
        if (Objects.equals(str, "IABTCF_TCString") || Objects.equals(str, "IABTCF_gdprApplies") || Objects.equals(str, "IABTCF_EnableAdvertiserConsentMode")) {
            c10433e7.mo36887a().m37588w().m37556a("IABTCF_TCString change picked up in listener.");
            ((AbstractC10697v) AbstractC13910m.m49335l(this.f31986v)).m37594b(500L);
        }
    }

    /* renamed from: T */
    public final /* synthetic */ void m37287T(Bundle bundle) {
        Bundle bundle2;
        int i11;
        if (bundle.isEmpty()) {
            bundle2 = bundle;
        } else {
            C10433e7 c10433e7 = this.f31753a;
            bundle2 = new Bundle(c10433e7.m36905x().f31809z.m36864a());
            Iterator<String> it = bundle.keySet().iterator();
            while (true) {
                i11 = 0;
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                Object obj = bundle.get(next);
                if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                    if (c10433e7.m36874C().m37407B0(obj)) {
                        c10433e7.m36874C().m37406B(this.f31987w, null, 27, null, null, 0);
                    }
                    c10433e7.mo36887a().m37585t().m37558c("Invalid default event parameter type. Name, value", next, obj);
                } else if (C10616pe.m37396N(next)) {
                    c10433e7.mo36887a().m37585t().m37557b("Invalid default event parameter name. Name", next);
                } else if (obj == null) {
                    bundle2.remove(next);
                } else if (c10433e7.m36874C().m37408C0("param", next, c10433e7.m36904w().m37163x(null, false), obj)) {
                    c10433e7.m36874C().m37404A(bundle2, next, obj);
                }
            }
            c10433e7.m36874C();
            int iM37161v = c10433e7.m36904w().m37161v();
            if (bundle2.size() > iM37161v) {
                for (String str : new TreeSet(bundle2.keySet())) {
                    i11++;
                    if (i11 > iM37161v) {
                        bundle2.remove(str);
                    }
                }
                c10433e7.m36874C().m37406B(this.f31987w, null, 26, null, null, 0);
                c10433e7.mo36887a().m37585t().m37556a("Too many default event parameters set. Discarding beyond event parameter limit");
            }
        }
        C10433e7 c10433e72 = this.f31753a;
        c10433e72.m36905x().f31809z.m36865b(bundle2);
        if (!bundle.isEmpty() || c10433e72.m36904w().m37142H(null, AbstractC10734x4.f32367X0)) {
            this.f31753a.m36881J().m37387v(bundle2);
        }
    }

    /* renamed from: U */
    public final /* synthetic */ void m37288U(int i11) {
        if (this.f31975k == null) {
            this.f31975k = new C10738x8(this, this.f31753a);
        }
        this.f31975k.m37594b(i11 * 1000);
    }

    /* renamed from: V */
    public final /* synthetic */ void m37289V(Boolean bool, boolean z11) {
        m37298e0(bool, true);
    }

    /* renamed from: W */
    public final /* synthetic */ void m37290W(C10546l8 c10546l8, long j11, boolean z11, boolean z12) {
        mo36698h();
        m36686j();
        C10433e7 c10433e7 = this.f31753a;
        C10546l8 c10546l8M37087w = c10433e7.m36905x().m37087w();
        if (j11 <= this.f31981q && C10546l8.m37197u(c10546l8M37087w.m37198b(), c10546l8.m37198b())) {
            c10433e7.mo36887a().m37586u().m37557b("Dropped out-of-date consent setting, proposed settings", c10546l8);
            return;
        }
        C10496i6 c10496i6M36905x = c10433e7.m36905x();
        C10433e7 c10433e72 = c10496i6M36905x.f31753a;
        c10496i6M36905x.mo36698h();
        int iM37198b = c10546l8.m37198b();
        if (!c10496i6M36905x.m37086v(iM37198b)) {
            c10433e7.mo36887a().m37586u().m37557b("Lower precedence consent source ignored, proposed source", Integer.valueOf(c10546l8.m37198b()));
            return;
        }
        C10433e7 c10433e73 = this.f31753a;
        SharedPreferences.Editor editorEdit = c10496i6M36905x.m37080p().edit();
        editorEdit.putString("consent_settings", c10546l8.m37201l());
        editorEdit.putInt("consent_source", iM37198b);
        editorEdit.apply();
        c10433e7.mo36887a().m37588w().m37557b("Setting storage consent(FE)", c10546l8);
        this.f31981q = j11;
        if (c10433e73.m36881J().m37346D()) {
            c10433e73.m36881J().m37367Z(z11);
        } else {
            c10433e73.m36881J().m37366Y(z11);
        }
        if (z12) {
            c10433e73.m36881J().m37382q(new AtomicReference());
        }
    }

    /* renamed from: Y */
    public final /* synthetic */ void m37292Y(boolean z11) {
        this.f31973i = false;
    }

    /* renamed from: Z */
    public final /* synthetic */ int m37293Z() {
        return this.f31974j;
    }

    /* renamed from: a0 */
    public final /* synthetic */ void m37294a0(int i11) {
        this.f31974j = i11;
    }

    /* renamed from: b0 */
    public final /* synthetic */ AbstractC10697v m37295b0() {
        return this.f31984t;
    }

    /* renamed from: c0 */
    public final /* synthetic */ int m37296c0(Throwable th2) {
        String message = th2.getMessage();
        this.f31978n = false;
        if (message == null) {
            return 2;
        }
        if (!(th2 instanceof IllegalStateException) && !message.contains("garbage collected") && !th2.getClass().getSimpleName().equals("ServiceUnavailableException")) {
            return (!(th2 instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) ? 2 : 3;
        }
        if (!message.contains("Background")) {
            return 1;
        }
        this.f31978n = true;
        return 1;
    }

    /* renamed from: d0 */
    public final zzlq m37297d0(final zzol zzolVar) throws MalformedURLException {
        try {
            URL url = new URI(zzolVar.f32561c).toURL();
            final AtomicReference atomicReference = new AtomicReference();
            String strM37071s = this.f31753a.m36883L().m37071s();
            C10433e7 c10433e7 = this.f31753a;
            C10655s5 c10655s5M37588w = c10433e7.mo36887a().m37588w();
            Long lValueOf = Long.valueOf(zzolVar.f32559a);
            c10655s5M37588w.m37559d("[sgtm] Uploading data from app. row_id, url, uncompressed size", lValueOf, zzolVar.f32561c, Integer.valueOf(zzolVar.f32560b.length));
            if (!TextUtils.isEmpty(zzolVar.f32565g)) {
                c10433e7.mo36887a().m37588w().m37558c("[sgtm] Uploading data from app. row_id", lValueOf, zzolVar.f32565g);
            }
            HashMap map = new HashMap();
            Bundle bundle = zzolVar.f32562d;
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (!TextUtils.isEmpty(string)) {
                    map.put(str, string);
                }
            }
            C10660sa c10660saM36877F = c10433e7.m36877F();
            byte[] bArr = zzolVar.f32560b;
            InterfaceC10612pa interfaceC10612pa = new InterfaceC10612pa() { // from class: com.google.android.gms.measurement.internal.z9
                /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
                /* JADX WARN: Removed duplicated region for block: B:13:0x0065  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
                @Override // com.google.android.gms.measurement.internal.InterfaceC10612pa
                /* renamed from: a */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final /* synthetic */ void mo36855a(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map r11) {
                    /*
                        r6 = this;
                        com.google.android.gms.measurement.internal.na r7 = r6.f32521a
                        r7.mo36698h()
                        com.google.android.gms.measurement.internal.zzol r10 = r3
                        r11 = 200(0xc8, float:2.8E-43)
                        if (r8 == r11) goto L15
                        r11 = 204(0xcc, float:2.86E-43)
                        if (r8 == r11) goto L15
                        r11 = 304(0x130, float:4.26E-43)
                        if (r8 != r11) goto L2f
                        r8 = 304(0x130, float:4.26E-43)
                    L15:
                        if (r9 != 0) goto L2f
                        com.google.android.gms.measurement.internal.e7 r8 = r7.f31753a
                        com.google.android.gms.measurement.internal.u5 r8 = r8.mo36887a()
                        com.google.android.gms.measurement.internal.s5 r8 = r8.m37588w()
                        long r0 = r10.f32559a
                        java.lang.Long r9 = java.lang.Long.valueOf(r0)
                        java.lang.String r11 = "[sgtm] Upload succeeded for row_id"
                        r8.m37557b(r11, r9)
                        com.google.android.gms.measurement.internal.zzlq r8 = com.google.android.gms.measurement.internal.zzlq.SUCCESS
                        goto L6a
                    L2f:
                        com.google.android.gms.measurement.internal.e7 r11 = r7.f31753a
                        com.google.android.gms.measurement.internal.u5 r11 = r11.mo36887a()
                        com.google.android.gms.measurement.internal.s5 r11 = r11.m37583r()
                        long r0 = r10.f32559a
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
                        java.lang.String r2 = "[sgtm] Upload failed for row_id. response, exception"
                        r11.m37559d(r2, r0, r1, r9)
                        com.google.android.gms.measurement.internal.w4 r9 = com.google.android.gms.measurement.internal.AbstractC10734x4.f32423u
                        r11 = 0
                        java.lang.Object r9 = r9.m37656b(r11)
                        java.lang.String r9 = (java.lang.String) r9
                        java.lang.String r11 = ","
                        java.lang.String[] r9 = r9.split(r11)
                        java.util.List r9 = java.util.Arrays.asList(r9)
                        java.lang.String r8 = java.lang.String.valueOf(r8)
                        boolean r8 = r9.contains(r8)
                        if (r8 == 0) goto L68
                        com.google.android.gms.measurement.internal.zzlq r8 = com.google.android.gms.measurement.internal.zzlq.BACKOFF
                        goto L6a
                    L68:
                        com.google.android.gms.measurement.internal.zzlq r8 = com.google.android.gms.measurement.internal.zzlq.FAILURE
                    L6a:
                        java.util.concurrent.atomic.AtomicReference r9 = r2
                        com.google.android.gms.measurement.internal.e7 r11 = r7.f31753a
                        com.google.android.gms.measurement.internal.oc r11 = r11.m36881J()
                        com.google.android.gms.measurement.internal.zzaf r0 = new com.google.android.gms.measurement.internal.zzaf
                        long r1 = r10.f32559a
                        int r3 = r8.zza()
                        long r4 = r10.f32564f
                        r0.<init>(r1, r3, r4)
                        r11.m37378k0(r0)
                        com.google.android.gms.measurement.internal.e7 r7 = r7.f31753a
                        com.google.android.gms.measurement.internal.u5 r7 = r7.mo36887a()
                        com.google.android.gms.measurement.internal.s5 r7 = r7.m37588w()
                        java.lang.Long r10 = java.lang.Long.valueOf(r1)
                        java.lang.String r11 = "[sgtm] Updated status for row_id"
                        r7.m37558c(r11, r10, r8)
                        monitor-enter(r9)
                        r9.set(r8)     // Catch: java.lang.Throwable -> L9e
                        r9.notifyAll()     // Catch: java.lang.Throwable -> L9e
                        monitor-exit(r9)     // Catch: java.lang.Throwable -> L9e
                        return
                    L9e:
                        r0 = move-exception
                        r7 = r0
                        monitor-exit(r9)     // Catch: java.lang.Throwable -> L9e
                        throw r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10770z9.mo36855a(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
                }
            };
            c10660saM36877F.m37092l();
            AbstractC13910m.m49335l(url);
            AbstractC13910m.m49335l(bArr);
            AbstractC13910m.m49335l(interfaceC10612pa);
            c10660saM36877F.f31753a.mo36888b().m36708w(new RunnableC10644ra(c10660saM36877F, strM37071s, url, bArr, map, interfaceC10612pa));
            try {
                C10433e7 c10433e72 = c10433e7.m36874C().f31753a;
                long jCurrentTimeMillis = c10433e72.mo36891e().currentTimeMillis() + 60000;
                synchronized (atomicReference) {
                    for (long jCurrentTimeMillis2 = 60000; atomicReference.get() == null && jCurrentTimeMillis2 > 0; jCurrentTimeMillis2 = jCurrentTimeMillis - c10433e72.mo36891e().currentTimeMillis()) {
                        try {
                            atomicReference.wait(jCurrentTimeMillis2);
                        } finally {
                        }
                    }
                }
            } catch (InterruptedException unused) {
                this.f31753a.mo36887a().m37583r().m37556a("[sgtm] Interrupted waiting for uploading batch");
            }
            return atomicReference.get() == null ? zzlq.UNKNOWN : (zzlq) atomicReference.get();
        } catch (MalformedURLException | URISyntaxException e11) {
            this.f31753a.mo36887a().m37580o().m37559d("[sgtm] Bad upload url for row_id", zzolVar.f32561c, Long.valueOf(zzolVar.f32559a), e11);
            return zzlq.FAILURE;
        }
    }

    /* renamed from: e0 */
    public final void m37298e0(Boolean bool, boolean z11) {
        mo36698h();
        m36686j();
        C10433e7 c10433e7 = this.f31753a;
        c10433e7.mo36887a().m37587v().m37557b("Setting app measurement enabled (FE)", bool);
        c10433e7.m36905x().m37083s(bool);
        if (z11) {
            C10496i6 c10496i6M36905x = c10433e7.m36905x();
            C10433e7 c10433e72 = c10496i6M36905x.f31753a;
            c10496i6M36905x.mo36698h();
            SharedPreferences.Editor editorEdit = c10496i6M36905x.m37080p().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.f31753a.m36896j() || !(bool == null || bool.booleanValue())) {
            m37291X();
        }
    }

    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final void m37291X() {
        C10580na c10580na;
        mo36698h();
        C10433e7 c10433e7 = this.f31753a;
        String strM37057a = c10433e7.m36905x().f31797n.m37057a();
        if (strM37057a == null) {
            c10580na = this;
        } else if ("unset".equals(strM37057a)) {
            c10580na = this;
            c10580na.m37269B("app", "_npa", null, c10433e7.mo36891e().currentTimeMillis());
        } else {
            m37269B("app", "_npa", Long.valueOf(true != MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(strM37057a) ? 0L : 1L), c10433e7.mo36891e().currentTimeMillis());
            c10580na = this;
        }
        if (!c10580na.f31753a.m36893g() || !c10580na.f31983s) {
            c10433e7.mo36887a().m37587v().m37556a("Updating Scion state (FE)");
            c10580na.f31753a.m36881J().m37365X();
        } else {
            c10433e7.mo36887a().m37587v().m37556a("Recording app launch after enabling measurement for the first time (FE)");
            m37275H();
            c10580na.f31753a.m36907z().f31702e.m36935a();
            c10433e7.mo36888b().m36705t(new RunnableC10769z8(this));
        }
    }

    /* renamed from: g0 */
    public final void m37300g0() {
        C10433e7 c10433e7 = this.f31753a;
        if (!(c10433e7.mo36890d().getApplicationContext() instanceof Application) || this.f31967c == null) {
            return;
        }
        ((Application) c10433e7.mo36890d().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f31967c);
    }

    /* renamed from: h0 */
    public final Boolean m37301h0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.f31753a.mo36888b().m36706u(atomicReference, 15000L, "boolean test flag value", new RunnableC10451f9(this, atomicReference));
    }

    /* renamed from: i0 */
    public final String m37302i0() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.f31753a.mo36888b().m36706u(atomicReference, 15000L, "String test flag value", new RunnableC10595o9(this, atomicReference));
    }

    /* renamed from: j0 */
    public final Long m37303j0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.f31753a.mo36888b().m36706u(atomicReference, 15000L, "long test flag value", new RunnableC10611p9(this, atomicReference));
    }

    /* renamed from: k0 */
    public final Integer m37304k0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.f31753a.mo36888b().m36706u(atomicReference, 15000L, "int test flag value", new RunnableC10627q9(this, atomicReference));
    }

    /* renamed from: l0 */
    public final Double m37305l0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.f31753a.mo36888b().m36706u(atomicReference, 15000L, "double test flag value", new RunnableC10643r9(this, atomicReference));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10367a5
    /* renamed from: m */
    public final boolean mo36689m() {
        return false;
    }

    /* renamed from: m0 */
    public final void m37306m0(Boolean bool) {
        m36686j();
        this.f31753a.mo36888b().m36705t(new RunnableC10659s9(this, bool));
    }

    /* renamed from: n0 */
    public final void m37307n0(Bundle bundle, int i11, long j11) {
        Object obj;
        String string;
        m36686j();
        C10546l8 c10546l8 = C10546l8.f31906c;
        zzjj[] zzjjVarArrZzb = zzji.STORAGE.zzb();
        int length = zzjjVarArrZzb.length;
        int i12 = 0;
        while (true) {
            obj = null;
            if (i12 >= length) {
                break;
            }
            String str = zzjjVarArrZzb[i12].zze;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i12++;
        }
        if (obj != null) {
            C10433e7 c10433e7 = this.f31753a;
            c10433e7.mo36887a().m37585t().m37557b("Ignoring invalid consent setting", obj);
            c10433e7.mo36887a().m37585t().m37556a("Valid consent values are 'granted', 'denied'");
        }
        boolean zM36701p = this.f31753a.mo36888b().m36701p();
        C10546l8 c10546l8M37190e = C10546l8.m37190e(bundle, i11);
        if (c10546l8M37190e.m37199c()) {
            m37311p0(c10546l8M37190e, zM36701p);
        }
        C10713w c10713wM37645h = C10713w.m37645h(bundle, i11);
        if (c10713wM37645h.m37649d()) {
            m37309o0(c10713wM37645h, zM36701p);
        }
        Boolean boolM37646i = C10713w.m37646i(bundle);
        if (boolM37646i != null) {
            String str2 = i11 == -30 ? "tcf" : "app";
            if (zM36701p) {
                m37269B(str2, "allow_personalized_ads", boolM37646i.toString(), j11);
            } else {
                m37328z(str2, "allow_personalized_ads", boolM37646i.toString(), false, j11);
            }
        }
    }

    /* renamed from: o */
    public final void m37308o(C10546l8 c10546l8) {
        mo36698h();
        boolean z11 = (c10546l8.m37203o(zzjj.ANALYTICS_STORAGE) && c10546l8.m37203o(zzjj.AD_STORAGE)) || this.f31753a.m36881J().m37345C();
        C10433e7 c10433e7 = this.f31753a;
        if (z11 != c10433e7.m36896j()) {
            c10433e7.m36895i(z11);
            C10496i6 c10496i6M36905x = this.f31753a.m36905x();
            C10433e7 c10433e72 = c10496i6M36905x.f31753a;
            c10496i6M36905x.mo36698h();
            Boolean boolValueOf = c10496i6M36905x.m37080p().contains("measurement_enabled_from_api") ? Boolean.valueOf(c10496i6M36905x.m37080p().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z11 || boolValueOf == null || boolValueOf.booleanValue()) {
                m37298e0(Boolean.valueOf(z11), false);
            }
        }
    }

    /* renamed from: o0 */
    public final void m37309o0(C10713w c10713w, boolean z11) {
        RunnableC10675t9 runnableC10675t9 = new RunnableC10675t9(this, c10713w);
        if (!z11) {
            this.f31753a.mo36888b().m36705t(runnableC10675t9);
        } else {
            mo36698h();
            runnableC10675t9.run();
        }
    }

    /* renamed from: p */
    public final void m37310p(String str, String str2, Bundle bundle) {
        m37312q(str, str2, bundle, true, true, this.f31753a.mo36891e().currentTimeMillis());
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:56:0x00d0
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* renamed from: p0 */
    public final void m37311p0(com.google.android.gms.measurement.internal.C10546l8 r10, boolean r11) {
        /*
            r9 = this;
            r9.m36686j()
            int r0 = r10.m37198b()
            r1 = -10
            if (r0 == r1) goto L2a
            com.google.android.gms.measurement.internal.zzjh r2 = r10.m37204p()
            com.google.android.gms.measurement.internal.zzjh r3 = com.google.android.gms.measurement.internal.zzjh.UNINITIALIZED
            if (r2 != r3) goto L2a
            com.google.android.gms.measurement.internal.zzjh r2 = r10.m37205q()
            if (r2 == r3) goto L1a
            goto L2a
        L1a:
            com.google.android.gms.measurement.internal.e7 r10 = r9.f31753a
            com.google.android.gms.measurement.internal.u5 r10 = r10.mo36887a()
            com.google.android.gms.measurement.internal.s5 r10 = r10.m37585t()
            java.lang.String r11 = "Ignoring empty consent settings"
            r10.m37556a(r11)
            return
        L2a:
            java.lang.Object r2 = r9.f31972h
            monitor-enter(r2)
            com.google.android.gms.measurement.internal.l8 r3 = r9.f31979o     // Catch: java.lang.Throwable -> Lcb
            int r3 = r3.m37198b()     // Catch: java.lang.Throwable -> Lcb
            boolean r3 = com.google.android.gms.measurement.internal.C10546l8.m37197u(r0, r3)     // Catch: java.lang.Throwable -> Lcb
            r4 = 0
            if (r3 == 0) goto L64
            com.google.android.gms.measurement.internal.l8 r3 = r9.f31979o     // Catch: java.lang.Throwable -> L53
            boolean r3 = r10.m37206r(r3)     // Catch: java.lang.Throwable -> L53
            com.google.android.gms.measurement.internal.zzjj r5 = com.google.android.gms.measurement.internal.zzjj.ANALYTICS_STORAGE     // Catch: java.lang.Throwable -> L53
            boolean r6 = r10.m37203o(r5)     // Catch: java.lang.Throwable -> L53
            r7 = 1
            if (r6 == 0) goto L58
            com.google.android.gms.measurement.internal.l8 r6 = r9.f31979o     // Catch: java.lang.Throwable -> L53
            boolean r5 = r6.m37203o(r5)     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L58
            r4 = 1
            goto L58
        L53:
            r0 = move-exception
            r10 = r0
            r4 = r9
            goto Lce
        L58:
            com.google.android.gms.measurement.internal.l8 r5 = r9.f31979o     // Catch: java.lang.Throwable -> L53
            com.google.android.gms.measurement.internal.l8 r10 = r10.m37208t(r5)     // Catch: java.lang.Throwable -> L53
            r9.f31979o = r10     // Catch: java.lang.Throwable -> L53
            r8 = r4
            r4 = 1
        L62:
            r5 = r10
            goto L67
        L64:
            r3 = 0
            r8 = 0
            goto L62
        L67:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lcb
            if (r4 != 0) goto L7a
            com.google.android.gms.measurement.internal.e7 r10 = r9.f31753a
            com.google.android.gms.measurement.internal.u5 r10 = r10.mo36887a()
            com.google.android.gms.measurement.internal.s5 r10 = r10.m37586u()
            java.lang.String r11 = "Ignoring lower-priority consent settings, proposed settings"
            r10.m37557b(r11, r5)
            return
        L7a:
            java.util.concurrent.atomic.AtomicLong r10 = r9.f31980p
            long r6 = r10.getAndIncrement()
            if (r3 == 0) goto La1
            java.util.concurrent.atomic.AtomicReference r10 = r9.f31971g
            r0 = 0
            r10.set(r0)
            com.google.android.gms.measurement.internal.u9 r3 = new com.google.android.gms.measurement.internal.u9
            r4 = r9
            r3.<init>(r4, r5, r6, r8)
            if (r11 == 0) goto L97
            r9.mo36698h()
            r3.run()
            return
        L97:
            com.google.android.gms.measurement.internal.e7 r10 = r4.f31753a
            com.google.android.gms.measurement.internal.a7 r10 = r10.mo36888b()
            r10.m36707v(r3)
            return
        La1:
            r4 = r9
            com.google.android.gms.measurement.internal.v9 r3 = new com.google.android.gms.measurement.internal.v9
            r3.<init>(r4, r5, r6, r8)
            if (r11 == 0) goto Lb0
            r9.mo36698h()
            r3.run()
            return
        Lb0:
            r10 = 30
            if (r0 == r10) goto Lc1
            if (r0 != r1) goto Lb7
            goto Lc1
        Lb7:
            com.google.android.gms.measurement.internal.e7 r10 = r4.f31753a
            com.google.android.gms.measurement.internal.a7 r10 = r10.mo36888b()
            r10.m36705t(r3)
            return
        Lc1:
            com.google.android.gms.measurement.internal.e7 r10 = r4.f31753a
            com.google.android.gms.measurement.internal.a7 r10 = r10.mo36888b()
            r10.m36707v(r3)
            return
        Lcb:
            r0 = move-exception
            r4 = r9
        Lcd:
            r10 = r0
        Lce:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld0
            throw r10
        Ld0:
            r0 = move-exception
            goto Lcd
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10580na.m37311p0(com.google.android.gms.measurement.internal.l8, boolean):void");
    }

    /* renamed from: q */
    public final void m37312q(String str, String str2, Bundle bundle, boolean z11, boolean z12, long j11) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (Objects.equals(str2, "screen_view")) {
            this.f31753a.m36880I().m36919s(bundle2, j11);
            return;
        }
        boolean z13 = !z12 || this.f31968d == null || C10616pe.m37396N(str2);
        if (str == null) {
            str = "app";
        }
        m37326x(str, str2, j11, bundle2, z12, z13, z11, null);
    }

    /* renamed from: q0 */
    public final void m37313q0(Runnable runnable) throws MalformedURLException {
        m36686j();
        C10433e7 c10433e7 = this.f31753a;
        if (c10433e7.mo36888b().m36701p()) {
            c10433e7.mo36887a().m37580o().m37556a("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        if (c10433e7.mo36888b().m36702q()) {
            c10433e7.mo36887a().m37580o().m37556a("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        c10433e7.mo36889c();
        if (C10441f.m36931a()) {
            c10433e7.mo36887a().m37580o().m37556a("Cannot retrieve and upload batches from main thread");
            return;
        }
        c10433e7.mo36887a().m37588w().m37556a("[sgtm] Started client-side batch upload work.");
        boolean z11 = false;
        int size = 0;
        int i11 = 0;
        while (!z11) {
            c10433e7.mo36887a().m37588w().m37556a("[sgtm] Getting upload batches from service (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            c10433e7.mo36888b().m36706u(atomicReference, 10000L, "[sgtm] Getting upload batches", new Runnable() { // from class: com.google.android.gms.measurement.internal.ja
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f31849a.f31753a.m36881J().m37377j0(atomicReference, zzon.m37711i(zzlr.SGTM_CLIENT));
                }
            });
            zzop zzopVar = (zzop) atomicReference.get();
            if (zzopVar == null) {
                break;
            }
            List list = zzopVar.f32567a;
            if (!list.isEmpty()) {
                c10433e7.mo36887a().m37588w().m37557b("[sgtm] Retrieved upload batches. count", Integer.valueOf(list.size()));
                size += list.size();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z11 = false;
                        break;
                    }
                    zzlq zzlqVarM37297d0 = m37297d0((zzol) it.next());
                    if (zzlqVarM37297d0 == zzlq.SUCCESS) {
                        i11++;
                    } else if (zzlqVarM37297d0 == zzlq.BACKOFF) {
                        z11 = true;
                        break;
                    }
                }
            } else {
                break;
            }
        }
        c10433e7.mo36887a().m37588w().m37558c("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(size), Integer.valueOf(i11));
        runnable.run();
    }

    /* renamed from: r */
    public final void m37314r() {
        C10433e7 c10433e7;
        C10487hd c10487hd;
        C10487hd c10487hd2;
        zzkp zzkpVar;
        mo36698h();
        C10433e7 c10433e72 = this.f31753a;
        c10433e72.mo36887a().m37587v().m37556a("Handle tcf update.");
        SharedPreferences sharedPreferencesM37081q = c10433e72.m36905x().m37081q();
        HashMap map = new HashMap();
        C10718w4 c10718w4 = AbstractC10734x4.f32374a1;
        if (((Boolean) c10718w4.m37656b(null)).booleanValue()) {
            ImmutableList immutableList = AbstractC10503id.f31826a;
            zzko zzkoVar = zzko.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            zzod zzodVar = zzod.CONSENT;
            Map.Entry entryM37252a = AbstractC10564ma.m37252a(zzkoVar, zzodVar);
            zzko zzkoVar2 = zzko.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
            zzod zzodVar2 = zzod.FLEXIBLE_LEGITIMATE_INTEREST;
            c10433e7 = c10433e72;
            ImmutableMap immutableMapOfEntries = ImmutableMap.ofEntries(entryM37252a, AbstractC10564ma.m37252a(zzkoVar2, zzodVar2), AbstractC10564ma.m37252a(zzko.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE, zzodVar), AbstractC10564ma.m37252a(zzko.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS, zzodVar), AbstractC10564ma.m37252a(zzko.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE, zzodVar2), AbstractC10564ma.m37252a(zzko.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, zzodVar2), AbstractC10564ma.m37252a(zzko.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, zzodVar2));
            ImmutableSet immutableSetM40966of = ImmutableSet.m40966of("CH");
            char[] cArr = new char[5];
            boolean zContains = sharedPreferencesM37081q.contains("IABTCF_TCString");
            int iM37100b = AbstractC10503id.m37100b(sharedPreferencesM37081q, "IABTCF_CmpSdkID");
            int iM37100b2 = AbstractC10503id.m37100b(sharedPreferencesM37081q, "IABTCF_PolicyVersion");
            int iM37100b3 = AbstractC10503id.m37100b(sharedPreferencesM37081q, "IABTCF_gdprApplies");
            int iM37100b4 = AbstractC10503id.m37100b(sharedPreferencesM37081q, "IABTCF_PurposeOneTreatment");
            int iM37100b5 = AbstractC10503id.m37100b(sharedPreferencesM37081q, "IABTCF_EnableAdvertiserConsentMode");
            String strM37099a = AbstractC10503id.m37099a(sharedPreferencesM37081q, "IABTCF_PublisherCC");
            ImmutableMap.C11413b c11413bBuilder = ImmutableMap.builder();
            AbstractC11593e1 it = immutableMapOfEntries.keySet().iterator();
            while (it.hasNext()) {
                zzko zzkoVar3 = (zzko) it.next();
                int iZza = zzkoVar3.zza();
                StringBuilder sb2 = new StringBuilder(String.valueOf(iZza).length() + 28);
                sb2.append("IABTCF_PublisherRestrictions");
                sb2.append(iZza);
                String strM37099a2 = AbstractC10503id.m37099a(sharedPreferencesM37081q, sb2.toString());
                if (TextUtils.isEmpty(strM37099a2) || strM37099a2.length() < 755) {
                    zzkpVar = zzkp.PURPOSE_RESTRICTION_UNDEFINED;
                } else {
                    int iDigit = Character.digit(strM37099a2.charAt(754), 10);
                    zzkpVar = (iDigit < 0 || iDigit > zzkp.values().length || iDigit == 0) ? zzkp.PURPOSE_RESTRICTION_NOT_ALLOWED : iDigit != 1 ? iDigit != 2 ? zzkp.PURPOSE_RESTRICTION_UNDEFINED : zzkp.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST : zzkp.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                }
                c11413bBuilder.mo40863d(zzkoVar3, zzkpVar);
            }
            ImmutableMap immutableMapMo40862b = c11413bBuilder.mo40862b();
            String strM37099a3 = AbstractC10503id.m37099a(sharedPreferencesM37081q, "IABTCF_PurposeConsents");
            String strM37099a4 = AbstractC10503id.m37099a(sharedPreferencesM37081q, "IABTCF_VendorConsents");
            boolean z11 = !TextUtils.isEmpty(strM37099a4) && strM37099a4.length() >= 755 && strM37099a4.charAt(754) == '1';
            String strM37099a5 = AbstractC10503id.m37099a(sharedPreferencesM37081q, "IABTCF_PurposeLegitimateInterests");
            String strM37099a6 = AbstractC10503id.m37099a(sharedPreferencesM37081q, "IABTCF_VendorLegitimateInterests");
            boolean z12 = !TextUtils.isEmpty(strM37099a6) && strM37099a6.length() >= 755 && strM37099a6.charAt(754) == '1';
            cArr[0] = '2';
            c10487hd = new C10487hd(AbstractC10503id.m37102d(immutableMapOfEntries, immutableMapMo40862b, immutableSetM40966of, cArr, iM37100b, iM37100b5, iM37100b3, iM37100b2, iM37100b4, strM37099a, strM37099a3, strM37099a5, z11, z12, zContains));
        } else {
            c10433e7 = c10433e72;
            String strM37099a7 = AbstractC10503id.m37099a(sharedPreferencesM37081q, "IABTCF_VendorConsents");
            if (!"".equals(strM37099a7) && strM37099a7.length() > 754) {
                map.put("GoogleConsent", String.valueOf(strM37099a7.charAt(754)));
            }
            int iM37100b6 = AbstractC10503id.m37100b(sharedPreferencesM37081q, "IABTCF_gdprApplies");
            if (iM37100b6 != -1) {
                map.put("gdprApplies", String.valueOf(iM37100b6));
            }
            int iM37100b7 = AbstractC10503id.m37100b(sharedPreferencesM37081q, "IABTCF_EnableAdvertiserConsentMode");
            if (iM37100b7 != -1) {
                map.put("EnableAdvertiserConsentMode", String.valueOf(iM37100b7));
            }
            int iM37100b8 = AbstractC10503id.m37100b(sharedPreferencesM37081q, "IABTCF_PolicyVersion");
            if (iM37100b8 != -1) {
                map.put("PolicyVersion", String.valueOf(iM37100b8));
            }
            String strM37099a8 = AbstractC10503id.m37099a(sharedPreferencesM37081q, "IABTCF_PurposeConsents");
            if (!"".equals(strM37099a8)) {
                map.put("PurposeConsents", strM37099a8);
            }
            int iM37100b9 = AbstractC10503id.m37100b(sharedPreferencesM37081q, "IABTCF_CmpSdkID");
            if (iM37100b9 != -1) {
                map.put("CmpSdkID", String.valueOf(iM37100b9));
            }
            c10487hd = new C10487hd(map);
        }
        c10433e7.mo36887a().m37588w().m37557b("Tcf preferences read", c10487hd);
        if (!c10433e7.m36904w().m37142H(null, c10718w4)) {
            if (c10433e7.m36905x().m37088x(c10487hd)) {
                Bundle bundleM37060b = c10487hd.m37060b();
                c10433e7.mo36887a().m37588w().m37557b("Consent generated from Tcf", bundleM37060b);
                if (bundleM37060b != Bundle.EMPTY) {
                    m37307n0(bundleM37060b, -30, c10433e7.mo36891e().currentTimeMillis());
                }
                Bundle bundle = new Bundle();
                bundle.putString("_tcfd", c10487hd.m37063e());
                m37318t("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        C10496i6 c10496i6M36905x = c10433e7.m36905x();
        c10496i6M36905x.mo36698h();
        String string = c10496i6M36905x.m37080p().getString("stored_tcf_param", "");
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(string)) {
            c10487hd2 = new C10487hd(map2);
        } else {
            for (String str : string.split(FixedSizeBlockingDeque.SEPERATOR_1)) {
                String[] strArrSplit = str.split("=");
                if (strArrSplit.length >= 2 && AbstractC10503id.f31826a.contains(strArrSplit[0])) {
                    map2.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            c10487hd2 = new C10487hd(map2);
        }
        if (c10433e7.m36905x().m37088x(c10487hd)) {
            Bundle bundleM37060b2 = c10487hd.m37060b();
            c10433e7.mo36887a().m37588w().m37557b("Consent generated from Tcf", bundleM37060b2);
            if (bundleM37060b2 != Bundle.EMPTY) {
                m37307n0(bundleM37060b2, -30, c10433e7.mo36891e().currentTimeMillis());
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_tcfm", c10487hd.m37062d(c10487hd2));
            bundle2.putString("_tcfd2", c10487hd.m37061c());
            bundle2.putString("_tcfd", c10487hd.m37063e());
            m37318t("auto", "_tcf", bundle2);
        }
    }

    /* renamed from: r0 */
    public final void m37315r0(long j11) {
        mo36698h();
        if (this.f31976l == null) {
            this.f31976l = new C10690u8(this, this.f31753a);
        }
        this.f31976l.m37594b(j11);
    }

    /* renamed from: s */
    public final void m37316s() {
        mo36698h();
        C10433e7 c10433e7 = this.f31753a;
        c10433e7.mo36887a().m37587v().m37556a("Register tcfPrefChangeListener.");
        if (this.f31985u == null) {
            this.f31986v = new C10403c9(this, this.f31753a);
            this.f31985u = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.measurement.internal.fa
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    this.f31670a.m37286S(sharedPreferences, str);
                }
            };
        }
        c10433e7.m36905x().m37081q().registerOnSharedPreferenceChangeListener(this.f31985u);
    }

    /* renamed from: s0 */
    public final void m37317s0() {
        mo36698h();
        AbstractC10697v abstractC10697v = this.f31976l;
        if (abstractC10697v != null) {
            abstractC10697v.m37596d();
        }
    }

    /* renamed from: t */
    public final void m37318t(String str, String str2, Bundle bundle) {
        mo36698h();
        m37320u(str, str2, this.f31753a.mo36891e().currentTimeMillis(), bundle);
    }

    /* renamed from: t0 */
    public final void m37319t0() {
        C9377je.m35061a();
        C10433e7 c10433e7 = this.f31753a;
        if (c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32355R0)) {
            if (c10433e7.mo36888b().m36701p()) {
                c10433e7.mo36887a().m37580o().m37556a("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            c10433e7.mo36889c();
            if (C10441f.m36931a()) {
                c10433e7.mo36887a().m37580o().m37556a("Cannot get trigger URIs from main thread");
                return;
            }
            m36686j();
            c10433e7.mo36887a().m37588w().m37556a("Getting trigger URIs (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            c10433e7.mo36888b().m36706u(atomicReference, 10000L, "get trigger URIs", new Runnable() { // from class: com.google.android.gms.measurement.internal.aa
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    C10580na c10580na = this.f31430a;
                    c10580na.f31753a.m36881J().m37376i0(atomicReference, c10580na.f31753a.m36905x().f31798o.m36864a());
                }
            });
            final List list = (List) atomicReference.get();
            if (list == null) {
                c10433e7.mo36887a().m37582q().m37556a("Timed out waiting for get trigger URIs");
            } else {
                c10433e7.mo36888b().m36705t(new Runnable() { // from class: com.google.android.gms.measurement.internal.ca
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        C10580na c10580na = this.f31534a;
                        c10580na.mo36698h();
                        if (Build.VERSION.SDK_INT < 30) {
                            return;
                        }
                        List<zzog> list2 = list;
                        SparseArray sparseArrayM37082r = c10580na.f31753a.m36905x().m37082r();
                        for (zzog zzogVar : list2) {
                            int i11 = zzogVar.f32558c;
                            if (!sparseArrayM37082r.contains(i11) || ((Long) sparseArrayM37082r.get(i11)).longValue() < zzogVar.f32557b) {
                                c10580na.m37323v0().add(zzogVar);
                            }
                        }
                        c10580na.m37325w0();
                    }
                });
            }
        }
    }

    /* renamed from: u */
    public final void m37320u(String str, String str2, long j11, Bundle bundle) {
        mo36698h();
        m37322v(str, str2, j11, bundle, true, this.f31968d == null || C10616pe.m37396N(str2), true, null);
    }

    /* renamed from: u0 */
    public final boolean m37321u0() {
        return this.f31978n;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x042d  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37322v(java.lang.String r23, java.lang.String r24, long r25, android.os.Bundle r27, boolean r28, boolean r29, boolean r30, java.lang.String r31) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10580na.m37322v(java.lang.String, java.lang.String, long, android.os.Bundle, boolean, boolean, boolean, java.lang.String):void");
    }

    /* renamed from: v0 */
    public final PriorityQueue m37323v0() {
        if (this.f31977m == null) {
            AbstractC10548la.m37209a();
            this.f31977m = AbstractC10532ka.m37169a(Comparator.CC.comparing(new Function() { // from class: com.google.android.gms.measurement.internal.da
                public /* synthetic */ Function andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return Long.valueOf(((zzog) obj).f32557b);
                }

                public /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }, new java.util.Comparator() { // from class: com.google.android.gms.measurement.internal.ea
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(Object obj, Object obj2) {
                    return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
                }
            }));
        }
        return this.f31977m;
    }

    /* renamed from: w */
    public final void m37324w(String str, String str2, Bundle bundle, String str3) {
        C10433e7.m36867q();
        m37326x("auto", str2, this.f31753a.mo36891e().currentTimeMillis(), bundle, false, true, true, str3);
    }

    /* renamed from: w0 */
    public final void m37325w0() {
        zzog zzogVar;
        mo36698h();
        this.f31978n = false;
        if (m37323v0().isEmpty() || this.f31973i || (zzogVar = (zzog) m37323v0().poll()) == null) {
            return;
        }
        C10433e7 c10433e7 = this.f31753a;
        MeasurementManagerFutures measurementManagerFuturesM37411H = c10433e7.m36874C().m37411H();
        if (measurementManagerFuturesM37411H != null) {
            this.f31973i = true;
            C10655s5 c10655s5M37588w = c10433e7.mo36887a().m37588w();
            String str = zzogVar.f32556a;
            c10655s5M37588w.m37557b("Registering trigger URI", str);
            InterfaceFutureC11769o interfaceFutureC11769oMo11524c = measurementManagerFuturesM37411H.mo11524c(Uri.parse(str));
            if (interfaceFutureC11769oMo11524c != null) {
                AbstractC11764j.m41912a(interfaceFutureC11769oMo11524c, new C10722w8(this, zzogVar), new ExecutorC10706v8(this));
            } else {
                this.f31973i = false;
                m37323v0().add(zzogVar);
            }
        }
    }

    /* renamed from: x */
    public final void m37326x(String str, String str2, long j11, Bundle bundle, boolean z11, boolean z12, boolean z13, String str3) {
        String[] strArr = C10616pe.f32048i;
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i11 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i11 < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i11];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i11] = new Bundle((Bundle) parcelable);
                        }
                        i11++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i11 < list.size()) {
                        Object obj2 = list.get(i11);
                        if (obj2 instanceof Bundle) {
                            list.set(i11, new Bundle((Bundle) obj2));
                        }
                        i11++;
                    }
                }
            }
        }
        this.f31753a.mo36888b().m36705t(new RunnableC10419d9(this, str, str2, j11, bundle2, z11, z12, z13, str3));
    }

    /* renamed from: y */
    public final void m37327y(String str, String str2, Object obj, boolean z11) {
        m37328z("auto", "_ldl", obj, true, this.f31753a.mo36891e().currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37328z(java.lang.String r17, java.lang.String r18, java.lang.Object r19, boolean r20, long r21) {
        /*
            r16 = this;
            r0 = r16
            r2 = r18
            r1 = r19
            r3 = 0
            r4 = 24
            if (r20 == 0) goto L17
            com.google.android.gms.measurement.internal.e7 r5 = r0.f31753a
            com.google.android.gms.measurement.internal.pe r5 = r5.m36874C()
            int r5 = r5.m37457y0(r2)
            r12 = r5
            goto L43
        L17:
            com.google.android.gms.measurement.internal.e7 r5 = r0.f31753a
            com.google.android.gms.measurement.internal.pe r5 = r5.m36874C()
            java.lang.String r6 = "user property"
            boolean r7 = r5.m37447t0(r6, r2)
            r8 = 6
            if (r7 != 0) goto L28
        L26:
            r12 = 6
            goto L43
        L28:
            java.lang.String[] r7 = com.google.android.gms.measurement.internal.AbstractC10594o8.f32014a
            r9 = 0
            boolean r7 = r5.m37451v0(r6, r7, r9, r2)
            if (r7 != 0) goto L36
            r5 = 15
            r12 = 15
            goto L43
        L36:
            com.google.android.gms.measurement.internal.e7 r7 = r5.f31753a
            r7.m36904w()
            boolean r5 = r5.m37453w0(r6, r4, r2)
            if (r5 != 0) goto L42
            goto L26
        L42:
            r12 = 0
        L43:
            r5 = 1
            if (r12 == 0) goto L6b
            com.google.android.gms.measurement.internal.e7 r1 = r0.f31753a
            com.google.android.gms.measurement.internal.pe r6 = r1.m36874C()
            r1.m36904w()
            java.lang.String r14 = r6.m37441q(r2, r4, r5)
            if (r2 == 0) goto L5b
            int r3 = r2.length()
            r15 = r3
            goto L5c
        L5b:
            r15 = 0
        L5c:
            com.google.android.gms.measurement.internal.e7 r1 = r0.f31753a
            com.google.android.gms.measurement.internal.oe r10 = r0.f31987w
            com.google.android.gms.measurement.internal.pe r9 = r1.m36874C()
            r11 = 0
            java.lang.String r13 = "_ev"
            r9.m37406B(r10, r11, r12, r13, r14, r15)
            return
        L6b:
            if (r17 != 0) goto L70
            java.lang.String r6 = "app"
            goto L72
        L70:
            r6 = r17
        L72:
            if (r1 == 0) goto Lbf
            com.google.android.gms.measurement.internal.e7 r7 = r0.f31753a
            com.google.android.gms.measurement.internal.pe r8 = r7.m36874C()
            int r12 = r8.m37456y(r2, r1)
            if (r12 == 0) goto Lae
            com.google.android.gms.measurement.internal.pe r6 = r7.m36874C()
            r7.m36904w()
            java.lang.String r14 = r6.m37441q(r2, r4, r5)
            boolean r2 = r1 instanceof java.lang.String
            if (r2 != 0) goto L96
            boolean r2 = r1 instanceof java.lang.CharSequence
            if (r2 == 0) goto L94
            goto L96
        L94:
            r15 = 0
            goto L9f
        L96:
            java.lang.String r1 = r1.toString()
            int r3 = r1.length()
            r15 = r3
        L9f:
            com.google.android.gms.measurement.internal.e7 r1 = r0.f31753a
            com.google.android.gms.measurement.internal.oe r10 = r0.f31987w
            com.google.android.gms.measurement.internal.pe r9 = r1.m36874C()
            r11 = 0
            java.lang.String r13 = "_ev"
            r9.m37406B(r10, r11, r12, r13, r14, r15)
            return
        Lae:
            com.google.android.gms.measurement.internal.pe r3 = r7.m36874C()
            java.lang.Object r5 = r3.m37458z(r2, r1)
            if (r5 == 0) goto Lbe
            r3 = r21
            r1 = r6
            r0.m37268A(r1, r2, r3, r5)
        Lbe:
            return
        Lbf:
            r1 = r6
            r5 = 0
            r0 = r16
            r2 = r18
            r3 = r21
            r0.m37268A(r1, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10580na.m37328z(java.lang.String, java.lang.String, java.lang.Object, boolean, long):void");
    }
}
