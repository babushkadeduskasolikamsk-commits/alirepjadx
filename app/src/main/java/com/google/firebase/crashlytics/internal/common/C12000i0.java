package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.firebase.crashlytics.internal.common.InterfaceC12002j0;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import i10.AbstractC15274l;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import l40.AbstractC18862k;
import l40.InterfaceC18858g;
import p315j$.util.Objects;
import t30.C21734g;

/* renamed from: com.google.firebase.crashlytics.internal.common.i0 */
/* loaded from: classes.dex */
public class C12000i0 implements InterfaceC12002j0 {

    /* renamed from: g */
    public static final Pattern f36255g = Pattern.compile("[^\\p{Alnum}]");

    /* renamed from: h */
    public static final String f36256h = Pattern.quote("/");

    /* renamed from: a */
    public final C12004k0 f36257a;

    /* renamed from: b */
    public final Context f36258b;

    /* renamed from: c */
    public final String f36259c;

    /* renamed from: d */
    public final InterfaceC18858g f36260d;

    /* renamed from: e */
    public final C11992e0 f36261e;

    /* renamed from: f */
    public InterfaceC12002j0.a f36262f;

    public C12000i0(Context context, String str, InterfaceC18858g interfaceC18858g, C11992e0 c11992e0) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f36258b = context;
        this.f36259c = str;
        this.f36260d = interfaceC18858g;
        this.f36261e = c11992e0;
        this.f36257a = new C12004k0();
    }

    /* renamed from: c */
    public static String m43221c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    /* renamed from: e */
    public static String m43222e(String str) {
        return f36255g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    /* renamed from: k */
    public static boolean m43223k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    @Override // com.google.firebase.crashlytics.internal.common.InterfaceC12002j0
    /* renamed from: a */
    public synchronized InterfaceC12002j0.a mo43224a() {
        if (!m43234n()) {
            return this.f36262f;
        }
        C21734g.m69545f().m69553i("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesM43132q = CommonUtils.m43132q(this.f36258b);
        String string = sharedPreferencesM43132q.getString("firebase.installation.id", null);
        C21734g.m69545f().m69553i("Cached Firebase Installation ID: " + string);
        if (this.f36261e.m43193d()) {
            C11998h0 c11998h0M43226d = m43226d(false);
            C21734g.m69545f().m69553i("Fetched Firebase Installation ID: " + c11998h0M43226d.m43220b());
            if (c11998h0M43226d.m43220b() == null) {
                c11998h0M43226d = new C11998h0(string == null ? m43221c() : string, null);
            }
            if (Objects.equals(c11998h0M43226d.m43220b(), string)) {
                this.f36262f = InterfaceC12002j0.a.m43235a(m43232l(sharedPreferencesM43132q), c11998h0M43226d);
            } else {
                this.f36262f = InterfaceC12002j0.a.m43235a(m43225b(c11998h0M43226d.m43220b(), sharedPreferencesM43132q), c11998h0M43226d);
            }
        } else if (m43223k(string)) {
            this.f36262f = InterfaceC12002j0.a.m43236b(m43232l(sharedPreferencesM43132q));
        } else {
            this.f36262f = InterfaceC12002j0.a.m43236b(m43225b(m43221c(), sharedPreferencesM43132q));
        }
        C21734g.m69545f().m69553i("Install IDs: " + this.f36262f);
        return this.f36262f;
    }

    /* renamed from: b */
    public final synchronized String m43225b(String str, SharedPreferences sharedPreferences) {
        String strM43222e;
        strM43222e = m43222e(UUID.randomUUID().toString());
        C21734g.m69545f().m69553i("Created new Crashlytics installation ID: " + strM43222e + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strM43222e).putString("firebase.installation.id", str).apply();
        return strM43222e;
    }

    /* renamed from: d */
    public C11998h0 m43226d(boolean z11) {
        String strMo60579b;
        CrashlyticsWorkers.m43374e();
        String str = null;
        if (z11) {
            try {
                strMo60579b = ((AbstractC18862k) AbstractC15274l.m53183b(this.f36260d.mo43530a(false), 10000L, TimeUnit.MILLISECONDS)).mo60579b();
            } catch (Exception e11) {
                C21734g.m69545f().m69556l("Error getting Firebase authentication token.", e11);
            }
        } else {
            strMo60579b = null;
        }
        try {
            str = (String) AbstractC15274l.m53183b(this.f36260d.getId(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e12) {
            C21734g.m69545f().m69556l("Error getting Firebase installation id.", e12);
        }
        return new C11998h0(str, strMo60579b);
    }

    /* renamed from: f */
    public String m43227f() {
        return this.f36259c;
    }

    /* renamed from: g */
    public String m43228g() {
        return this.f36257a.m43245a(this.f36258b);
    }

    /* renamed from: h */
    public String m43229h() {
        return String.format(Locale.US, "%s/%s", m43233m(Build.MANUFACTURER), m43233m(Build.MODEL));
    }

    /* renamed from: i */
    public String m43230i() {
        return m43233m(Build.VERSION.INCREMENTAL);
    }

    /* renamed from: j */
    public String m43231j() {
        return m43233m(Build.VERSION.RELEASE);
    }

    /* renamed from: l */
    public final String m43232l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    /* renamed from: m */
    public final String m43233m(String str) {
        return str.replaceAll(f36256h, "");
    }

    /* renamed from: n */
    public final boolean m43234n() {
        InterfaceC12002j0.a aVar = this.f36262f;
        if (aVar != null) {
            return aVar.mo43177e() == null && this.f36261e.m43193d();
        }
        return true;
    }
}
