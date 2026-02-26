package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.google.android.gms.internal.measurement.AbstractC9288e9;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.firebase.messaging.Constants;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import d00.AbstractC13910m;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import n00.C19275i;
import n00.InterfaceC19272f;
import org.json.JSONException;
import org.json.JSONObject;
import p00.C20001d;

/* renamed from: com.google.android.gms.measurement.internal.e7 */
/* loaded from: classes5.dex */
public final class C10433e7 implements InterfaceC10514j8 {

    /* renamed from: E */
    public static volatile C10433e7 f31597E;

    /* renamed from: A */
    public int f31598A;

    /* renamed from: B */
    public int f31599B;

    /* renamed from: D */
    public final long f31601D;

    /* renamed from: a */
    public final Context f31602a;

    /* renamed from: b */
    public final boolean f31603b;

    /* renamed from: c */
    public final C10441f f31604c;

    /* renamed from: d */
    public final C10521k f31605d;

    /* renamed from: e */
    public final C10496i6 f31606e;

    /* renamed from: f */
    public final C10687u5 f31607f;

    /* renamed from: g */
    public final C10369a7 f31608g;

    /* renamed from: h */
    public final C10471gd f31609h;

    /* renamed from: i */
    public final C10616pe f31610i;

    /* renamed from: j */
    public final C10575n5 f31611j;

    /* renamed from: k */
    public final InterfaceC19272f f31612k;

    /* renamed from: l */
    public final C10437eb f31613l;

    /* renamed from: m */
    public final C10580na f31614m;

    /* renamed from: n */
    public final C10731x1 f31615n;

    /* renamed from: o */
    public final C10660sa f31616o;

    /* renamed from: p */
    public final String f31617p;

    /* renamed from: q */
    public C10543l5 f31618q;

    /* renamed from: r */
    public C10598oc f31619r;

    /* renamed from: s */
    public C10745y f31620s;

    /* renamed from: t */
    public C10495i5 f31621t;

    /* renamed from: u */
    public C10692ua f31622u;

    /* renamed from: w */
    public Boolean f31624w;

    /* renamed from: x */
    public long f31625x;

    /* renamed from: y */
    public volatile Boolean f31626y;

    /* renamed from: z */
    public volatile boolean f31627z;

    /* renamed from: v */
    public boolean f31623v = false;

    /* renamed from: C */
    public final AtomicInteger f31600C = new AtomicInteger(0);

    public C10433e7(C10658s8 c10658s8) {
        AbstractC13910m.m49335l(c10658s8);
        Context context = c10658s8.f32150a;
        C10441f c10441f = new C10441f(context);
        this.f31604c = c10441f;
        AbstractC10638r4.f32098a = c10441f;
        this.f31602a = context;
        this.f31603b = c10658s8.f32154e;
        this.f31626y = c10658s8.f32151b;
        this.f31617p = c10658s8.f32156g;
        this.f31627z = true;
        AbstractC9288e9.m34891b(context);
        InterfaceC19272f interfaceC19272fM61918b = C19275i.m61918b();
        this.f31612k = interfaceC19272fM61918b;
        Long l11 = c10658s8.f32155f;
        this.f31601D = l11 != null ? l11.longValue() : interfaceC19272fM61918b.currentTimeMillis();
        this.f31605d = new C10521k(this);
        C10496i6 c10496i6 = new C10496i6(this);
        c10496i6.m37093m();
        this.f31606e = c10496i6;
        C10687u5 c10687u5 = new C10687u5(this);
        c10687u5.m37093m();
        this.f31607f = c10687u5;
        C10616pe c10616pe = new C10616pe(this);
        c10616pe.m37093m();
        this.f31610i = c10616pe;
        this.f31611j = new C10575n5(new C10642r8(c10658s8, this));
        this.f31615n = new C10731x1(this);
        C10437eb c10437eb = new C10437eb(this);
        c10437eb.m36687k();
        this.f31613l = c10437eb;
        C10580na c10580na = new C10580na(this);
        c10580na.m36687k();
        this.f31614m = c10580na;
        C10471gd c10471gd = new C10471gd(this);
        c10471gd.m36687k();
        this.f31609h = c10471gd;
        C10660sa c10660sa = new C10660sa(this);
        c10660sa.m37093m();
        this.f31616o = c10660sa;
        C10369a7 c10369a7 = new C10369a7(this);
        c10369a7.m37093m();
        this.f31608g = c10369a7;
        zzdd zzddVar = c10658s8.f32153d;
        boolean z11 = zzddVar == null || zzddVar.f29495b == 0;
        if (context.getApplicationContext() instanceof Application) {
            m36870t(c10580na);
            if (c10580na.f31753a.f31602a.getApplicationContext() instanceof Application) {
                Application application = (Application) c10580na.f31753a.f31602a.getApplicationContext();
                if (c10580na.f31967c == null) {
                    c10580na.f31967c = new C10755y9(c10580na);
                }
                if (z11) {
                    application.unregisterActivityLifecycleCallbacks(c10580na.f31967c);
                    application.registerActivityLifecycleCallbacks(c10580na.f31967c);
                    C10687u5 c10687u52 = c10580na.f31753a.f31607f;
                    m36871u(c10687u52);
                    c10687u52.m37588w().m37556a("Registered activity lifecycle callback");
                }
            }
        } else {
            m36871u(c10687u5);
            c10687u5.m37583r().m37556a("Application context is not an Application");
        }
        c10369a7.m36705t(new RunnableC10385b7(this, c10658s8));
    }

    /* renamed from: O */
    public static C10433e7 m36866O(Context context, zzdd zzddVar, Long l11) {
        Bundle bundle;
        if (zzddVar != null) {
            Bundle bundle2 = zzddVar.f29497d;
            zzddVar = new zzdd(zzddVar.f29494a, zzddVar.f29495b, zzddVar.f29496c, bundle2, null);
        }
        AbstractC13910m.m49335l(context);
        AbstractC13910m.m49335l(context.getApplicationContext());
        if (f31597E == null) {
            synchronized (C10433e7.class) {
                try {
                    if (f31597E == null) {
                        f31597E = new C10433e7(new C10658s8(context, zzddVar, l11));
                    }
                } finally {
                }
            }
        } else if (zzddVar != null && (bundle = zzddVar.f29497d) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            AbstractC13910m.m49335l(f31597E);
            f31597E.f31626y = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        AbstractC13910m.m49335l(f31597E);
        return f31597E;
    }

    /* renamed from: q */
    public static final void m36867q() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    /* renamed from: r */
    public static final void m36868r(AbstractC10764z3 abstractC10764z3) {
        if (abstractC10764z3 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* renamed from: s */
    public static final void m36869s(AbstractC10482h8 abstractC10482h8) {
        if (abstractC10482h8 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* renamed from: t */
    public static final void m36870t(AbstractC10367a5 abstractC10367a5) {
        if (abstractC10367a5 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC10367a5.m36685i()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC10367a5.getClass())));
        }
    }

    /* renamed from: u */
    public static final void m36871u(AbstractC10498i8 abstractC10498i8) {
        if (abstractC10498i8 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC10498i8.m37091k()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC10498i8.getClass())));
        }
    }

    /* renamed from: A */
    public final C10369a7 m36872A() {
        return this.f31608g;
    }

    /* renamed from: B */
    public final C10580na m36873B() {
        C10580na c10580na = this.f31614m;
        m36870t(c10580na);
        return c10580na;
    }

    /* renamed from: C */
    public final C10616pe m36874C() {
        C10616pe c10616pe = this.f31610i;
        m36869s(c10616pe);
        return c10616pe;
    }

    /* renamed from: D */
    public final C10575n5 m36875D() {
        return this.f31611j;
    }

    /* renamed from: E */
    public final C10543l5 m36876E() {
        m36870t(this.f31618q);
        return this.f31618q;
    }

    /* renamed from: F */
    public final C10660sa m36877F() {
        C10660sa c10660sa = this.f31616o;
        m36871u(c10660sa);
        return c10660sa;
    }

    /* renamed from: G */
    public final boolean m36878G() {
        return this.f31603b;
    }

    /* renamed from: H */
    public final String m36879H() {
        return this.f31617p;
    }

    /* renamed from: I */
    public final C10437eb m36880I() {
        C10437eb c10437eb = this.f31613l;
        m36870t(c10437eb);
        return c10437eb;
    }

    /* renamed from: J */
    public final C10598oc m36881J() {
        m36870t(this.f31619r);
        return this.f31619r;
    }

    /* renamed from: K */
    public final C10745y m36882K() {
        m36871u(this.f31620s);
        return this.f31620s;
    }

    /* renamed from: L */
    public final C10495i5 m36883L() {
        m36870t(this.f31621t);
        return this.f31621t;
    }

    /* renamed from: M */
    public final C10731x1 m36884M() {
        C10731x1 c10731x1 = this.f31615n;
        m36868r(c10731x1);
        return c10731x1;
    }

    /* renamed from: N */
    public final C10692ua m36885N() {
        m36868r(this.f31622u);
        return this.f31622u;
    }

    /* renamed from: P */
    public final void m36886P(boolean z11) {
        this.f31626y = Boolean.valueOf(z11);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10514j8
    /* renamed from: a */
    public final C10687u5 mo36887a() {
        C10687u5 c10687u5 = this.f31607f;
        m36871u(c10687u5);
        return c10687u5;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10514j8
    /* renamed from: b */
    public final C10369a7 mo36888b() {
        C10369a7 c10369a7 = this.f31608g;
        m36871u(c10369a7);
        return c10369a7;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10514j8
    /* renamed from: c */
    public final C10441f mo36889c() {
        return this.f31604c;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10514j8
    /* renamed from: d */
    public final Context mo36890d() {
        return this.f31602a;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10514j8
    /* renamed from: e */
    public final InterfaceC19272f mo36891e() {
        return this.f31612k;
    }

    /* renamed from: f */
    public final boolean m36892f() {
        return this.f31626y != null && this.f31626y.booleanValue();
    }

    /* renamed from: g */
    public final boolean m36893g() {
        return m36894h() == 0;
    }

    /* renamed from: h */
    public final int m36894h() {
        C10369a7 c10369a7 = this.f31608g;
        m36871u(c10369a7);
        c10369a7.mo36698h();
        C10521k c10521k = this.f31605d;
        if (c10521k.m37146L()) {
            return 1;
        }
        m36871u(c10369a7);
        c10369a7.mo36698h();
        if (!this.f31627z) {
            return 8;
        }
        C10496i6 c10496i6 = this.f31606e;
        m36869s(c10496i6);
        Boolean boolM37084t = c10496i6.m37084t();
        if (boolM37084t != null) {
            return boolM37084t.booleanValue() ? 0 : 3;
        }
        C10441f c10441f = c10521k.f31753a.f31604c;
        Boolean boolM37144J = c10521k.m37144J("firebase_analytics_collection_enabled");
        return boolM37144J != null ? boolM37144J.booleanValue() ? 0 : 4 : (this.f31626y == null || this.f31626y.booleanValue()) ? 0 : 7;
    }

    /* renamed from: i */
    public final void m36895i(boolean z11) {
        C10369a7 c10369a7 = this.f31608g;
        m36871u(c10369a7);
        c10369a7.mo36698h();
        this.f31627z = z11;
    }

    /* renamed from: j */
    public final boolean m36896j() {
        C10369a7 c10369a7 = this.f31608g;
        m36871u(c10369a7);
        c10369a7.mo36698h();
        return this.f31627z;
    }

    /* renamed from: k */
    public final void m36897k() {
        this.f31598A++;
    }

    /* renamed from: l */
    public final void m36898l() {
        this.f31600C.incrementAndGet();
    }

    /* renamed from: m */
    public final boolean m36899m() {
        if (!this.f31623v) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        C10369a7 c10369a7 = this.f31608g;
        m36871u(c10369a7);
        c10369a7.mo36698h();
        Boolean bool = this.f31624w;
        if (bool == null || this.f31625x == 0 || (!bool.booleanValue() && Math.abs(this.f31612k.elapsedRealtime() - this.f31625x) > 1000)) {
            this.f31625x = this.f31612k.elapsedRealtime();
            C10616pe c10616pe = this.f31610i;
            m36869s(c10616pe);
            boolean z11 = false;
            if (c10616pe.m37416M("android.permission.INTERNET")) {
                m36869s(c10616pe);
                if (c10616pe.m37416M("android.permission.ACCESS_NETWORK_STATE")) {
                    Context context = this.f31602a;
                    if (C20001d.m64268a(context).m64266f() || this.f31605d.m37157m() || (C10616pe.m37400j0(context) && C10616pe.m37394E(context, false))) {
                        z11 = true;
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            this.f31624w = boolValueOf;
            if (boolValueOf.booleanValue()) {
                m36869s(c10616pe);
                this.f31624w = Boolean.valueOf(c10616pe.m37437o(m36883L().m37070r()));
            }
        }
        return this.f31624w.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m36900n() {
        /*
            Method dump skipped, instructions count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10433e7.m36900n():boolean");
    }

    /* renamed from: o */
    public final /* synthetic */ void m36901o(String str, int i11, Throwable th2, byte[] bArr, Map map) {
        int i12;
        if (i11 != 200 && i11 != 204) {
            i12 = 304;
            if (i11 != 304) {
                i12 = i11;
            }
            C10687u5 c10687u5 = this.f31607f;
            m36871u(c10687u5);
            c10687u5.m37583r().m37558c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i12), th2);
        }
        i12 = i11;
        if (th2 == null) {
            C10496i6 c10496i6 = this.f31606e;
            m36869s(c10496i6);
            c10496i6.f31804u.m36854b(true);
            if (bArr == null || bArr.length == 0) {
                C10687u5 c10687u52 = this.f31607f;
                m36871u(c10687u52);
                c10687u52.m37587v().m37556a("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String strOptString = jSONObject.optString(Constants.DEEPLINK, "");
                if (TextUtils.isEmpty(strOptString)) {
                    C10687u5 c10687u53 = this.f31607f;
                    m36871u(c10687u53);
                    c10687u53.m37587v().m37556a("Deferred Deep Link is empty.");
                    return;
                }
                String strOptString2 = jSONObject.optString("gclid", "");
                String strOptString3 = jSONObject.optString("gbraid", "");
                String strOptString4 = jSONObject.optString("gad_source", "");
                double dOptDouble = jSONObject.optDouble(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, 0.0d);
                Bundle bundle = new Bundle();
                C10616pe c10616pe = this.f31610i;
                m36869s(c10616pe);
                C10433e7 c10433e7 = c10616pe.f31753a;
                if (!TextUtils.isEmpty(strOptString)) {
                    Context context = c10433e7.f31602a;
                    List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                    if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                        if (!TextUtils.isEmpty(strOptString3)) {
                            bundle.putString("gbraid", strOptString3);
                        }
                        if (!TextUtils.isEmpty(strOptString4)) {
                            bundle.putString("gad_source", strOptString4);
                        }
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.f31614m.m37318t("auto", Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundle);
                        m36869s(c10616pe);
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString(com.adjust.sdk.Constants.DEEPLINK, strOptString);
                            editorEdit.putLong(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                Context context2 = c10616pe.f31753a.f31602a;
                                if (Build.VERSION.SDK_INT < 34) {
                                    context2.sendBroadcast(intent);
                                    return;
                                } else {
                                    context2.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                    return;
                                }
                            }
                            return;
                        } catch (RuntimeException e11) {
                            C10687u5 c10687u54 = c10616pe.f31753a.f31607f;
                            m36871u(c10687u54);
                            c10687u54.m37580o().m37557b("Failed to persist Deferred Deep Link. exception", e11);
                            return;
                        }
                    }
                }
                C10687u5 c10687u55 = this.f31607f;
                m36871u(c10687u55);
                c10687u55.m37583r().m37559d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                return;
            } catch (JSONException e12) {
                C10687u5 c10687u56 = this.f31607f;
                m36871u(c10687u56);
                c10687u56.m37580o().m37557b("Failed to parse the Deferred Deep Link response. exception", e12);
                return;
            }
        }
        C10687u5 c10687u57 = this.f31607f;
        m36871u(c10687u57);
        c10687u57.m37583r().m37558c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i12), th2);
    }

    /* renamed from: p */
    public final /* synthetic */ void m36902p(C10658s8 c10658s8) {
        C10369a7 c10369a7 = this.f31608g;
        m36871u(c10369a7);
        c10369a7.mo36698h();
        C10521k c10521k = this.f31605d;
        c10521k.m37160u();
        C10745y c10745y = new C10745y(this);
        c10745y.m37093m();
        this.f31620s = c10745y;
        zzdd zzddVar = c10658s8.f32153d;
        C10495i5 c10495i5 = new C10495i5(this, c10658s8.f32152c, zzddVar == null ? 0L : zzddVar.f29494a);
        c10495i5.m36687k();
        this.f31621t = c10495i5;
        C10543l5 c10543l5 = new C10543l5(this);
        c10543l5.m36687k();
        this.f31618q = c10543l5;
        C10598oc c10598oc = new C10598oc(this);
        c10598oc.m36687k();
        this.f31619r = c10598oc;
        C10616pe c10616pe = this.f31610i;
        c10616pe.m37094n();
        this.f31606e.m37094n();
        this.f31621t.m36688l();
        C10692ua c10692ua = new C10692ua(this);
        c10692ua.m36687k();
        this.f31622u = c10692ua;
        c10692ua.m36688l();
        C10687u5 c10687u5 = this.f31607f;
        m36871u(c10687u5);
        C10655s5 c10655s5M37586u = c10687u5.m37586u();
        c10521k.m37135A();
        c10655s5M37586u.m37557b("App measurement initialized, version", 130000L);
        m36871u(c10687u5);
        c10687u5.m37586u().m37556a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strM37069q = c10495i5.m37069q();
        m36869s(c10616pe);
        if (c10616pe.m37417P(strM37069q, c10521k.m37152R())) {
            m36871u(c10687u5);
            c10687u5.m37586u().m37556a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
        } else {
            m36871u(c10687u5);
            c10687u5.m37586u().m37556a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM37069q)));
        }
        m36871u(c10687u5);
        c10687u5.m37587v().m37556a("Debug-level message logging enabled");
        int i11 = this.f31598A;
        AtomicInteger atomicInteger = this.f31600C;
        if (i11 != atomicInteger.get()) {
            m36871u(c10687u5);
            c10687u5.m37580o().m37558c("Not all components initialized", Integer.valueOf(this.f31598A), Integer.valueOf(atomicInteger.get()));
        }
        this.f31623v = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m36903v(com.google.android.gms.internal.measurement.zzdd r14) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10433e7.m36903v(com.google.android.gms.internal.measurement.zzdd):void");
    }

    /* renamed from: w */
    public final C10521k m36904w() {
        return this.f31605d;
    }

    /* renamed from: x */
    public final C10496i6 m36905x() {
        C10496i6 c10496i6 = this.f31606e;
        m36869s(c10496i6);
        return c10496i6;
    }

    /* renamed from: y */
    public final C10687u5 m36906y() {
        C10687u5 c10687u5 = this.f31607f;
        if (c10687u5 == null || !c10687u5.m37091k()) {
            return null;
        }
        return c10687u5;
    }

    /* renamed from: z */
    public final C10471gd m36907z() {
        C10471gd c10471gd = this.f31609h;
        m36870t(c10471gd);
        return c10471gd;
    }
}
