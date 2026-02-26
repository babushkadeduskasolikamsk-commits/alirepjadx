package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.v4.media.AbstractC0272a;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.InterfaceC0674u;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC1687k0;
import androidx.core.view.C1683i0;
import androidx.core.view.InterfaceC1685j0;
import androidx.core.view.InterfaceC1689l0;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18820f;
import p378l0.AbstractC18824j;
import p503q0.AbstractC20332b;
import p503q0.C20331a;
import p503q0.C20337g;
import p503q0.C20338h;

/* renamed from: androidx.appcompat.app.v */
/* loaded from: classes3.dex */
public class C0535v extends ActionBar implements ActionBarOverlayLayout.InterfaceC0558d {

    /* renamed from: D */
    public static final Interpolator f1555D = new AccelerateInterpolator();

    /* renamed from: E */
    public static final Interpolator f1556E = new DecelerateInterpolator();

    /* renamed from: a */
    public Context f1560a;

    /* renamed from: b */
    public Context f1561b;

    /* renamed from: c */
    public Activity f1562c;

    /* renamed from: d */
    public ActionBarOverlayLayout f1563d;

    /* renamed from: e */
    public ActionBarContainer f1564e;

    /* renamed from: f */
    public InterfaceC0674u f1565f;

    /* renamed from: g */
    public ActionBarContextView f1566g;

    /* renamed from: h */
    public View f1567h;

    /* renamed from: k */
    public boolean f1570k;

    /* renamed from: l */
    public d f1571l;

    /* renamed from: m */
    public AbstractC20332b f1572m;

    /* renamed from: n */
    public AbstractC20332b.a f1573n;

    /* renamed from: o */
    public boolean f1574o;

    /* renamed from: q */
    public boolean f1576q;

    /* renamed from: t */
    public boolean f1579t;

    /* renamed from: u */
    public boolean f1580u;

    /* renamed from: v */
    public boolean f1581v;

    /* renamed from: x */
    public C20338h f1583x;

    /* renamed from: y */
    public boolean f1584y;

    /* renamed from: z */
    public boolean f1585z;

    /* renamed from: i */
    public ArrayList f1568i = new ArrayList();

    /* renamed from: j */
    public int f1569j = -1;

    /* renamed from: p */
    public ArrayList f1575p = new ArrayList();

    /* renamed from: r */
    public int f1577r = 0;

    /* renamed from: s */
    public boolean f1578s = true;

    /* renamed from: w */
    public boolean f1582w = true;

    /* renamed from: A */
    public final InterfaceC1685j0 f1557A = new a();

    /* renamed from: B */
    public final InterfaceC1685j0 f1558B = new b();

    /* renamed from: C */
    public final InterfaceC1689l0 f1559C = new c();

    /* renamed from: androidx.appcompat.app.v$a */
    public class a extends AbstractC1687k0 {
        public a() {
        }

        @Override // androidx.core.view.InterfaceC1685j0
        /* renamed from: b */
        public void mo1474b(View view) {
            View view2;
            C0535v c0535v = C0535v.this;
            if (c0535v.f1578s && (view2 = c0535v.f1567h) != null) {
                view2.setTranslationY(0.0f);
                C0535v.this.f1564e.setTranslationY(0.0f);
            }
            C0535v.this.f1564e.setVisibility(8);
            C0535v.this.f1564e.setTransitioning(false);
            C0535v c0535v2 = C0535v.this;
            c0535v2.f1583x = null;
            c0535v2.m1595F();
            ActionBarOverlayLayout actionBarOverlayLayout = C0535v.this.f1563d;
            if (actionBarOverlayLayout != null) {
                ViewCompat.m7296v0(actionBarOverlayLayout);
            }
        }
    }

    /* renamed from: androidx.appcompat.app.v$b */
    public class b extends AbstractC1687k0 {
        public b() {
        }

        @Override // androidx.core.view.InterfaceC1685j0
        /* renamed from: b */
        public void mo1474b(View view) {
            C0535v c0535v = C0535v.this;
            c0535v.f1583x = null;
            c0535v.f1564e.requestLayout();
        }
    }

    /* renamed from: androidx.appcompat.app.v$c */
    public class c implements InterfaceC1689l0 {
        public c() {
        }

        @Override // androidx.core.view.InterfaceC1689l0
        /* renamed from: a */
        public void mo1615a(View view) {
            ((View) C0535v.this.f1564e.getParent()).invalidate();
        }
    }

    /* renamed from: androidx.appcompat.app.v$d */
    public class d extends AbstractC20332b implements C0545d.a {

        /* renamed from: c */
        public final Context f1589c;

        /* renamed from: d */
        public final C0545d f1590d;

        /* renamed from: e */
        public AbstractC20332b.a f1591e;

        /* renamed from: f */
        public WeakReference f1592f;

        public d(Context context, AbstractC20332b.a aVar) {
            this.f1589c = context;
            this.f1591e = aVar;
            C0545d c0545dM1722X = new C0545d(context).m1722X(1);
            this.f1590d = c0545dM1722X;
            c0545dM1722X.mo1721W(this);
        }

        @Override // androidx.appcompat.view.menu.C0545d.a
        /* renamed from: a */
        public boolean mo1432a(C0545d c0545d, MenuItem menuItem) {
            AbstractC20332b.a aVar = this.f1591e;
            if (aVar != null) {
                return aVar.mo1481c(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0545d.a
        /* renamed from: b */
        public void mo1435b(C0545d c0545d) {
            if (this.f1591e == null) {
                return;
            }
            mo1622k();
            C0535v.this.f1566g.m1814l();
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: c */
        public void mo1616c() {
            C0535v c0535v = C0535v.this;
            if (c0535v.f1571l != this) {
                return;
            }
            if (C0535v.m1593E(c0535v.f1579t, c0535v.f1580u, false)) {
                this.f1591e.mo1482d(this);
            } else {
                C0535v c0535v2 = C0535v.this;
                c0535v2.f1572m = this;
                c0535v2.f1573n = this.f1591e;
            }
            this.f1591e = null;
            C0535v.this.m1594D(false);
            C0535v.this.f1566g.m1809g();
            C0535v c0535v3 = C0535v.this;
            c0535v3.f1563d.setHideOnContentScrollEnabled(c0535v3.f1585z);
            C0535v.this.f1571l = null;
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: d */
        public View mo1617d() {
            WeakReference weakReference = this.f1592f;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: e */
        public Menu mo1618e() {
            return this.f1590d;
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: f */
        public MenuInflater mo1619f() {
            return new C20337g(this.f1589c);
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: g */
        public CharSequence mo1620g() {
            return C0535v.this.f1566g.getSubtitle();
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: i */
        public CharSequence mo1621i() {
            return C0535v.this.f1566g.getTitle();
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: k */
        public void mo1622k() {
            if (C0535v.this.f1571l != this) {
                return;
            }
            this.f1590d.m1742i0();
            try {
                this.f1591e.mo1480b(this, this.f1590d);
            } finally {
                this.f1590d.m1740h0();
            }
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: l */
        public boolean mo1623l() {
            return C0535v.this.f1566g.m1812j();
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: m */
        public void mo1624m(View view) {
            C0535v.this.f1566g.setCustomView(view);
            this.f1592f = new WeakReference(view);
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: n */
        public void mo1625n(int i11) {
            mo1626o(C0535v.this.f1560a.getResources().getString(i11));
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: o */
        public void mo1626o(CharSequence charSequence) {
            C0535v.this.f1566g.setSubtitle(charSequence);
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: q */
        public void mo1627q(int i11) {
            mo1628r(C0535v.this.f1560a.getResources().getString(i11));
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: r */
        public void mo1628r(CharSequence charSequence) {
            C0535v.this.f1566g.setTitle(charSequence);
        }

        @Override // p503q0.AbstractC20332b
        /* renamed from: s */
        public void mo1629s(boolean z11) {
            super.mo1629s(z11);
            C0535v.this.f1566g.setTitleOptional(z11);
        }

        /* renamed from: t */
        public boolean m1630t() {
            this.f1590d.m1742i0();
            try {
                return this.f1591e.mo1479a(this, this.f1590d);
            } finally {
                this.f1590d.m1740h0();
            }
        }
    }

    public C0535v(Activity activity, boolean z11) {
        this.f1562c = activity;
        View decorView = activity.getWindow().getDecorView();
        m1601L(decorView);
        if (z11) {
            return;
        }
        this.f1567h = decorView.findViewById(R.id.content);
    }

    /* renamed from: E */
    public static boolean m1593E(boolean z11, boolean z12, boolean z13) {
        if (z13) {
            return true;
        }
        return (z11 || z12) ? false : true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: A */
    public void mo1277A(CharSequence charSequence) {
        this.f1565f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: B */
    public void mo1278B() {
        if (this.f1579t) {
            this.f1579t = false;
            m1609T(false);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: C */
    public AbstractC20332b mo1279C(AbstractC20332b.a aVar) {
        d dVar = this.f1571l;
        if (dVar != null) {
            dVar.mo1616c();
        }
        this.f1563d.setHideOnContentScrollEnabled(false);
        this.f1566g.m1813k();
        d dVar2 = new d(this.f1566g.getContext(), aVar);
        if (!dVar2.m1630t()) {
            return null;
        }
        this.f1571l = dVar2;
        dVar2.mo1622k();
        this.f1566g.m1810h(dVar2);
        m1594D(true);
        return dVar2;
    }

    /* renamed from: D */
    public void m1594D(boolean z11) {
        C1683i0 c1683i0Mo2463n;
        C1683i0 c1683i0Mo1808f;
        if (z11) {
            m1608S();
        } else {
            m1600K();
        }
        if (!m1607R()) {
            if (z11) {
                this.f1565f.mo2472w(4);
                this.f1566g.setVisibility(0);
                return;
            } else {
                this.f1565f.mo2472w(0);
                this.f1566g.setVisibility(8);
                return;
            }
        }
        if (z11) {
            c1683i0Mo1808f = this.f1565f.mo2463n(4, 100L);
            c1683i0Mo2463n = this.f1566g.mo1808f(0, 200L);
        } else {
            c1683i0Mo2463n = this.f1565f.mo2463n(0, 200L);
            c1683i0Mo1808f = this.f1566g.mo1808f(8, 100L);
        }
        C20338h c20338h = new C20338h();
        c20338h.m65060d(c1683i0Mo1808f, c1683i0Mo2463n);
        c20338h.m65064h();
    }

    /* renamed from: F */
    public void m1595F() {
        AbstractC20332b.a aVar = this.f1573n;
        if (aVar != null) {
            aVar.mo1482d(this.f1572m);
            this.f1572m = null;
            this.f1573n = null;
        }
    }

    /* renamed from: G */
    public void m1596G(boolean z11) {
        View view;
        C20338h c20338h = this.f1583x;
        if (c20338h != null) {
            c20338h.m65057a();
        }
        if (this.f1577r != 0 || (!this.f1584y && !z11)) {
            this.f1557A.mo1474b(null);
            return;
        }
        this.f1564e.setAlpha(1.0f);
        this.f1564e.setTransitioning(true);
        C20338h c20338h2 = new C20338h();
        float f11 = -this.f1564e.getHeight();
        if (z11) {
            this.f1564e.getLocationInWindow(new int[]{0, 0});
            f11 -= r5[1];
        }
        C1683i0 c1683i0M7633m = ViewCompat.m7259e(this.f1564e).m7633m(f11);
        c1683i0M7633m.m7631k(this.f1559C);
        c20338h2.m65059c(c1683i0M7633m);
        if (this.f1578s && (view = this.f1567h) != null) {
            c20338h2.m65059c(ViewCompat.m7259e(view).m7633m(f11));
        }
        c20338h2.m65062f(f1555D);
        c20338h2.m65061e(250L);
        c20338h2.m65063g(this.f1557A);
        this.f1583x = c20338h2;
        c20338h2.m65064h();
    }

    /* renamed from: H */
    public void m1597H(boolean z11) {
        View view;
        View view2;
        C20338h c20338h = this.f1583x;
        if (c20338h != null) {
            c20338h.m65057a();
        }
        this.f1564e.setVisibility(0);
        if (this.f1577r == 0 && (this.f1584y || z11)) {
            this.f1564e.setTranslationY(0.0f);
            float f11 = -this.f1564e.getHeight();
            if (z11) {
                this.f1564e.getLocationInWindow(new int[]{0, 0});
                f11 -= r5[1];
            }
            this.f1564e.setTranslationY(f11);
            C20338h c20338h2 = new C20338h();
            C1683i0 c1683i0M7633m = ViewCompat.m7259e(this.f1564e).m7633m(0.0f);
            c1683i0M7633m.m7631k(this.f1559C);
            c20338h2.m65059c(c1683i0M7633m);
            if (this.f1578s && (view2 = this.f1567h) != null) {
                view2.setTranslationY(f11);
                c20338h2.m65059c(ViewCompat.m7259e(this.f1567h).m7633m(0.0f));
            }
            c20338h2.m65062f(f1556E);
            c20338h2.m65061e(250L);
            c20338h2.m65063g(this.f1558B);
            this.f1583x = c20338h2;
            c20338h2.m65064h();
        } else {
            this.f1564e.setAlpha(1.0f);
            this.f1564e.setTranslationY(0.0f);
            if (this.f1578s && (view = this.f1567h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f1558B.mo1474b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1563d;
        if (actionBarOverlayLayout != null) {
            ViewCompat.m7296v0(actionBarOverlayLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: I */
    public final InterfaceC0674u m1598I(View view) {
        if (view instanceof InterfaceC0674u) {
            return (InterfaceC0674u) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb2.toString());
    }

    /* renamed from: J */
    public int m1599J() {
        return this.f1565f.mo2462m();
    }

    /* renamed from: K */
    public final void m1600K() {
        if (this.f1581v) {
            this.f1581v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f1563d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m1609T(false);
        }
    }

    /* renamed from: L */
    public final void m1601L(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(AbstractC18820f.f54591q);
        this.f1563d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f1565f = m1598I(view.findViewById(AbstractC18820f.f54575a));
        this.f1566g = (ActionBarContextView) view.findViewById(AbstractC18820f.f54580f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(AbstractC18820f.f54577c);
        this.f1564e = actionBarContainer;
        InterfaceC0674u interfaceC0674u = this.f1565f;
        if (interfaceC0674u == null || this.f1566g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f1560a = interfaceC0674u.getContext();
        boolean z11 = (this.f1565f.mo2473x() & 4) != 0;
        if (z11) {
            this.f1570k = true;
        }
        C20331a c20331aM65028b = C20331a.m65028b(this.f1560a);
        m1606Q(c20331aM65028b.m65029a() || z11);
        m1604O(c20331aM65028b.m65032e());
        TypedArray typedArrayObtainStyledAttributes = this.f1560a.obtainStyledAttributes(null, AbstractC18824j.f54774a, AbstractC18815a.f54462c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54828k, false)) {
            m1605P(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC18824j.f54818i, 0);
        if (dimensionPixelSize != 0) {
            m1603N(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: M */
    public void m1602M(int i11, int i12) {
        int iMo2473x = this.f1565f.mo2473x();
        if ((i12 & 4) != 0) {
            this.f1570k = true;
        }
        this.f1565f.mo2459j((i11 & i12) | ((~i12) & iMo2473x));
    }

    /* renamed from: N */
    public void m1603N(float f11) {
        ViewCompat.m7214J0(this.f1564e, f11);
    }

    /* renamed from: O */
    public final void m1604O(boolean z11) {
        this.f1576q = z11;
        if (z11) {
            this.f1564e.setTabContainer(null);
            this.f1565f.mo2469t(null);
        } else {
            this.f1565f.mo2469t(null);
            this.f1564e.setTabContainer(null);
        }
        boolean z12 = false;
        boolean z13 = m1599J() == 2;
        this.f1565f.mo2467r(!this.f1576q && z13);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1563d;
        if (!this.f1576q && z13) {
            z12 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z12);
    }

    /* renamed from: P */
    public void m1605P(boolean z11) {
        if (z11 && !this.f1563d.m1841x()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f1585z = z11;
        this.f1563d.setHideOnContentScrollEnabled(z11);
    }

    /* renamed from: Q */
    public void m1606Q(boolean z11) {
        this.f1565f.mo2465p(z11);
    }

    /* renamed from: R */
    public final boolean m1607R() {
        return this.f1564e.isLaidOut();
    }

    /* renamed from: S */
    public final void m1608S() {
        if (this.f1581v) {
            return;
        }
        this.f1581v = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1563d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        m1609T(false);
    }

    /* renamed from: T */
    public final void m1609T(boolean z11) {
        if (m1593E(this.f1579t, this.f1580u, this.f1581v)) {
            if (this.f1582w) {
                return;
            }
            this.f1582w = true;
            m1597H(z11);
            return;
        }
        if (this.f1582w) {
            this.f1582w = false;
            m1596G(z11);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0558d
    /* renamed from: a */
    public void mo1610a() {
        if (this.f1580u) {
            this.f1580u = false;
            m1609T(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0558d
    /* renamed from: b */
    public void mo1611b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0558d
    /* renamed from: c */
    public void mo1612c(boolean z11) {
        this.f1578s = z11;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0558d
    /* renamed from: d */
    public void mo1613d() {
        if (this.f1580u) {
            return;
        }
        this.f1580u = true;
        m1609T(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0558d
    /* renamed from: e */
    public void mo1614e() {
        C20338h c20338h = this.f1583x;
        if (c20338h != null) {
            c20338h.m65057a();
            this.f1583x = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: g */
    public boolean mo1281g() {
        InterfaceC0674u interfaceC0674u = this.f1565f;
        if (interfaceC0674u == null || !interfaceC0674u.mo2458i()) {
            return false;
        }
        this.f1565f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public void mo1282h(boolean z11) {
        if (z11 == this.f1574o) {
            return;
        }
        this.f1574o = z11;
        if (this.f1575p.size() <= 0) {
            return;
        }
        AbstractC0272a.m854a(this.f1575p.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public int mo1283i() {
        return this.f1565f.mo2473x();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public Context mo1284j() {
        if (this.f1561b == null) {
            TypedValue typedValue = new TypedValue();
            this.f1560a.getTheme().resolveAttribute(AbstractC18815a.f54464e, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                this.f1561b = new ContextThemeWrapper(this.f1560a, i11);
            } else {
                this.f1561b = this.f1560a;
            }
        }
        return this.f1561b;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: k */
    public void mo1285k() {
        if (this.f1579t) {
            return;
        }
        this.f1579t = true;
        m1609T(false);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: m */
    public void mo1287m(Configuration configuration) {
        m1604O(C20331a.m65028b(this.f1560a).m65032e());
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: o */
    public boolean mo1289o(int i11, KeyEvent keyEvent) {
        Menu menuMo1618e;
        d dVar = this.f1571l;
        if (dVar == null || (menuMo1618e = dVar.mo1618e()) == null) {
            return false;
        }
        menuMo1618e.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuMo1618e.performShortcut(i11, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0558d
    public void onWindowVisibilityChanged(int i11) {
        this.f1577r = i11;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: r */
    public void mo1292r(Drawable drawable) {
        this.f1564e.setPrimaryBackground(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: s */
    public void mo1293s(boolean z11) {
        if (this.f1570k) {
            return;
        }
        mo1294t(z11);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: t */
    public void mo1294t(boolean z11) {
        m1602M(z11 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: u */
    public void mo1295u(boolean z11) {
        m1602M(z11 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: v */
    public void mo1296v(Drawable drawable) {
        this.f1565f.mo2475z(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: w */
    public void mo1297w(boolean z11) {
        C20338h c20338h;
        this.f1584y = z11;
        if (z11 || (c20338h = this.f1583x) == null) {
            return;
        }
        c20338h.m65057a();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: x */
    public void mo1298x(CharSequence charSequence) {
        this.f1565f.mo2460k(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: y */
    public void mo1299y(int i11) {
        mo1300z(this.f1560a.getString(i11));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: z */
    public void mo1300z(CharSequence charSequence) {
        this.f1565f.setTitle(charSequence);
    }

    public C0535v(Dialog dialog) {
        m1601L(dialog.getWindow().getDecorView());
    }
}
