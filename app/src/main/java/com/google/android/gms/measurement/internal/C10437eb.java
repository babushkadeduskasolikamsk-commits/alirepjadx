package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzdf;
import d00.AbstractC13910m;
import java.util.Map;
import p315j$.util.Objects;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.measurement.internal.eb */
/* loaded from: classes5.dex */
public final class C10437eb extends AbstractC10367a5 {

    /* renamed from: c */
    public volatile C10724wa f31638c;

    /* renamed from: d */
    public volatile C10724wa f31639d;

    /* renamed from: e */
    public C10724wa f31640e;

    /* renamed from: f */
    public final Map f31641f;

    /* renamed from: g */
    public zzdf f31642g;

    /* renamed from: h */
    public volatile boolean f31643h;

    /* renamed from: i */
    public volatile C10724wa f31644i;

    /* renamed from: j */
    public C10724wa f31645j;

    /* renamed from: k */
    public boolean f31646k;

    /* renamed from: l */
    public final Object f31647l;

    public C10437eb(C10433e7 c10433e7) {
        super(c10433e7);
        this.f31647l = new Object();
        this.f31641f = new ConcurrentHashMap();
    }

    /* renamed from: A */
    public final /* synthetic */ void m36908A(Bundle bundle, C10724wa c10724wa, C10724wa c10724wa2, long j11) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        m36914G(c10724wa, c10724wa2, j11, true, this.f31753a.m36874C().m37446t(null, "screen_view", bundle, null, false));
    }

    /* renamed from: B */
    public final /* synthetic */ void m36909B(C10724wa c10724wa, C10724wa c10724wa2, long j11, boolean z11, Bundle bundle) {
        m36914G(c10724wa, c10724wa2, j11, z11, null);
    }

    /* renamed from: C */
    public final /* synthetic */ void m36910C(C10724wa c10724wa, boolean z11, long j11) {
        m36915o(c10724wa, false, j11);
    }

    /* renamed from: D */
    public final /* synthetic */ C10724wa m36911D() {
        return this.f31645j;
    }

    /* renamed from: E */
    public final /* synthetic */ void m36912E(C10724wa c10724wa) {
        this.f31645j = null;
    }

    /* renamed from: F */
    public final void m36913F(String str, C10724wa c10724wa, boolean z11) {
        C10724wa c10724wa2;
        C10724wa c10724wa3 = this.f31638c == null ? this.f31639d : this.f31638c;
        if (c10724wa.f32290b == null) {
            c10724wa2 = new C10724wa(c10724wa.f32289a, str != null ? m36918r(str, "Activity") : null, c10724wa.f32291c, c10724wa.f32293e, c10724wa.f32294f);
        } else {
            c10724wa2 = c10724wa;
        }
        this.f31639d = this.f31638c;
        this.f31638c = c10724wa2;
        C10433e7 c10433e7 = this.f31753a;
        c10433e7.mo36888b().m36705t(new RunnableC10756ya(this, c10724wa2, c10724wa3, c10433e7.mo36891e().elapsedRealtime(), z11));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b3  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m36914G(com.google.android.gms.measurement.internal.C10724wa r15, com.google.android.gms.measurement.internal.C10724wa r16, long r17, boolean r19, android.os.Bundle r20) {
        /*
            r14 = this;
            r0 = r15
            r1 = r16
            r2 = r17
            r4 = r20
            r14.mo36698h()
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L2a
            long r7 = r0.f32291c
            long r9 = r1.f32291c
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 != 0) goto L2a
            java.lang.String r7 = r1.f32290b
            java.lang.String r8 = r0.f32290b
            boolean r7 = p315j$.util.Objects.equals(r7, r8)
            if (r7 == 0) goto L2a
            java.lang.String r7 = r1.f32289a
            java.lang.String r8 = r0.f32289a
            boolean r7 = p315j$.util.Objects.equals(r7, r8)
            if (r7 != 0) goto L2c
        L2a:
            r7 = 1
            goto L2d
        L2c:
            r7 = 0
        L2d:
            if (r19 == 0) goto L34
            com.google.android.gms.measurement.internal.wa r8 = r14.f31640e
            if (r8 == 0) goto L34
            r5 = 1
        L34:
            if (r7 == 0) goto Lbf
            if (r4 == 0) goto L3f
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>(r4)
        L3d:
            r13 = r7
            goto L45
        L3f:
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            goto L3d
        L45:
            com.google.android.gms.measurement.internal.C10616pe.m37401k0(r15, r13, r6)
            if (r1 == 0) goto L63
            java.lang.String r4 = r1.f32289a
            if (r4 == 0) goto L53
            java.lang.String r7 = "_pn"
            r13.putString(r7, r4)
        L53:
            java.lang.String r4 = r1.f32290b
            if (r4 == 0) goto L5c
            java.lang.String r7 = "_pc"
            r13.putString(r7, r4)
        L5c:
            long r7 = r1.f32291c
            java.lang.String r1 = "_pi"
            r13.putLong(r1, r7)
        L63:
            r7 = 0
            if (r5 == 0) goto L82
            com.google.android.gms.measurement.internal.e7 r1 = r14.f31753a
            com.google.android.gms.measurement.internal.gd r1 = r1.m36907z()
            com.google.android.gms.measurement.internal.dd r1 = r1.f31703f
            long r9 = r1.f31578b
            long r9 = r2 - r9
            r1.f31578b = r2
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 <= 0) goto L82
            com.google.android.gms.measurement.internal.e7 r1 = r14.f31753a
            com.google.android.gms.measurement.internal.pe r1 = r1.m36874C()
            r1.m37426Z(r13, r9)
        L82:
            com.google.android.gms.measurement.internal.e7 r1 = r14.f31753a
            com.google.android.gms.measurement.internal.k r4 = r1.m36904w()
            boolean r4 = r4.m37148N()
            if (r4 != 0) goto L95
            java.lang.String r4 = "_mst"
            r9 = 1
            r13.putLong(r4, r9)
        L95:
            boolean r4 = r0.f32293e
            if (r6 == r4) goto L9c
            java.lang.String r9 = "auto"
            goto L9e
        L9c:
            java.lang.String r9 = "app"
        L9e:
            n00.f r1 = r1.mo36891e()
            long r10 = r1.currentTimeMillis()
            if (r4 == 0) goto Lb3
            r19 = r7
            long r7 = r0.f32294f
            int r1 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
            if (r1 != 0) goto Lb1
            goto Lb3
        Lb1:
            r11 = r7
            goto Lb4
        Lb3:
            r11 = r10
        Lb4:
            com.google.android.gms.measurement.internal.e7 r1 = r14.f31753a
            java.lang.String r10 = "_vs"
            com.google.android.gms.measurement.internal.na r8 = r1.m36873B()
            r8.m37320u(r9, r10, r11, r13)
        Lbf:
            if (r5 == 0) goto Lc6
            com.google.android.gms.measurement.internal.wa r1 = r14.f31640e
            r14.m36915o(r1, r6, r2)
        Lc6:
            r14.f31640e = r0
            boolean r1 = r0.f32293e
            if (r1 == 0) goto Lce
            r14.f31645j = r0
        Lce:
            com.google.android.gms.measurement.internal.e7 r1 = r14.f31753a
            com.google.android.gms.measurement.internal.oc r1 = r1.m36881J()
            r1.m37386u(r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10437eb.m36914G(com.google.android.gms.measurement.internal.wa, com.google.android.gms.measurement.internal.wa, long, boolean, android.os.Bundle):void");
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10367a5
    /* renamed from: m */
    public final boolean mo36689m() {
        return false;
    }

    /* renamed from: o */
    public final void m36915o(C10724wa c10724wa, boolean z11, long j11) {
        C10433e7 c10433e7 = this.f31753a;
        c10433e7.m36884M().m37682k(c10433e7.mo36891e().elapsedRealtime());
        if (!c10433e7.m36907z().f31703f.m36859d(c10724wa != null && c10724wa.f32292d, z11, j11) || c10724wa == null) {
            return;
        }
        c10724wa.f32292d = false;
    }

    /* renamed from: p */
    public final C10724wa m36916p(zzdf zzdfVar) {
        AbstractC13910m.m49335l(zzdfVar);
        Integer numValueOf = Integer.valueOf(zzdfVar.f29499a);
        Map map = this.f31641f;
        C10724wa c10724wa = (C10724wa) map.get(numValueOf);
        if (c10724wa == null) {
            C10724wa c10724wa2 = new C10724wa(null, m36918r(zzdfVar.f29500b, "Activity"), this.f31753a.m36874C().m37440p0());
            map.put(numValueOf, c10724wa2);
            c10724wa = c10724wa2;
        }
        return this.f31644i != null ? this.f31644i : c10724wa;
    }

    /* renamed from: q */
    public final C10724wa m36917q(boolean z11) {
        m36686j();
        mo36698h();
        if (!z11) {
            return this.f31640e;
        }
        C10724wa c10724wa = this.f31640e;
        return c10724wa != null ? c10724wa : this.f31645j;
    }

    /* renamed from: r */
    public final String m36918r(String str, String str2) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str3 = length > 0 ? strArrSplit[length - 1] : "";
        C10433e7 c10433e7 = this.f31753a;
        return str3.length() > c10433e7.m36904w().m37163x(null, false) ? str3.substring(0, c10433e7.m36904w().m37163x(null, false)) : str3;
    }

    /* renamed from: s */
    public final void m36919s(Bundle bundle, long j11) {
        synchronized (this.f31647l) {
            try {
                if (!this.f31646k) {
                    this.f31753a.mo36887a().m37585t().m37556a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle.getString("screen_name");
                if (string != null && (string.length() <= 0 || string.length() > this.f31753a.m36904w().m37163x(null, false))) {
                    this.f31753a.mo36887a().m37585t().m37557b("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle.getString("screen_class");
                if (string2 != null && (string2.length() <= 0 || string2.length() > this.f31753a.m36904w().m37163x(null, false))) {
                    this.f31753a.mo36887a().m37585t().m37557b("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    zzdf zzdfVar = this.f31642g;
                    string2 = zzdfVar != null ? m36918r(zzdfVar.f29500b, "Activity") : "Activity";
                }
                C10724wa c10724wa = this.f31638c;
                if (this.f31643h && c10724wa != null) {
                    this.f31643h = false;
                    boolean zEquals = Objects.equals(c10724wa.f32290b, string2);
                    boolean zEquals2 = Objects.equals(c10724wa.f32289a, string);
                    if (zEquals && zEquals2) {
                        this.f31753a.mo36887a().m37585t().m37556a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                C10433e7 c10433e7 = this.f31753a;
                c10433e7.mo36887a().m37588w().m37558c("Logging screen view with name, class", string == null ? "null" : string, string2 == null ? "null" : string2);
                C10724wa c10724wa2 = this.f31638c == null ? this.f31639d : this.f31638c;
                C10724wa c10724wa3 = new C10724wa(string, string2, c10433e7.m36874C().m37440p0(), true, j11);
                this.f31638c = c10724wa3;
                this.f31639d = c10724wa2;
                this.f31644i = c10724wa3;
                c10433e7.mo36888b().m36705t(new RunnableC10740xa(this, bundle, c10724wa3, c10724wa2, c10433e7.mo36891e().elapsedRealtime()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: t */
    public final void m36920t(zzdf zzdfVar, String str, String str2) {
        C10433e7 c10433e7 = this.f31753a;
        if (!c10433e7.m36904w().m37148N()) {
            c10433e7.mo36887a().m37585t().m37556a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        C10724wa c10724wa = this.f31638c;
        if (c10724wa == null) {
            c10433e7.mo36887a().m37585t().m37556a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        Map map = this.f31641f;
        Integer numValueOf = Integer.valueOf(zzdfVar.f29499a);
        if (map.get(numValueOf) == null) {
            c10433e7.mo36887a().m37585t().m37556a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = m36918r(zzdfVar.f29500b, "Activity");
        }
        String str3 = c10724wa.f32290b;
        String str4 = c10724wa.f32289a;
        boolean zEquals = Objects.equals(str3, str2);
        boolean zEquals2 = Objects.equals(str4, str);
        if (zEquals && zEquals2) {
            c10433e7.mo36887a().m37585t().m37556a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > c10433e7.m36904w().m37163x(null, false))) {
            c10433e7.mo36887a().m37585t().m37557b("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() <= 0 || str2.length() > c10433e7.m36904w().m37163x(null, false))) {
            c10433e7.mo36887a().m37585t().m37557b("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        c10433e7.mo36887a().m37588w().m37558c("Setting current screen to name, class", str == null ? "null" : str, str2);
        C10724wa c10724wa2 = new C10724wa(str, str2, c10433e7.m36874C().m37440p0());
        map.put(numValueOf, c10724wa2);
        m36913F(zzdfVar.f29500b, c10724wa2, true);
    }

    /* renamed from: u */
    public final C10724wa m36921u() {
        return this.f31638c;
    }

    /* renamed from: v */
    public final void m36922v(zzdf zzdfVar, Bundle bundle) {
        Bundle bundle2;
        if (!this.f31753a.m36904w().m37148N() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f31641f.put(Integer.valueOf(zzdfVar.f29499a), new C10724wa(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    /* renamed from: w */
    public final void m36923w(zzdf zzdfVar) {
        Object obj = this.f31647l;
        synchronized (obj) {
            this.f31646k = true;
            if (!Objects.equals(zzdfVar, this.f31642g)) {
                synchronized (obj) {
                    this.f31642g = zzdfVar;
                    this.f31643h = false;
                    C10433e7 c10433e7 = this.f31753a;
                    if (c10433e7.m36904w().m37148N()) {
                        this.f31644i = null;
                        c10433e7.mo36888b().m36705t(new RunnableC10405cb(this));
                    }
                }
            }
        }
        C10433e7 c10433e72 = this.f31753a;
        if (!c10433e72.m36904w().m37148N()) {
            this.f31638c = this.f31644i;
            c10433e72.mo36888b().m36705t(new RunnableC10771za(this));
            return;
        }
        m36913F(zzdfVar.f29500b, m36916p(zzdfVar), false);
        C10731x1 c10731x1M36884M = this.f31753a.m36884M();
        C10433e7 c10433e73 = c10731x1M36884M.f31753a;
        c10433e73.mo36888b().m36705t(new RunnableC10714w0(c10731x1M36884M, c10433e73.mo36891e().elapsedRealtime()));
    }

    /* renamed from: x */
    public final void m36924x(zzdf zzdfVar) {
        synchronized (this.f31647l) {
            this.f31646k = false;
            this.f31643h = true;
        }
        C10433e7 c10433e7 = this.f31753a;
        long jElapsedRealtime = c10433e7.mo36891e().elapsedRealtime();
        if (!c10433e7.m36904w().m37148N()) {
            this.f31638c = null;
            c10433e7.mo36888b().m36705t(new RunnableC10373ab(this, jElapsedRealtime));
        } else {
            C10724wa c10724waM36916p = m36916p(zzdfVar);
            this.f31639d = this.f31638c;
            this.f31638c = null;
            c10433e7.mo36888b().m36705t(new RunnableC10389bb(this, c10724waM36916p, jElapsedRealtime));
        }
    }

    /* renamed from: y */
    public final void m36925y(zzdf zzdfVar, Bundle bundle) {
        C10724wa c10724wa;
        if (!this.f31753a.m36904w().m37148N() || bundle == null || (c10724wa = (C10724wa) this.f31641f.get(Integer.valueOf(zzdfVar.f29499a))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", c10724wa.f32291c);
        bundle2.putString("name", c10724wa.f32289a);
        bundle2.putString("referrer_name", c10724wa.f32290b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* renamed from: z */
    public final void m36926z(zzdf zzdfVar) {
        synchronized (this.f31647l) {
            try {
                if (Objects.equals(this.f31642g, zzdfVar)) {
                    this.f31642g = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f31753a.m36904w().m37148N()) {
            this.f31641f.remove(Integer.valueOf(zzdfVar.f29499a));
        }
    }
}
