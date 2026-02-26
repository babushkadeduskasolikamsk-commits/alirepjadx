package s30;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.firebase.C12096f;
import com.google.firebase.crashlytics.internal.common.C11983a;
import com.google.firebase.crashlytics.internal.common.C11992e0;
import com.google.firebase.crashlytics.internal.common.C11993f;
import com.google.firebase.crashlytics.internal.common.C12000i0;
import com.google.firebase.crashlytics.internal.common.C12005l;
import com.google.firebase.crashlytics.internal.common.C12028y;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.settings.C12079f;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import i10.InterfaceC15262f;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import k40.InterfaceC17675a;
import l40.InterfaceC18858g;
import t30.C21731d;
import t30.C21733f;
import t30.C21734g;
import t30.C21738k;
import x30.C22901b;
import y30.C23132g;

/* renamed from: s30.i */
/* loaded from: classes.dex */
public class C21415i {

    /* renamed from: a */
    public final C12028y f63404a;

    public C21415i(C12028y c12028y) {
        this.f63404a = c12028y;
    }

    /* renamed from: b */
    public static C21415i m68740b() {
        C21415i c21415i = (C21415i) C12096f.m43488m().m43497j(C21415i.class);
        if (c21415i != null) {
            return c21415i;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    /* renamed from: c */
    public static C21415i m68741c(C12096f c12096f, InterfaceC18858g interfaceC18858g, InterfaceC17675a interfaceC17675a, InterfaceC17675a interfaceC17675a2, InterfaceC17675a interfaceC17675a3, ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3) {
        Context contextM43498l = c12096f.m43498l();
        String packageName = contextM43498l.getPackageName();
        C21734g.m69545f().m69551g("Initializing Firebase Crashlytics " + C12028y.m43351n() + " for " + packageName);
        CrashlyticsWorkers crashlyticsWorkers = new CrashlyticsWorkers(executorService, executorService2);
        C23132g c23132g = new C23132g(contextM43498l);
        C11992e0 c11992e0 = new C11992e0(c12096f);
        C12000i0 c12000i0 = new C12000i0(contextM43498l, packageName, interfaceC18858g, c11992e0);
        C21731d c21731d = new C21731d(interfaceC17675a);
        C21410d c21410d = new C21410d(interfaceC17675a2);
        C12005l c12005l = new C12005l(c11992e0, c23132g);
        FirebaseSessionsDependencies.m44409e(c12005l);
        C12028y c12028y = new C12028y(c12096f, c12000i0, c21731d, c11992e0, c21410d.m68730e(), c21410d.m68729d(), c23132g, c12005l, new C21738k(interfaceC17675a3), crashlyticsWorkers);
        String strM43628c = c12096f.m43500p().m43628c();
        String strM43128m = CommonUtils.m43128m(contextM43498l);
        List<C11993f> listM43125j = CommonUtils.m43125j(contextM43498l);
        C21734g.m69545f().m69547b("Mapping file ID is: " + strM43128m);
        for (C11993f c11993f : listM43125j) {
            C21734g.m69545f().m69547b(String.format("Build id for %s on %s: %s", c11993f.m43201c(), c11993f.m43199a(), c11993f.m43200b()));
        }
        try {
            C11983a c11983aM43142a = C11983a.m43142a(contextM43498l, c12000i0, strM43628c, strM43128m, listM43125j, new C21733f(contextM43498l));
            C21734g.m69545f().m69553i("Installer package name is: " + c11983aM43142a.f36199d);
            C12079f c12079fM43428l = C12079f.m43428l(contextM43498l, strM43628c, c12000i0, new C22901b(), c11983aM43142a.f36201f, c11983aM43142a.f36202g, c23132g, c11992e0);
            c12079fM43428l.m43434o(crashlyticsWorkers).mo37722f(executorService3, new InterfaceC15262f() { // from class: s30.h
                @Override // i10.InterfaceC15262f
                public final void onFailure(Exception exc) {
                    C21734g.m69545f().m69550e("Error fetching settings.", exc);
                }
            });
            if (c12028y.m43362t(c11983aM43142a, c12079fM43428l)) {
                c12028y.m43356l(c12079fM43428l);
            }
            return new C21415i(c12028y);
        } catch (PackageManager.NameNotFoundException e11) {
            C21734g.m69545f().m69550e("Error retrieving app package info.", e11);
            return null;
        }
    }

    /* renamed from: d */
    public void m68742d(String str) {
        this.f63404a.m43358p(str);
    }

    /* renamed from: e */
    public void m68743e(Throwable th2) {
        if (th2 == null) {
            C21734g.m69545f().m69555k("A null value was passed to recordException. Ignoring.");
        } else {
            this.f63404a.m43359q(th2, Collections.EMPTY_MAP);
        }
    }

    /* renamed from: f */
    public void m68744f(Throwable th2, C21413g c21413g) {
        if (th2 == null) {
            C21734g.m69545f().m69555k("A null value was passed to recordException. Ignoring.");
        } else {
            this.f63404a.m43359q(th2, c21413g.f63402a);
        }
    }

    /* renamed from: g */
    public void m68745g(boolean z11) {
        this.f63404a.m43363u(Boolean.valueOf(z11));
    }

    /* renamed from: h */
    public void m68746h(String str, double d11) {
        this.f63404a.m43364v(str, Double.toString(d11));
    }

    /* renamed from: i */
    public void m68747i(String str, float f11) {
        this.f63404a.m43364v(str, Float.toString(f11));
    }

    /* renamed from: j */
    public void m68748j(String str, int i11) {
        this.f63404a.m43364v(str, Integer.toString(i11));
    }

    /* renamed from: k */
    public void m68749k(String str, long j11) {
        this.f63404a.m43364v(str, Long.toString(j11));
    }

    /* renamed from: l */
    public void m68750l(String str, String str2) {
        this.f63404a.m43364v(str, str2);
    }

    /* renamed from: m */
    public void m68751m(String str, boolean z11) {
        this.f63404a.m43364v(str, Boolean.toString(z11));
    }

    /* renamed from: n */
    public void m68752n(String str) {
        this.f63404a.m43365w(str);
    }
}
