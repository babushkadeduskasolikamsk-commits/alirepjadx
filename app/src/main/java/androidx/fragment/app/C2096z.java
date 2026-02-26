package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.z */
/* loaded from: classes.dex */
public final class C2096z {

    /* renamed from: a */
    public final FragmentManager f7617a;

    /* renamed from: b */
    public final CopyOnWriteArrayList f7618b;

    /* renamed from: androidx.fragment.app.z$a */
    public static final class a {

        /* renamed from: a */
        public final FragmentManager.AbstractC2028l f7619a;

        /* renamed from: b */
        public final boolean f7620b;

        public a(FragmentManager.AbstractC2028l callback, boolean z11) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f7619a = callback;
            this.f7620b = z11;
        }

        /* renamed from: a */
        public final FragmentManager.AbstractC2028l m10136a() {
            return this.f7619a;
        }

        /* renamed from: b */
        public final boolean m10137b() {
            return this.f7620b;
        }
    }

    public C2096z(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.f7617a = fragmentManager;
        this.f7618b = new CopyOnWriteArrayList();
    }

    /* renamed from: a */
    public final void m10120a(Fragment f11, Bundle bundle, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10120a(f11, bundle, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().m9828a(this.f7617a, f11, bundle);
            }
        }
    }

    /* renamed from: b */
    public final void m10121b(Fragment f11, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Context contextM10110f = this.f7617a.m9708G0().m10110f();
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10121b(f11, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().mo9829b(this.f7617a, f11, contextM10110f);
            }
        }
    }

    /* renamed from: c */
    public final void m10122c(Fragment f11, Bundle bundle, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10122c(f11, bundle, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().m9830c(this.f7617a, f11, bundle);
            }
        }
    }

    /* renamed from: d */
    public final void m10123d(Fragment f11, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10123d(f11, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().mo9831d(this.f7617a, f11);
            }
        }
    }

    /* renamed from: e */
    public final void m10124e(Fragment f11, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10124e(f11, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().mo9832e(this.f7617a, f11);
            }
        }
    }

    /* renamed from: f */
    public final void m10125f(Fragment f11, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10125f(f11, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().mo9833f(this.f7617a, f11);
            }
        }
    }

    /* renamed from: g */
    public final void m10126g(Fragment f11, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Context contextM10110f = this.f7617a.m9708G0().m10110f();
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10126g(f11, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().m9834g(this.f7617a, f11, contextM10110f);
            }
        }
    }

    /* renamed from: h */
    public final void m10127h(Fragment f11, Bundle bundle, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10127h(f11, bundle, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().m9835h(this.f7617a, f11, bundle);
            }
        }
    }

    /* renamed from: i */
    public final void m10128i(Fragment f11, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10128i(f11, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().mo9836i(this.f7617a, f11);
            }
        }
    }

    /* renamed from: j */
    public final void m10129j(Fragment f11, Bundle outState, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Intrinsics.checkNotNullParameter(outState, "outState");
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10129j(f11, outState, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().m9837j(this.f7617a, f11, outState);
            }
        }
    }

    /* renamed from: k */
    public final void m10130k(Fragment f11, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10130k(f11, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().m9838k(this.f7617a, f11);
            }
        }
    }

    /* renamed from: l */
    public final void m10131l(Fragment f11, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10131l(f11, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().m9839l(this.f7617a, f11);
            }
        }
    }

    /* renamed from: m */
    public final void m10132m(Fragment f11, View v11, Bundle bundle, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Intrinsics.checkNotNullParameter(v11, "v");
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10132m(f11, v11, bundle, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().mo9840m(this.f7617a, f11, v11, bundle);
            }
        }
    }

    /* renamed from: n */
    public final void m10133n(Fragment f11, boolean z11) {
        Intrinsics.checkNotNullParameter(f11, "f");
        Fragment fragmentM9717J0 = this.f7617a.m9717J0();
        if (fragmentM9717J0 != null) {
            FragmentManager fragmentManagerM9502A2 = fragmentM9717J0.m9502A2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "parent.getParentFragmentManager()");
            fragmentManagerM9502A2.m9714I0().m10133n(f11, true);
        }
        Iterator it = this.f7618b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z11 || aVar.m10137b()) {
                aVar.m10136a().mo9841n(this.f7617a, f11);
            }
        }
    }

    /* renamed from: o */
    public final void m10134o(FragmentManager.AbstractC2028l cb2, boolean z11) {
        Intrinsics.checkNotNullParameter(cb2, "cb");
        this.f7618b.add(new a(cb2, z11));
    }

    /* renamed from: p */
    public final void m10135p(FragmentManager.AbstractC2028l cb2) {
        Intrinsics.checkNotNullParameter(cb2, "cb");
        synchronized (this.f7618b) {
            try {
                int size = this.f7618b.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        break;
                    }
                    if (((a) this.f7618b.get(i11)).m10136a() == cb2) {
                        this.f7618b.remove(i11);
                        break;
                    }
                    i11++;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
