package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.view.InterfaceC2179v0;
import androidx.view.Lifecycle;
import p315j$.util.Objects;
import p353k3.AbstractC17653b;

/* renamed from: androidx.fragment.app.m0 */
/* loaded from: classes.dex */
public class C2071m0 {

    /* renamed from: a */
    public final C2096z f7513a;

    /* renamed from: b */
    public final C2073n0 f7514b;

    /* renamed from: c */
    public final Fragment f7515c;

    /* renamed from: d */
    public boolean f7516d = false;

    /* renamed from: e */
    public int f7517e = -1;

    /* renamed from: androidx.fragment.app.m0$a */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f7518a;

        public a(View view) {
            this.f7518a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f7518a.removeOnAttachStateChangeListener(this);
            ViewCompat.m7296v0(this.f7518a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: androidx.fragment.app.m0$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7520a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            f7520a = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7520a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7520a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7520a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C2071m0(C2096z c2096z, C2073n0 c2073n0, Fragment fragment) {
        this.f7513a = c2096z;
        this.f7514b = c2073n0;
        this.f7515c = fragment;
    }

    /* renamed from: a */
    public void m9968a() {
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7515c);
        }
        Bundle bundle = this.f7515c.f7251b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f7515c.m9542O3(bundle2);
        this.f7513a.m10120a(this.f7515c, bundle2, false);
    }

    /* renamed from: b */
    public void m9969b() {
        Fragment fragmentM9689t0 = FragmentManager.m9689t0(this.f7515c.f7234I);
        Fragment fragmentM9640z2 = this.f7515c.m9640z2();
        if (fragmentM9689t0 != null && !fragmentM9689t0.equals(fragmentM9640z2)) {
            Fragment fragment = this.f7515c;
            FragmentStrictMode.m10095k(fragment, fragmentM9689t0, fragment.f7280z);
        }
        int iM10000j = this.f7514b.m10000j(this.f7515c);
        Fragment fragment2 = this.f7515c;
        fragment2.f7234I.addView(fragment2.f7235J, iM10000j);
    }

    /* renamed from: c */
    public void m9970c() {
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7515c);
        }
        Fragment fragment = this.f7515c;
        Fragment fragment2 = fragment.f7258h;
        C2071m0 c2071m0M10004n = null;
        if (fragment2 != null) {
            C2071m0 c2071m0M10004n2 = this.f7514b.m10004n(fragment2.f7256f);
            if (c2071m0M10004n2 == null) {
                throw new IllegalStateException("Fragment " + this.f7515c + " declared target fragment " + this.f7515c.f7258h + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f7515c;
            fragment3.f7259i = fragment3.f7258h.f7256f;
            fragment3.f7258h = null;
            c2071m0M10004n = c2071m0M10004n2;
        } else {
            String str = fragment.f7259i;
            if (str != null && (c2071m0M10004n = this.f7514b.m10004n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f7515c + " declared target fragment " + this.f7515c.f7259i + " that does not belong to this FragmentManager!");
            }
        }
        if (c2071m0M10004n != null) {
            c2071m0M10004n.m9980m();
        }
        Fragment fragment4 = this.f7515c;
        fragment4.f7276v = fragment4.f7275u.m9708G0();
        Fragment fragment5 = this.f7515c;
        fragment5.f7278x = fragment5.f7275u.m9717J0();
        this.f7513a.m10126g(this.f7515c, false);
        this.f7515c.m9544P3();
        this.f7513a.m10121b(this.f7515c, false);
    }

    /* renamed from: d */
    public int m9971d() {
        Fragment fragment = this.f7515c;
        if (fragment.f7275u == null) {
            return fragment.f7250a;
        }
        int iMin = this.f7517e;
        int i11 = b.f7520a[fragment.f7245V.ordinal()];
        if (i11 != 1) {
            iMin = i11 != 2 ? i11 != 3 ? i11 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0) : Math.min(iMin, 1) : Math.min(iMin, 5);
        }
        Fragment fragment2 = this.f7515c;
        if (fragment2.f7267p) {
            if (fragment2.f7269q) {
                iMin = Math.max(this.f7517e, 2);
                View view = this.f7515c.f7235J;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f7517e < 4 ? Math.min(iMin, fragment2.f7250a) : Math.min(iMin, 1);
            }
        }
        if (!this.f7515c.f7263l) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment3 = this.f7515c;
        ViewGroup viewGroup = fragment3.f7234I;
        SpecialEffectsController.Operation.LifecycleImpact lifecycleImpactM9883s = viewGroup != null ? SpecialEffectsController.m9866u(viewGroup, fragment3.m9502A2()).m9883s(this) : null;
        if (lifecycleImpactM9883s == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (lifecycleImpactM9883s == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment4 = this.f7515c;
            if (fragment4.f7264m) {
                iMin = fragment4.m9571b3() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment5 = this.f7515c;
        if (fragment5.f7236K && fragment5.f7250a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (this.f7515c.f7265n) {
            iMin = Math.max(iMin, 3);
        }
        if (FragmentManager.m9674T0(2)) {
            Objects.toString(this.f7515c);
        }
        return iMin;
    }

    /* renamed from: e */
    public void m9972e() {
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7515c);
        }
        Bundle bundle = this.f7515c.f7251b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f7515c;
        if (fragment.f7243R) {
            fragment.f7250a = 1;
            fragment.m9630v4();
        } else {
            this.f7513a.m10127h(fragment, bundle2, false);
            this.f7515c.m9550S3(bundle2);
            this.f7513a.m10122c(this.f7515c, bundle2, false);
        }
    }

    /* renamed from: f */
    public void m9973f() throws Resources.NotFoundException {
        String resourceName;
        if (this.f7515c.f7267p) {
            return;
        }
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7515c);
        }
        Bundle bundle = this.f7515c.f7251b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterM9563Y3 = this.f7515c.m9563Y3(bundle2);
        Fragment fragment = this.f7515c;
        ViewGroup viewGroup2 = fragment.f7234I;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i11 = fragment.f7280z;
            if (i11 != 0) {
                if (i11 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f7515c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.f7275u.m9694B0().mo9647c(this.f7515c.f7280z);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f7515c;
                    if (!fragment2.f7271r) {
                        try {
                            resourceName = fragment2.m9520G2().getResourceName(this.f7515c.f7280z);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f7515c.f7280z) + " (" + resourceName + ") for fragment " + this.f7515c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    FragmentStrictMode.m10094j(this.f7515c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f7515c;
        fragment3.f7234I = viewGroup;
        fragment3.mo9554U3(layoutInflaterM9563Y3, viewGroup, bundle2);
        if (this.f7515c.f7235J != null) {
            if (FragmentManager.m9674T0(3)) {
                Objects.toString(this.f7515c);
            }
            this.f7515c.f7235J.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f7515c;
            fragment4.f7235J.setTag(AbstractC17653b.f52414a, fragment4);
            if (viewGroup != null) {
                m9969b();
            }
            Fragment fragment5 = this.f7515c;
            if (fragment5.f7227B) {
                fragment5.f7235J.setVisibility(8);
            }
            if (this.f7515c.f7235J.isAttachedToWindow()) {
                ViewCompat.m7296v0(this.f7515c.f7235J);
            } else {
                View view = this.f7515c.f7235J;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f7515c.m9602l4();
            C2096z c2096z = this.f7513a;
            Fragment fragment6 = this.f7515c;
            c2096z.m10132m(fragment6, fragment6.f7235J, bundle2, false);
            int visibility = this.f7515c.f7235J.getVisibility();
            this.f7515c.m9516E4(this.f7515c.f7235J.getAlpha());
            Fragment fragment7 = this.f7515c;
            if (fragment7.f7234I != null && visibility == 0) {
                View viewFindFocus = fragment7.f7235J.findFocus();
                if (viewFindFocus != null) {
                    this.f7515c.m9504A4(viewFindFocus);
                    if (FragmentManager.m9674T0(2)) {
                        viewFindFocus.toString();
                        Objects.toString(this.f7515c);
                    }
                }
                this.f7515c.f7235J.setAlpha(0.0f);
            }
        }
        this.f7515c.f7250a = 2;
    }

    /* renamed from: g */
    public void m9974g() {
        Fragment fragmentM9996f;
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7515c);
        }
        Fragment fragment = this.f7515c;
        boolean zIsChangingConfigurations = true;
        boolean z11 = fragment.f7264m && !fragment.m9571b3();
        if (z11) {
            Fragment fragment2 = this.f7515c;
            if (!fragment2.f7266o) {
                this.f7514b.m9990B(fragment2.f7256f, null);
            }
        }
        if (!z11 && !this.f7514b.m10006p().m9951d0(this.f7515c)) {
            String str = this.f7515c.f7259i;
            if (str != null && (fragmentM9996f = this.f7514b.m9996f(str)) != null && fragmentM9996f.f7229D) {
                this.f7515c.f7258h = fragmentM9996f;
            }
            this.f7515c.f7250a = 0;
            return;
        }
        AbstractC2090v abstractC2090v = this.f7515c.f7276v;
        if (abstractC2090v instanceof InterfaceC2179v0) {
            zIsChangingConfigurations = this.f7514b.m10006p().m9948a0();
        } else if (abstractC2090v.m10110f() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) abstractC2090v.m10110f()).isChangingConfigurations();
        }
        if ((z11 && !this.f7515c.f7266o) || zIsChangingConfigurations) {
            this.f7514b.m10006p().m9941S(this.f7515c, false);
        }
        this.f7515c.m9556V3();
        this.f7513a.m10123d(this.f7515c, false);
        for (C2071m0 c2071m0 : this.f7514b.m10001k()) {
            if (c2071m0 != null) {
                Fragment fragmentM9978k = c2071m0.m9978k();
                if (this.f7515c.f7256f.equals(fragmentM9978k.f7259i)) {
                    fragmentM9978k.f7258h = this.f7515c;
                    fragmentM9978k.f7259i = null;
                }
            }
        }
        Fragment fragment3 = this.f7515c;
        String str2 = fragment3.f7259i;
        if (str2 != null) {
            fragment3.f7258h = this.f7514b.m9996f(str2);
        }
        this.f7514b.m10009s(this);
    }

    /* renamed from: h */
    public void m9975h() {
        View view;
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7515c);
        }
        Fragment fragment = this.f7515c;
        ViewGroup viewGroup = fragment.f7234I;
        if (viewGroup != null && (view = fragment.f7235J) != null) {
            viewGroup.removeView(view);
        }
        this.f7515c.m9558W3();
        this.f7513a.m10133n(this.f7515c, false);
        Fragment fragment2 = this.f7515c;
        fragment2.f7234I = null;
        fragment2.f7235J = null;
        fragment2.f7247X = null;
        fragment2.f7248Y.mo10283o(null);
        this.f7515c.f7269q = false;
    }

    /* renamed from: i */
    public void m9976i() {
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7515c);
        }
        this.f7515c.m9560X3();
        this.f7513a.m10124e(this.f7515c, false);
        Fragment fragment = this.f7515c;
        fragment.f7250a = -1;
        fragment.f7276v = null;
        fragment.f7278x = null;
        fragment.f7275u = null;
        if ((!fragment.f7264m || fragment.m9571b3()) && !this.f7514b.m10006p().m9951d0(this.f7515c)) {
            return;
        }
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7515c);
        }
        this.f7515c.m9557W2();
    }

    /* renamed from: j */
    public void m9977j() {
        Fragment fragment = this.f7515c;
        if (fragment.f7267p && fragment.f7269q && !fragment.f7273s) {
            if (FragmentManager.m9674T0(3)) {
                Objects.toString(this.f7515c);
            }
            Bundle bundle = this.f7515c.f7251b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f7515c;
            fragment2.mo9554U3(fragment2.m9563Y3(bundle2), null, bundle2);
            View view = this.f7515c.f7235J;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f7515c;
                fragment3.f7235J.setTag(AbstractC17653b.f52414a, fragment3);
                Fragment fragment4 = this.f7515c;
                if (fragment4.f7227B) {
                    fragment4.f7235J.setVisibility(8);
                }
                this.f7515c.m9602l4();
                C2096z c2096z = this.f7513a;
                Fragment fragment5 = this.f7515c;
                c2096z.m10132m(fragment5, fragment5.f7235J, bundle2, false);
                this.f7515c.f7250a = 2;
            }
        }
    }

    /* renamed from: k */
    public Fragment m9978k() {
        return this.f7515c;
    }

    /* renamed from: l */
    public final boolean m9979l(View view) {
        if (view == this.f7515c.f7235J) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f7515c.f7235J) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public void m9980m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f7516d) {
            if (FragmentManager.m9674T0(2)) {
                Objects.toString(m9978k());
                return;
            }
            return;
        }
        try {
            this.f7516d = true;
            boolean z11 = false;
            while (true) {
                int iM9971d = m9971d();
                Fragment fragment = this.f7515c;
                int i11 = fragment.f7250a;
                if (iM9971d == i11) {
                    if (!z11 && i11 == -1 && fragment.f7264m && !fragment.m9571b3() && !this.f7515c.f7266o) {
                        if (FragmentManager.m9674T0(3)) {
                            Objects.toString(this.f7515c);
                        }
                        this.f7514b.m10006p().m9941S(this.f7515c, true);
                        this.f7514b.m10009s(this);
                        if (FragmentManager.m9674T0(3)) {
                            Objects.toString(this.f7515c);
                        }
                        this.f7515c.m9557W2();
                    }
                    Fragment fragment2 = this.f7515c;
                    if (fragment2.f7241P) {
                        if (fragment2.f7235J != null && (viewGroup = fragment2.f7234I) != null) {
                            SpecialEffectsController specialEffectsControllerM9866u = SpecialEffectsController.m9866u(viewGroup, fragment2.m9502A2());
                            if (this.f7515c.f7227B) {
                                specialEffectsControllerM9866u.m9875k(this);
                            } else {
                                specialEffectsControllerM9866u.m9877m(this);
                            }
                        }
                        Fragment fragment3 = this.f7515c;
                        FragmentManager fragmentManager = fragment3.f7275u;
                        if (fragmentManager != null) {
                            fragmentManager.m9740R0(fragment3);
                        }
                        Fragment fragment4 = this.f7515c;
                        fragment4.f7241P = false;
                        fragment4.mo9638y3(fragment4.f7227B);
                        this.f7515c.f7277w.m9730O();
                    }
                    this.f7516d = false;
                    return;
                }
                if (iM9971d <= i11) {
                    switch (i11 - 1) {
                        case -1:
                            m9976i();
                            break;
                        case 0:
                            if (fragment.f7266o && this.f7514b.m10007q(fragment.f7256f) == null) {
                                this.f7514b.m9990B(this.f7515c.f7256f, m9984q());
                            }
                            m9974g();
                            break;
                        case 1:
                            m9975h();
                            this.f7515c.f7250a = 1;
                            break;
                        case 2:
                            fragment.f7269q = false;
                            fragment.f7250a = 2;
                            break;
                        case 3:
                            if (FragmentManager.m9674T0(3)) {
                                Objects.toString(this.f7515c);
                            }
                            Fragment fragment5 = this.f7515c;
                            if (fragment5.f7266o) {
                                this.f7514b.m9990B(fragment5.f7256f, m9984q());
                            } else if (fragment5.f7235J != null && fragment5.f7252c == null) {
                                m9985r();
                            }
                            Fragment fragment6 = this.f7515c;
                            if (fragment6.f7235J != null && (viewGroup2 = fragment6.f7234I) != null) {
                                SpecialEffectsController.m9866u(viewGroup2, fragment6.m9502A2()).m9876l(this);
                            }
                            this.f7515c.f7250a = 3;
                            break;
                        case 4:
                            m9988u();
                            break;
                        case 5:
                            fragment.f7250a = 5;
                            break;
                        case 6:
                            m9981n();
                            break;
                    }
                } else {
                    switch (i11 + 1) {
                        case 0:
                            m9970c();
                            break;
                        case 1:
                            m9972e();
                            break;
                        case 2:
                            m9977j();
                            m9973f();
                            break;
                        case 3:
                            m9968a();
                            break;
                        case 4:
                            if (fragment.f7235J != null && (viewGroup3 = fragment.f7234I) != null) {
                                SpecialEffectsController.m9866u(viewGroup3, fragment.m9502A2()).m9874j(SpecialEffectsController.Operation.State.from(this.f7515c.f7235J.getVisibility()), this);
                            }
                            this.f7515c.f7250a = 4;
                            break;
                        case 5:
                            m9987t();
                            break;
                        case 6:
                            fragment.f7250a = 6;
                            break;
                        case 7:
                            m9983p();
                            break;
                    }
                }
                z11 = true;
            }
        } catch (Throwable th2) {
            this.f7516d = false;
            throw th2;
        }
    }

    /* renamed from: n */
    public void m9981n() {
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7515c);
        }
        this.f7515c.m9578d4();
        this.f7513a.m10125f(this.f7515c, false);
    }

    /* renamed from: o */
    public void m9982o(ClassLoader classLoader) {
        Bundle bundle = this.f7515c.f7251b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f7515c.f7251b.getBundle("savedInstanceState") == null) {
            this.f7515c.f7251b.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.f7515c;
            fragment.f7252c = fragment.f7251b.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.f7515c;
            fragment2.f7254d = fragment2.f7251b.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) this.f7515c.f7251b.getParcelable("state");
            if (fragmentState != null) {
                Fragment fragment3 = this.f7515c;
                fragment3.f7259i = fragmentState.f7424l;
                fragment3.f7260j = fragmentState.f7425m;
                Boolean bool = fragment3.f7255e;
                if (bool != null) {
                    fragment3.f7237L = bool.booleanValue();
                    this.f7515c.f7255e = null;
                } else {
                    fragment3.f7237L = fragmentState.f7426n;
                }
            }
            Fragment fragment4 = this.f7515c;
            if (fragment4.f7237L) {
                return;
            }
            fragment4.f7236K = true;
        } catch (BadParcelableException e11) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + m9978k(), e11);
        }
    }

    /* renamed from: p */
    public void m9983p() {
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7515c);
        }
        View viewM9614q2 = this.f7515c.m9614q2();
        if (viewM9614q2 != null && m9979l(viewM9614q2)) {
            viewM9614q2.requestFocus();
            if (FragmentManager.m9674T0(2)) {
                viewM9614q2.toString();
                Objects.toString(this.f7515c);
                Objects.toString(this.f7515c.f7235J.findFocus());
            }
        }
        this.f7515c.m9504A4(null);
        this.f7515c.m9590h4();
        this.f7513a.m10128i(this.f7515c, false);
        this.f7514b.m9990B(this.f7515c.f7256f, null);
        Fragment fragment = this.f7515c;
        fragment.f7251b = null;
        fragment.f7252c = null;
        fragment.f7254d = null;
    }

    /* renamed from: q */
    public Bundle m9984q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f7515c;
        if (fragment.f7250a == -1 && (bundle = fragment.f7251b) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(this.f7515c));
        if (this.f7515c.f7250a > -1) {
            Bundle bundle3 = new Bundle();
            this.f7515c.m9593i4(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f7513a.m10129j(this.f7515c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f7515c.f7253c0.m13085e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleM9697C1 = this.f7515c.f7277w.m9697C1();
            if (!bundleM9697C1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleM9697C1);
            }
            if (this.f7515c.f7235J != null) {
                m9985r();
            }
            SparseArray<? extends Parcelable> sparseArray = this.f7515c.f7252c;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f7515c.f7254d;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f7515c.f7257g;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    /* renamed from: r */
    public void m9985r() {
        if (this.f7515c.f7235J == null) {
            return;
        }
        if (FragmentManager.m9674T0(2)) {
            Objects.toString(this.f7515c);
            Objects.toString(this.f7515c.f7235J);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f7515c.f7235J.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f7515c.f7252c = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f7515c.f7247X.m10086e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f7515c.f7254d = bundle;
    }

    /* renamed from: s */
    public void m9986s(int i11) {
        this.f7517e = i11;
    }

    /* renamed from: t */
    public void m9987t() {
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7515c);
        }
        this.f7515c.m9596j4();
        this.f7513a.m10130k(this.f7515c, false);
    }

    /* renamed from: u */
    public void m9988u() {
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7515c);
        }
        this.f7515c.m9599k4();
        this.f7513a.m10131l(this.f7515c, false);
    }

    public C2071m0(C2096z c2096z, C2073n0 c2073n0, ClassLoader classLoader, AbstractC2088u abstractC2088u, Bundle bundle) {
        this.f7513a = c2096z;
        this.f7514b = c2073n0;
        Fragment fragmentM9852a = ((FragmentState) bundle.getParcelable("state")).m9852a(abstractC2088u, classLoader);
        this.f7515c = fragmentM9852a;
        fragmentM9852a.f7251b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentM9852a.m9642z4(bundle2);
        if (FragmentManager.m9674T0(2)) {
            Objects.toString(fragmentM9852a);
        }
    }

    public C2071m0(C2096z c2096z, C2073n0 c2073n0, Fragment fragment, Bundle bundle) {
        this.f7513a = c2096z;
        this.f7514b = c2073n0;
        this.f7515c = fragment;
        fragment.f7252c = null;
        fragment.f7254d = null;
        fragment.f7274t = 0;
        fragment.f7269q = false;
        fragment.f7263l = false;
        Fragment fragment2 = fragment.f7258h;
        fragment.f7259i = fragment2 != null ? fragment2.f7256f : null;
        fragment.f7258h = null;
        fragment.f7251b = bundle;
        fragment.f7257g = bundle.getBundle("arguments");
    }
}
