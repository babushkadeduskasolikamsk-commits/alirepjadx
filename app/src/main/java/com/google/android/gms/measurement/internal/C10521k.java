package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import d00.AbstractC13910m;
import java.lang.reflect.InvocationTargetException;
import n00.AbstractC19282p;
import p00.C20001d;

/* renamed from: com.google.android.gms.measurement.internal.k */
/* loaded from: classes.dex */
public final class C10521k extends AbstractC10482h8 {

    /* renamed from: b */
    public Boolean f31865b;

    /* renamed from: c */
    public String f31866c;

    /* renamed from: d */
    public InterfaceC10505j f31867d;

    /* renamed from: e */
    public Boolean f31868e;

    public C10521k(C10433e7 c10433e7) {
        super(c10433e7);
        this.f31867d = new InterfaceC10505j() { // from class: com.google.android.gms.measurement.internal.i
            @Override // com.google.android.gms.measurement.internal.InterfaceC10505j
            /* renamed from: f */
            public final /* synthetic */ String mo37066f(String str, String str2) {
                return null;
            }
        };
    }

    /* renamed from: n */
    public static final long m37130n() {
        return ((Long) AbstractC10734x4.f32384e.m37656b(null)).longValue();
    }

    /* renamed from: o */
    public static final int m37131o() {
        return Math.max(0, ((Integer) AbstractC10734x4.f32399j.m37656b(null)).intValue());
    }

    /* renamed from: p */
    public static final long m37132p() {
        return ((Integer) AbstractC10734x4.f32405l.m37656b(null)).intValue();
    }

    /* renamed from: q */
    public static final long m37133q() {
        return ((Long) AbstractC10734x4.f32356S.m37656b(null)).longValue();
    }

    /* renamed from: r */
    public static final long m37134r() {
        return ((Long) AbstractC10734x4.f32346N.m37656b(null)).longValue();
    }

    /* renamed from: A */
    public final long m37135A() {
        this.f31753a.mo36889c();
        return 130000L;
    }

    /* renamed from: B */
    public final boolean m37136B() {
        if (this.f31868e == null) {
            synchronized (this) {
                try {
                    if (this.f31868e == null) {
                        C10433e7 c10433e7 = this.f31753a;
                        ApplicationInfo applicationInfo = c10433e7.mo36890d().getApplicationInfo();
                        String strM61942a = AbstractC19282p.m61942a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z11 = false;
                            if (str != null && str.equals(strM61942a)) {
                                z11 = true;
                            }
                            this.f31868e = Boolean.valueOf(z11);
                        }
                        if (this.f31868e == null) {
                            this.f31868e = Boolean.TRUE;
                            c10433e7.mo36887a().m37580o().m37556a("My process not in the list of running processes");
                        }
                    }
                } finally {
                }
            }
        }
        return this.f31868e.booleanValue();
    }

    /* renamed from: C */
    public final String m37137C(String str, C10718w4 c10718w4) {
        return TextUtils.isEmpty(str) ? (String) c10718w4.m37656b(null) : (String) c10718w4.m37656b(this.f31867d.mo37066f(str, c10718w4.m37655a()));
    }

    /* renamed from: D */
    public final long m37138D(String str, C10718w4 c10718w4) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) c10718w4.m37656b(null)).longValue();
        }
        String strMo37066f = this.f31867d.mo37066f(str, c10718w4.m37655a());
        if (TextUtils.isEmpty(strMo37066f)) {
            return ((Long) c10718w4.m37656b(null)).longValue();
        }
        try {
            return ((Long) c10718w4.m37656b(Long.valueOf(Long.parseLong(strMo37066f)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) c10718w4.m37656b(null)).longValue();
        }
    }

    /* renamed from: E */
    public final int m37139E(String str, C10718w4 c10718w4) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) c10718w4.m37656b(null)).intValue();
        }
        String strMo37066f = this.f31867d.mo37066f(str, c10718w4.m37655a());
        if (TextUtils.isEmpty(strMo37066f)) {
            return ((Integer) c10718w4.m37656b(null)).intValue();
        }
        try {
            return ((Integer) c10718w4.m37656b(Integer.valueOf(Integer.parseInt(strMo37066f)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) c10718w4.m37656b(null)).intValue();
        }
    }

    /* renamed from: F */
    public final int m37140F(String str, C10718w4 c10718w4, int i11, int i12) {
        return Math.max(Math.min(m37139E(str, c10718w4), i12), i11);
    }

    /* renamed from: G */
    public final double m37141G(String str, C10718w4 c10718w4) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) c10718w4.m37656b(null)).doubleValue();
        }
        String strMo37066f = this.f31867d.mo37066f(str, c10718w4.m37655a());
        if (TextUtils.isEmpty(strMo37066f)) {
            return ((Double) c10718w4.m37656b(null)).doubleValue();
        }
        try {
            return ((Double) c10718w4.m37656b(Double.valueOf(Double.parseDouble(strMo37066f)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) c10718w4.m37656b(null)).doubleValue();
        }
    }

    /* renamed from: H */
    public final boolean m37142H(String str, C10718w4 c10718w4) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) c10718w4.m37656b(null)).booleanValue();
        }
        String strMo37066f = this.f31867d.mo37066f(str, c10718w4.m37655a());
        return TextUtils.isEmpty(strMo37066f) ? ((Boolean) c10718w4.m37656b(null)).booleanValue() : ((Boolean) c10718w4.m37656b(Boolean.valueOf("1".equals(strMo37066f)))).booleanValue();
    }

    /* renamed from: I */
    public final Bundle m37143I() {
        try {
            C10433e7 c10433e7 = this.f31753a;
            if (c10433e7.mo36890d().getPackageManager() == null) {
                c10433e7.mo36887a().m37580o().m37556a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoM64263c = C20001d.m64268a(c10433e7.mo36890d()).m64263c(c10433e7.mo36890d().getPackageName(), 128);
            if (applicationInfoM64263c != null) {
                return applicationInfoM64263c.metaData;
            }
            c10433e7.mo36887a().m37580o().m37556a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e11) {
            this.f31753a.mo36887a().m37580o().m37557b("Failed to load metadata: Package name not found", e11);
            return null;
        }
    }

    /* renamed from: J */
    public final Boolean m37144J(String str) {
        AbstractC13910m.m49329f(str);
        Bundle bundleM37143I = m37143I();
        if (bundleM37143I == null) {
            this.f31753a.mo36887a().m37580o().m37556a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleM37143I.containsKey(str)) {
            return Boolean.valueOf(bundleM37143I.getBoolean(str));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List m37145K(java.lang.String r4) throws android.content.res.Resources.NotFoundException {
        /*
            r3 = this;
            java.lang.String r4 = "analytics.safelisted_events"
            d00.AbstractC13910m.m49329f(r4)
            android.os.Bundle r0 = r3.m37143I()
            r1 = 0
            if (r0 != 0) goto L1d
            com.google.android.gms.measurement.internal.e7 r4 = r3.f31753a
            com.google.android.gms.measurement.internal.u5 r4 = r4.mo36887a()
            com.google.android.gms.measurement.internal.s5 r4 = r4.m37580o()
            java.lang.String r0 = "Failed to load metadata: Metadata bundle is null"
            r4.m37556a(r0)
        L1b:
            r4 = r1
            goto L2c
        L1d:
            boolean r2 = r0.containsKey(r4)
            if (r2 != 0) goto L24
            goto L1b
        L24:
            int r4 = r0.getInt(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L2c:
            if (r4 == 0) goto L58
            com.google.android.gms.measurement.internal.e7 r0 = r3.f31753a     // Catch: android.content.res.Resources.NotFoundException -> L48
            android.content.Context r0 = r0.mo36890d()     // Catch: android.content.res.Resources.NotFoundException -> L48
            android.content.res.Resources r0 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L48
            int r4 = r4.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L48
            java.lang.String[] r4 = r0.getStringArray(r4)     // Catch: android.content.res.Resources.NotFoundException -> L48
            if (r4 != 0) goto L43
            return r1
        L43:
            java.util.List r4 = java.util.Arrays.asList(r4)     // Catch: android.content.res.Resources.NotFoundException -> L48
            return r4
        L48:
            r4 = move-exception
            com.google.android.gms.measurement.internal.e7 r0 = r3.f31753a
            com.google.android.gms.measurement.internal.u5 r0 = r0.mo36887a()
            com.google.android.gms.measurement.internal.s5 r0 = r0.m37580o()
            java.lang.String r2 = "Failed to load string array from metadata: resource not found"
            r0.m37557b(r2, r4)
        L58:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10521k.m37145K(java.lang.String):java.util.List");
    }

    /* renamed from: L */
    public final boolean m37146L() {
        this.f31753a.mo36889c();
        Boolean boolM37144J = m37144J("firebase_analytics_collection_deactivated");
        return boolM37144J != null && boolM37144J.booleanValue();
    }

    /* renamed from: M */
    public final boolean m37147M() {
        Boolean boolM37144J = m37144J("google_analytics_adid_collection_enabled");
        return boolM37144J == null || boolM37144J.booleanValue();
    }

    /* renamed from: N */
    public final boolean m37148N() {
        Boolean boolM37144J = m37144J("google_analytics_automatic_screen_reporting_enabled");
        return boolM37144J == null || boolM37144J.booleanValue();
    }

    /* renamed from: O */
    public final zzjh m37149O(String str, boolean z11) {
        Object obj;
        AbstractC13910m.m49329f(str);
        C10433e7 c10433e7 = this.f31753a;
        Bundle bundleM37143I = m37143I();
        if (bundleM37143I == null) {
            c10433e7.mo36887a().m37580o().m37556a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleM37143I.get(str);
        }
        if (obj == null) {
            return zzjh.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return zzjh.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return zzjh.DENIED;
        }
        if (z11 && "eu_consent_policy".equals(obj)) {
            return zzjh.POLICY;
        }
        c10433e7.mo36887a().m37583r().m37557b("Invalid manifest metadata for", str);
        return zzjh.UNINITIALIZED;
    }

    /* renamed from: P */
    public final boolean m37150P() {
        Boolean boolM37144J = m37144J("google_analytics_sgtm_upload_enabled");
        if (boolM37144J == null) {
            return false;
        }
        return boolM37144J.booleanValue();
    }

    /* renamed from: Q */
    public final void m37151Q(String str) {
        this.f31866c = str;
    }

    /* renamed from: R */
    public final String m37152R() {
        return this.f31866c;
    }

    /* renamed from: i */
    public final String m37153i() {
        return m37158s("debug.firebase.analytics.app", "");
    }

    /* renamed from: j */
    public final String m37154j() {
        return m37158s("debug.deferred.deeplink", "");
    }

    /* renamed from: k */
    public final boolean m37155k(String str) {
        return "1".equals(this.f31867d.mo37066f(str, "gaia_collection_enabled"));
    }

    /* renamed from: l */
    public final boolean m37156l(String str) {
        return "1".equals(this.f31867d.mo37066f(str, "measurement.event_sampling_enabled"));
    }

    /* renamed from: m */
    public final boolean m37157m() {
        if (this.f31865b == null) {
            Boolean boolM37144J = m37144J("app_measurement_lite");
            this.f31865b = boolM37144J;
            if (boolM37144J == null) {
                this.f31865b = Boolean.FALSE;
            }
        }
        return this.f31865b.booleanValue() || !this.f31753a.m36878G();
    }

    /* renamed from: s */
    public final String m37158s(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            AbstractC13910m.m49335l(str3);
            return str3;
        } catch (ClassNotFoundException e11) {
            this.f31753a.mo36887a().m37580o().m37557b("Could not find SystemProperties class", e11);
            return "";
        } catch (IllegalAccessException e12) {
            this.f31753a.mo36887a().m37580o().m37557b("Could not access SystemProperties.get()", e12);
            return "";
        } catch (NoSuchMethodException e13) {
            this.f31753a.mo36887a().m37580o().m37557b("Could not find SystemProperties.get() method", e13);
            return "";
        } catch (InvocationTargetException e14) {
            this.f31753a.mo36887a().m37580o().m37557b("SystemProperties.get() threw an exception", e14);
            return "";
        }
    }

    /* renamed from: t */
    public final void m37159t(InterfaceC10505j interfaceC10505j) {
        this.f31867d = interfaceC10505j;
    }

    /* renamed from: u */
    public final String m37160u() {
        this.f31753a.mo36889c();
        return "FA";
    }

    /* renamed from: v */
    public final int m37161v() {
        return this.f31753a.m36874C().m37422V(201500000, true) ? 100 : 25;
    }

    /* renamed from: w */
    public final int m37162w(String str) {
        return m37140F(str, AbstractC10734x4.f32368Y, 25, 100);
    }

    /* renamed from: x */
    public final int m37163x(String str, boolean z11) {
        if (z11) {
            return m37140F(str, AbstractC10734x4.f32397i0, 100, 500);
        }
        return 500;
    }

    /* renamed from: y */
    public final int m37164y(String str, boolean z11) {
        return Math.max(m37163x(str, z11), 256);
    }

    /* renamed from: z */
    public final int m37165z(String str) {
        return m37140F(str, AbstractC10734x4.f32366X, 500, 2000);
    }
}
