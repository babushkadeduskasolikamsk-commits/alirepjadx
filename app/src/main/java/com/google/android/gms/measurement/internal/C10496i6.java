package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import d00.AbstractC13910m;

/* renamed from: com.google.android.gms.measurement.internal.i6 */
/* loaded from: classes.dex */
public final class C10496i6 extends AbstractC10498i8 {

    /* renamed from: A */
    public static final Pair f31785A = new Pair("", 0L);

    /* renamed from: c */
    public SharedPreferences f31786c;

    /* renamed from: d */
    public SharedPreferences f31787d;

    /* renamed from: e */
    public C10464g6 f31788e;

    /* renamed from: f */
    public final C10448f6 f31789f;

    /* renamed from: g */
    public final C10448f6 f31790g;

    /* renamed from: h */
    public final C10480h6 f31791h;

    /* renamed from: i */
    public String f31792i;

    /* renamed from: j */
    public boolean f31793j;

    /* renamed from: k */
    public long f31794k;

    /* renamed from: l */
    public final C10448f6 f31795l;

    /* renamed from: m */
    public final C10416d6 f31796m;

    /* renamed from: n */
    public final C10480h6 f31797n;

    /* renamed from: o */
    public final C10432e6 f31798o;

    /* renamed from: p */
    public final C10416d6 f31799p;

    /* renamed from: q */
    public final C10448f6 f31800q;

    /* renamed from: r */
    public final C10448f6 f31801r;

    /* renamed from: s */
    public boolean f31802s;

    /* renamed from: t */
    public final C10416d6 f31803t;

    /* renamed from: u */
    public final C10416d6 f31804u;

    /* renamed from: v */
    public final C10448f6 f31805v;

    /* renamed from: w */
    public final C10480h6 f31806w;

    /* renamed from: x */
    public final C10480h6 f31807x;

    /* renamed from: y */
    public final C10448f6 f31808y;

    /* renamed from: z */
    public final C10432e6 f31809z;

    public C10496i6(C10433e7 c10433e7) {
        super(c10433e7);
        this.f31795l = new C10448f6(this, "session_timeout", 1800000L);
        this.f31796m = new C10416d6(this, "start_new_session", true);
        this.f31800q = new C10448f6(this, "last_pause_time", 0L);
        this.f31801r = new C10448f6(this, "session_id", 0L);
        this.f31797n = new C10480h6(this, "non_personalized_ads", null);
        this.f31798o = new C10432e6(this, "last_received_uri_timestamps_by_source", null);
        this.f31799p = new C10416d6(this, "allow_remote_dynamite", false);
        this.f31789f = new C10448f6(this, "first_open_time", 0L);
        this.f31790g = new C10448f6(this, "app_install_time", 0L);
        this.f31791h = new C10480h6(this, "app_instance_id", null);
        this.f31803t = new C10416d6(this, "app_backgrounded", false);
        this.f31804u = new C10416d6(this, "deep_link_retrieval_complete", false);
        this.f31805v = new C10448f6(this, "deep_link_retrieval_attempts", 0L);
        this.f31806w = new C10480h6(this, "firebase_feature_rollouts", null);
        this.f31807x = new C10480h6(this, "deferred_attribution_cache", null);
        this.f31808y = new C10448f6(this, "deferred_attribution_cache_timestamp", 0L);
        this.f31809z = new C10432e6(this, "default_event_parameters", null);
    }

    /* renamed from: A */
    public final boolean m37077A(long j11) {
        return j11 - this.f31795l.m36933a() > this.f31800q.m36933a();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10498i8
    /* renamed from: i */
    public final boolean mo36699i() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10498i8
    /* renamed from: j */
    public final void mo37078j() {
        C10433e7 c10433e7 = this.f31753a;
        SharedPreferences sharedPreferences = c10433e7.mo36890d().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f31786c = sharedPreferences;
        boolean z11 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f31802s = z11;
        if (!z11) {
            SharedPreferences.Editor editorEdit = this.f31786c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        c10433e7.m36904w();
        this.f31788e = new C10464g6(this, "health_monitor", Math.max(0L, ((Long) AbstractC10734x4.f32381d.m37656b(null)).longValue()), null);
    }

    /* renamed from: o */
    public final Pair m37079o(String str) {
        mo36698h();
        if (!m37087w().m37203o(zzjj.AD_STORAGE)) {
            return new Pair("", Boolean.FALSE);
        }
        C10433e7 c10433e7 = this.f31753a;
        long jElapsedRealtime = c10433e7.mo36891e().elapsedRealtime();
        String str2 = this.f31792i;
        if (str2 != null && jElapsedRealtime < this.f31794k) {
            return new Pair(str2, Boolean.valueOf(this.f31793j));
        }
        this.f31794k = jElapsedRealtime + c10433e7.m36904w().m37138D(str, AbstractC10734x4.f32375b);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(c10433e7.mo36890d());
            this.f31792i = "";
            String id2 = advertisingIdInfo.getId();
            if (id2 != null) {
                this.f31792i = id2;
            }
            this.f31793j = advertisingIdInfo.isLimitAdTrackingEnabled();
        } catch (Exception e11) {
            this.f31753a.mo36887a().m37587v().m37557b("Unable to get advertising id", e11);
            this.f31792i = "";
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair(this.f31792i, Boolean.valueOf(this.f31793j));
    }

    /* renamed from: p */
    public final SharedPreferences m37080p() {
        mo36698h();
        m37092l();
        AbstractC13910m.m49335l(this.f31786c);
        return this.f31786c;
    }

    /* renamed from: q */
    public final SharedPreferences m37081q() {
        mo36698h();
        m37092l();
        if (this.f31787d == null) {
            C10433e7 c10433e7 = this.f31753a;
            String strValueOf = String.valueOf(c10433e7.mo36890d().getPackageName());
            C10655s5 c10655s5M37588w = c10433e7.mo36887a().m37588w();
            String strConcat = strValueOf.concat("_preferences");
            c10655s5M37588w.m37557b("Default prefs file", strConcat);
            this.f31787d = c10433e7.mo36890d().getSharedPreferences(strConcat, 0);
        }
        return this.f31787d;
    }

    /* renamed from: r */
    public final SparseArray m37082r() {
        Bundle bundleM36864a = this.f31798o.m36864a();
        int[] intArray = bundleM36864a.getIntArray("uriSources");
        long[] longArray = bundleM36864a.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            this.f31753a.mo36887a().m37580o().m37556a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i11 = 0; i11 < intArray.length; i11++) {
            sparseArray.put(intArray[i11], Long.valueOf(longArray[i11]));
        }
        return sparseArray;
    }

    /* renamed from: s */
    public final void m37083s(Boolean bool) {
        mo36698h();
        SharedPreferences.Editor editorEdit = m37080p().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    /* renamed from: t */
    public final Boolean m37084t() {
        mo36698h();
        if (m37080p().contains("measurement_enabled")) {
            return Boolean.valueOf(m37080p().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    /* renamed from: u */
    public final C10713w m37085u() {
        mo36698h();
        return C10713w.m37644g(m37080p().getString("dma_consent_settings", null));
    }

    /* renamed from: v */
    public final boolean m37086v(int i11) {
        return C10546l8.m37197u(i11, m37080p().getInt("consent_source", 100));
    }

    /* renamed from: w */
    public final C10546l8 m37087w() {
        mo36698h();
        return C10546l8.m37191f(m37080p().getString("consent_settings", "G1"), m37080p().getInt("consent_source", 100));
    }

    /* renamed from: x */
    public final boolean m37088x(C10487hd c10487hd) {
        mo36698h();
        String string = m37080p().getString("stored_tcf_param", "");
        String strM37059a = c10487hd.m37059a();
        if (strM37059a.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = m37080p().edit();
        editorEdit.putString("stored_tcf_param", strM37059a);
        editorEdit.apply();
        return true;
    }

    /* renamed from: y */
    public final void m37089y(boolean z11) {
        mo36698h();
        this.f31753a.mo36887a().m37588w().m37557b("App measurement setting deferred collection", Boolean.valueOf(z11));
        SharedPreferences.Editor editorEdit = m37080p().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z11);
        editorEdit.apply();
    }

    /* renamed from: z */
    public final boolean m37090z() {
        SharedPreferences sharedPreferences = this.f31786c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }
}
