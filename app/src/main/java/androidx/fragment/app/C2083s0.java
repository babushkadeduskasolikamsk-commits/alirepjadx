package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.view.C2159l0;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.C2182x;
import androidx.view.C2768c;
import androidx.view.C2769d;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import androidx.view.InterfaceC2770e;
import androidx.view.Lifecycle;
import androidx.view.SavedStateHandleSupport;
import p483p3.AbstractC20042a;
import p483p3.C20045d;

/* renamed from: androidx.fragment.app.s0 */
/* loaded from: classes.dex */
public class C2083s0 implements InterfaceC2164o, InterfaceC2770e, InterfaceC2179v0 {

    /* renamed from: a */
    public final Fragment f7589a;

    /* renamed from: b */
    public final C2177u0 f7590b;

    /* renamed from: c */
    public final Runnable f7591c;

    /* renamed from: d */
    public C2169q0.b f7592d;

    /* renamed from: e */
    public C2182x f7593e = null;

    /* renamed from: f */
    public C2769d f7594f = null;

    public C2083s0(Fragment fragment, C2177u0 c2177u0, Runnable runnable) {
        this.f7589a = fragment;
        this.f7590b = c2177u0;
        this.f7591c = runnable;
    }

    @Override // androidx.view.InterfaceC2178v
    /* renamed from: U1 */
    public Lifecycle mo1133U1() {
        m10083b();
        return this.f7593e;
    }

    @Override // androidx.view.InterfaceC2179v0
    /* renamed from: W */
    public C2177u0 mo1134W() {
        m10083b();
        return this.f7590b;
    }

    /* renamed from: a */
    public void m10082a(Lifecycle.Event event) {
        this.f7593e.m10431i(event);
    }

    /* renamed from: b */
    public void m10083b() {
        if (this.f7593e == null) {
            this.f7593e = new C2182x(this);
            C2769d c2769dM13081a = C2769d.m13081a(this);
            this.f7594f = c2769dM13081a;
            c2769dM13081a.m13083c();
            this.f7591c.run();
        }
    }

    @Override // androidx.view.InterfaceC2164o
    /* renamed from: b1 */
    public C2169q0.b mo1136b1() {
        Application application;
        C2169q0.b bVarMo1136b1 = this.f7589a.mo1136b1();
        if (!bVarMo1136b1.equals(this.f7589a.f7249Z)) {
            this.f7592d = bVarMo1136b1;
            return bVarMo1136b1;
        }
        if (this.f7592d == null) {
            Context applicationContext = this.f7589a.m9619r4().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.f7589a;
            this.f7592d = new C2159l0(application, fragment, fragment.m9588h2());
        }
        return this.f7592d;
    }

    /* renamed from: c */
    public boolean m10084c() {
        return this.f7593e != null;
    }

    @Override // androidx.view.InterfaceC2164o
    /* renamed from: c1 */
    public AbstractC20042a mo1137c1() {
        Application application;
        Context applicationContext = this.f7589a.m9619r4().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C20045d c20045d = new C20045d();
        if (application != null) {
            c20045d.m64330c(C2169q0.a.f7867g, application);
        }
        c20045d.m64330c(SavedStateHandleSupport.f7770a, this.f7589a);
        c20045d.m64330c(SavedStateHandleSupport.f7771b, this);
        if (this.f7589a.m9588h2() != null) {
            c20045d.m64330c(SavedStateHandleSupport.f7772c, this.f7589a.m9588h2());
        }
        return c20045d;
    }

    /* renamed from: d */
    public void m10085d(Bundle bundle) {
        this.f7594f.m13084d(bundle);
    }

    /* renamed from: e */
    public void m10086e(Bundle bundle) {
        this.f7594f.m13085e(bundle);
    }

    @Override // androidx.view.InterfaceC2770e
    /* renamed from: e0 */
    public C2768c mo1138e0() {
        m10083b();
        return this.f7594f.m13082b();
    }

    /* renamed from: f */
    public void m10087f(Lifecycle.State state) {
        this.f7593e.m10437o(state);
    }
}
