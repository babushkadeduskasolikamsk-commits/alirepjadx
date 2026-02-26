package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.core.view.AbstractC1687k0;
import androidx.core.view.C1683i0;
import androidx.core.view.ViewCompat;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18819e;
import p378l0.AbstractC18820f;
import p378l0.AbstractC18822h;
import p378l0.AbstractC18824j;
import p404m0.AbstractC19008a;
import p539r0.C20573a;

/* renamed from: androidx.appcompat.widget.s0 */
/* loaded from: classes3.dex */
public class C0671s0 implements InterfaceC0674u {

    /* renamed from: a */
    public Toolbar f2471a;

    /* renamed from: b */
    public int f2472b;

    /* renamed from: c */
    public View f2473c;

    /* renamed from: d */
    public View f2474d;

    /* renamed from: e */
    public Drawable f2475e;

    /* renamed from: f */
    public Drawable f2476f;

    /* renamed from: g */
    public Drawable f2477g;

    /* renamed from: h */
    public boolean f2478h;

    /* renamed from: i */
    public CharSequence f2479i;

    /* renamed from: j */
    public CharSequence f2480j;

    /* renamed from: k */
    public CharSequence f2481k;

    /* renamed from: l */
    public Window.Callback f2482l;

    /* renamed from: m */
    public boolean f2483m;

    /* renamed from: n */
    public ActionMenuPresenter f2484n;

    /* renamed from: o */
    public int f2485o;

    /* renamed from: p */
    public int f2486p;

    /* renamed from: q */
    public Drawable f2487q;

    /* renamed from: androidx.appcompat.widget.s0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final C20573a f2488a;

        public a() {
            this.f2488a = new C20573a(C0671s0.this.f2471a.getContext(), 0, R.id.home, 0, 0, C0671s0.this.f2479i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0671s0 c0671s0 = C0671s0.this;
            Window.Callback callback = c0671s0.f2482l;
            if (callback == null || !c0671s0.f2483m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f2488a);
        }
    }

    /* renamed from: androidx.appcompat.widget.s0$b */
    public class b extends AbstractC1687k0 {

        /* renamed from: a */
        public boolean f2490a = false;

        /* renamed from: b */
        public final /* synthetic */ int f2491b;

        public b(int i11) {
            this.f2491b = i11;
        }

        @Override // androidx.core.view.AbstractC1687k0, androidx.core.view.InterfaceC1685j0
        /* renamed from: a */
        public void mo2147a(View view) {
            this.f2490a = true;
        }

        @Override // androidx.core.view.InterfaceC1685j0
        /* renamed from: b */
        public void mo1474b(View view) {
            if (this.f2490a) {
                return;
            }
            C0671s0.this.f2471a.setVisibility(this.f2491b);
        }

        @Override // androidx.core.view.AbstractC1687k0, androidx.core.view.InterfaceC1685j0
        /* renamed from: c */
        public void mo1475c(View view) {
            C0671s0.this.f2471a.setVisibility(0);
        }
    }

    public C0671s0(Toolbar toolbar, boolean z11) {
        this(toolbar, z11, AbstractC18822h.f54623a, AbstractC18819e.f54540n);
    }

    /* renamed from: A */
    public final int m2440A() {
        if (this.f2471a.getNavigationIcon() == null) {
            return 11;
        }
        this.f2487q = this.f2471a.getNavigationIcon();
        return 15;
    }

    /* renamed from: B */
    public void m2441B(View view) {
        View view2 = this.f2474d;
        if (view2 != null && (this.f2472b & 16) != 0) {
            this.f2471a.removeView(view2);
        }
        this.f2474d = view;
        if (view == null || (this.f2472b & 16) == 0) {
            return;
        }
        this.f2471a.addView(view);
    }

    /* renamed from: C */
    public void m2442C(int i11) {
        if (i11 == this.f2486p) {
            return;
        }
        this.f2486p = i11;
        if (TextUtils.isEmpty(this.f2471a.getNavigationContentDescription())) {
            m2444E(this.f2486p);
        }
    }

    /* renamed from: D */
    public void m2443D(Drawable drawable) {
        this.f2476f = drawable;
        m2449J();
    }

    /* renamed from: E */
    public void m2444E(int i11) {
        m2445F(i11 == 0 ? null : getContext().getString(i11));
    }

    /* renamed from: F */
    public void m2445F(CharSequence charSequence) {
        this.f2481k = charSequence;
        m2447H();
    }

    /* renamed from: G */
    public final void m2446G(CharSequence charSequence) {
        this.f2479i = charSequence;
        if ((this.f2472b & 8) != 0) {
            this.f2471a.setTitle(charSequence);
            if (this.f2478h) {
                ViewCompat.m7202D0(this.f2471a.getRootView(), charSequence);
            }
        }
    }

    /* renamed from: H */
    public final void m2447H() {
        if ((this.f2472b & 4) != 0) {
            if (TextUtils.isEmpty(this.f2481k)) {
                this.f2471a.setNavigationContentDescription(this.f2486p);
            } else {
                this.f2471a.setNavigationContentDescription(this.f2481k);
            }
        }
    }

    /* renamed from: I */
    public final void m2448I() {
        if ((this.f2472b & 4) == 0) {
            this.f2471a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f2471a;
        Drawable drawable = this.f2477g;
        if (drawable == null) {
            drawable = this.f2487q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    /* renamed from: J */
    public final void m2449J() {
        Drawable drawable;
        int i11 = this.f2472b;
        if ((i11 & 2) == 0) {
            drawable = null;
        } else if ((i11 & 1) == 0 || (drawable = this.f2476f) == null) {
            drawable = this.f2475e;
        }
        this.f2471a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: a */
    public void mo2450a(Drawable drawable) {
        this.f2471a.setBackground(drawable);
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: b */
    public boolean mo2451b() {
        return this.f2471a.m2110d();
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: c */
    public boolean mo2452c() {
        return this.f2471a.m2129w();
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    public void collapseActionView() {
        this.f2471a.m2111e();
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: d */
    public boolean mo2453d() {
        return this.f2471a.m2105Q();
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: e */
    public void mo2454e(Menu menu, InterfaceC0549h.a aVar) {
        if (this.f2484n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f2471a.getContext());
            this.f2484n = actionMenuPresenter;
            actionMenuPresenter.m1686s(AbstractC18820f.f54581g);
        }
        this.f2484n.mo1650e(aVar);
        this.f2471a.m2099K((C0545d) menu, this.f2484n);
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: f */
    public boolean mo2455f() {
        return this.f2471a.m2090B();
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: g */
    public void mo2456g() {
        this.f2483m = true;
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    public Context getContext() {
        return this.f2471a.getContext();
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    public CharSequence getTitle() {
        return this.f2471a.getTitle();
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: h */
    public boolean mo2457h() {
        return this.f2471a.m2089A();
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: i */
    public boolean mo2458i() {
        return this.f2471a.m2128v();
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: j */
    public void mo2459j(int i11) {
        View view;
        int i12 = this.f2472b ^ i11;
        this.f2472b = i11;
        if (i12 != 0) {
            if ((i12 & 4) != 0) {
                if ((i11 & 4) != 0) {
                    m2447H();
                }
                m2448I();
            }
            if ((i12 & 3) != 0) {
                m2449J();
            }
            if ((i12 & 8) != 0) {
                if ((i11 & 8) != 0) {
                    this.f2471a.setTitle(this.f2479i);
                    this.f2471a.setSubtitle(this.f2480j);
                } else {
                    this.f2471a.setTitle((CharSequence) null);
                    this.f2471a.setSubtitle((CharSequence) null);
                }
            }
            if ((i12 & 16) == 0 || (view = this.f2474d) == null) {
                return;
            }
            if ((i11 & 16) != 0) {
                this.f2471a.addView(view);
            } else {
                this.f2471a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: k */
    public void mo2460k(CharSequence charSequence) {
        this.f2480j = charSequence;
        if ((this.f2472b & 8) != 0) {
            this.f2471a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: l */
    public Menu mo2461l() {
        return this.f2471a.getMenu();
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: m */
    public int mo2462m() {
        return this.f2485o;
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: n */
    public C1683i0 mo2463n(int i11, long j11) {
        return ViewCompat.m7259e(this.f2471a).m7622b(i11 == 0 ? 1.0f : 0.0f).m7626f(j11).m7628h(new b(i11));
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: o */
    public ViewGroup mo2464o() {
        return this.f2471a;
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: p */
    public void mo2465p(boolean z11) {
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: q */
    public void mo2466q() {
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: r */
    public void mo2467r(boolean z11) {
        this.f2471a.setCollapsible(z11);
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: s */
    public void mo2468s() {
        this.f2471a.m2112f();
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    public void setIcon(int i11) {
        setIcon(i11 != 0 ? AbstractC19008a.m60966b(getContext(), i11) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    public void setTitle(CharSequence charSequence) {
        this.f2478h = true;
        m2446G(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    public void setWindowCallback(Window.Callback callback) {
        this.f2482l = callback;
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f2478h) {
            return;
        }
        m2446G(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: t */
    public void mo2469t(AbstractC0651i0 abstractC0651i0) {
        View view = this.f2473c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f2471a;
            if (parent == toolbar) {
                toolbar.removeView(this.f2473c);
            }
        }
        this.f2473c = abstractC0651i0;
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: u */
    public void mo2470u(int i11) {
        m2443D(i11 != 0 ? AbstractC19008a.m60966b(getContext(), i11) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: v */
    public void mo2471v(InterfaceC0549h.a aVar, C0545d.a aVar2) {
        this.f2471a.m2100L(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: w */
    public void mo2472w(int i11) {
        this.f2471a.setVisibility(i11);
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: x */
    public int mo2473x() {
        return this.f2472b;
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: y */
    public void mo2474y() {
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    /* renamed from: z */
    public void mo2475z(Drawable drawable) {
        this.f2477g = drawable;
        m2448I();
    }

    public C0671s0(Toolbar toolbar, boolean z11, int i11, int i12) {
        Drawable drawable;
        this.f2485o = 0;
        this.f2486p = 0;
        this.f2471a = toolbar;
        this.f2479i = toolbar.getTitle();
        this.f2480j = toolbar.getSubtitle();
        this.f2478h = this.f2479i != null;
        this.f2477g = toolbar.getNavigationIcon();
        C0663o0 c0663o0M2346v = C0663o0.m2346v(toolbar.getContext(), null, AbstractC18824j.f54774a, AbstractC18815a.f54462c, 0);
        this.f2487q = c0663o0M2346v.m2353g(AbstractC18824j.f54833l);
        if (z11) {
            CharSequence charSequenceM2362p = c0663o0M2346v.m2362p(AbstractC18824j.f54863r);
            if (!TextUtils.isEmpty(charSequenceM2362p)) {
                setTitle(charSequenceM2362p);
            }
            CharSequence charSequenceM2362p2 = c0663o0M2346v.m2362p(AbstractC18824j.f54853p);
            if (!TextUtils.isEmpty(charSequenceM2362p2)) {
                mo2460k(charSequenceM2362p2);
            }
            Drawable drawableM2353g = c0663o0M2346v.m2353g(AbstractC18824j.f54843n);
            if (drawableM2353g != null) {
                m2443D(drawableM2353g);
            }
            Drawable drawableM2353g2 = c0663o0M2346v.m2353g(AbstractC18824j.f54838m);
            if (drawableM2353g2 != null) {
                setIcon(drawableM2353g2);
            }
            if (this.f2477g == null && (drawable = this.f2487q) != null) {
                mo2475z(drawable);
            }
            mo2459j(c0663o0M2346v.m2357k(AbstractC18824j.f54813h, 0));
            int iM2360n = c0663o0M2346v.m2360n(AbstractC18824j.f54808g, 0);
            if (iM2360n != 0) {
                m2441B(LayoutInflater.from(this.f2471a.getContext()).inflate(iM2360n, (ViewGroup) this.f2471a, false));
                mo2459j(this.f2472b | 16);
            }
            int iM2359m = c0663o0M2346v.m2359m(AbstractC18824j.f54823j, 0);
            if (iM2359m > 0) {
                ViewGroup.LayoutParams layoutParams = this.f2471a.getLayoutParams();
                layoutParams.height = iM2359m;
                this.f2471a.setLayoutParams(layoutParams);
            }
            int iM2351e = c0663o0M2346v.m2351e(AbstractC18824j.f54803f, -1);
            int iM2351e2 = c0663o0M2346v.m2351e(AbstractC18824j.f54798e, -1);
            if (iM2351e >= 0 || iM2351e2 >= 0) {
                this.f2471a.m2098J(Math.max(iM2351e, 0), Math.max(iM2351e2, 0));
            }
            int iM2360n2 = c0663o0M2346v.m2360n(AbstractC18824j.f54868s, 0);
            if (iM2360n2 != 0) {
                Toolbar toolbar2 = this.f2471a;
                toolbar2.m2102N(toolbar2.getContext(), iM2360n2);
            }
            int iM2360n3 = c0663o0M2346v.m2360n(AbstractC18824j.f54858q, 0);
            if (iM2360n3 != 0) {
                Toolbar toolbar3 = this.f2471a;
                toolbar3.m2101M(toolbar3.getContext(), iM2360n3);
            }
            int iM2360n4 = c0663o0M2346v.m2360n(AbstractC18824j.f54848o, 0);
            if (iM2360n4 != 0) {
                this.f2471a.setPopupTheme(iM2360n4);
            }
        } else {
            this.f2472b = m2440A();
        }
        c0663o0M2346v.m2367x();
        m2442C(i11);
        this.f2481k = this.f2471a.getNavigationContentDescription();
        this.f2471a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.InterfaceC0674u
    public void setIcon(Drawable drawable) {
        this.f2475e = drawable;
        m2449J();
    }
}
