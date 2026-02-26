package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.AbstractC0542a;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.C0547f;
import androidx.appcompat.view.menu.C0548g;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.appcompat.view.menu.InterfaceC0550i;
import androidx.appcompat.view.menu.SubMenuC0552k;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.AbstractC1668b;
import java.util.ArrayList;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18821g;
import p503q0.C20331a;
import p539r0.InterfaceC20578f;
import p613t2.AbstractC21672a;

/* loaded from: classes3.dex */
public class ActionMenuPresenter extends AbstractC0542a implements AbstractC1668b.a {

    /* renamed from: A */
    public RunnableC0564c f1867A;

    /* renamed from: B */
    public C0563b f1868B;

    /* renamed from: C */
    public final C0567f f1869C;

    /* renamed from: D */
    public int f1870D;

    /* renamed from: k */
    public C0565d f1871k;

    /* renamed from: l */
    public Drawable f1872l;

    /* renamed from: m */
    public boolean f1873m;

    /* renamed from: n */
    public boolean f1874n;

    /* renamed from: o */
    public boolean f1875o;

    /* renamed from: p */
    public int f1876p;

    /* renamed from: q */
    public int f1877q;

    /* renamed from: r */
    public int f1878r;

    /* renamed from: s */
    public boolean f1879s;

    /* renamed from: t */
    public boolean f1880t;

    /* renamed from: u */
    public boolean f1881u;

    /* renamed from: v */
    public boolean f1882v;

    /* renamed from: w */
    public int f1883w;

    /* renamed from: x */
    public final SparseBooleanArray f1884x;

    /* renamed from: y */
    public C0566e f1885y;

    /* renamed from: z */
    public C0562a f1886z;

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0561a();

        /* renamed from: a */
        public int f1887a;

        /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$SavedState$a */
        public class C0561a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f1887a);
        }

        public SavedState(Parcel parcel) {
            this.f1887a = parcel.readInt();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$a */
    public class C0562a extends C0548g {
        public C0562a(Context context, SubMenuC0552k subMenuC0552k, View view) {
            super(context, subMenuC0552k, view, false, AbstractC18815a.f54468i);
            if (!((C0547f) subMenuC0552k.getItem()).m1774l()) {
                View view2 = ActionMenuPresenter.this.f1871k;
                m1794f(view2 == null ? (View) ActionMenuPresenter.this.f1684i : view2);
            }
            m1798j(ActionMenuPresenter.this.f1869C);
        }

        @Override // androidx.appcompat.view.menu.C0548g
        /* renamed from: e */
        public void mo1793e() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f1886z = null;
            actionMenuPresenter.f1870D = 0;
            super.mo1793e();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$b */
    public class C0563b extends ActionMenuItemView.AbstractC0537b {
        public C0563b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AbstractC0537b
        /* renamed from: a */
        public InterfaceC20578f mo1639a() {
            C0562a c0562a = ActionMenuPresenter.this.f1886z;
            if (c0562a != null) {
                return c0562a.m1791c();
            }
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$c */
    public class RunnableC0564c implements Runnable {

        /* renamed from: a */
        public C0566e f1890a;

        public RunnableC0564c(C0566e c0566e) {
            this.f1890a = c0566e;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.f1678c != null) {
                ActionMenuPresenter.this.f1678c.m1731d();
            }
            View view = (View) ActionMenuPresenter.this.f1684i;
            if (view != null && view.getWindowToken() != null && this.f1890a.m1801m()) {
                ActionMenuPresenter.this.f1885y = this.f1890a;
            }
            ActionMenuPresenter.this.f1867A = null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$d */
    public class C0565d extends AppCompatImageView implements ActionMenuView.InterfaceC0568a {

        /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$d$a */
        public class a extends AbstractViewOnTouchListenerC0639c0 {

            /* renamed from: j */
            public final /* synthetic */ ActionMenuPresenter f1893j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.f1893j = actionMenuPresenter;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0639c0
            /* renamed from: b */
            public InterfaceC20578f mo1637b() {
                C0566e c0566e = ActionMenuPresenter.this.f1885y;
                if (c0566e == null) {
                    return null;
                }
                return c0566e.m1791c();
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0639c0
            /* renamed from: c */
            public boolean mo1638c() {
                ActionMenuPresenter.this.m1863N();
                return true;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0639c0
            /* renamed from: d */
            public boolean mo1867d() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.f1867A != null) {
                    return false;
                }
                actionMenuPresenter.m1854E();
                return true;
            }
        }

        public C0565d(Context context) {
            super(context, null, AbstractC18815a.f54467h);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            AbstractC0673t0.m2476a(this, getContentDescription());
            setOnTouchListener(new a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0568a
        /* renamed from: a */
        public boolean mo1632a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0568a
        /* renamed from: b */
        public boolean mo1633b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.m1863N();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i11, int i12, int i13, int i14) {
            boolean frame = super.setFrame(i11, i12, i13, i14);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                AbstractC21672a.m69441l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$e */
    public class C0566e extends C0548g {
        public C0566e(Context context, C0545d c0545d, View view, boolean z11) {
            super(context, c0545d, view, z11, AbstractC18815a.f54468i);
            m1796h(8388613);
            m1798j(ActionMenuPresenter.this.f1869C);
        }

        @Override // androidx.appcompat.view.menu.C0548g
        /* renamed from: e */
        public void mo1793e() {
            if (ActionMenuPresenter.this.f1678c != null) {
                ActionMenuPresenter.this.f1678c.close();
            }
            ActionMenuPresenter.this.f1885y = null;
            super.mo1793e();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$f */
    public class C0567f implements InterfaceC0549h.a {
        public C0567f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h.a
        /* renamed from: a */
        public void mo1477a(C0545d c0545d, boolean z11) {
            if (c0545d instanceof SubMenuC0552k) {
                c0545d.mo1704F().m1733e(false);
            }
            InterfaceC0549h.a aVarM1683p = ActionMenuPresenter.this.m1683p();
            if (aVarM1683p != null) {
                aVarM1683p.mo1477a(c0545d, z11);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h.a
        /* renamed from: b */
        public boolean mo1478b(C0545d c0545d) {
            if (c0545d == ActionMenuPresenter.this.f1678c) {
                return false;
            }
            ActionMenuPresenter.this.f1870D = ((SubMenuC0552k) c0545d).getItem().getItemId();
            InterfaceC0549h.a aVarM1683p = ActionMenuPresenter.this.m1683p();
            if (aVarM1683p != null) {
                return aVarM1683p.mo1478b(c0545d);
            }
            return false;
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, AbstractC18821g.f54603c, AbstractC18821g.f54602b);
        this.f1884x = new SparseBooleanArray();
        this.f1869C = new C0567f();
    }

    /* renamed from: B */
    public boolean m1851B() {
        return m1854E() | m1855F();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C */
    public final View m1852C(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f1684i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof InterfaceC0550i.a) && ((InterfaceC0550i.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: D */
    public Drawable m1853D() {
        C0565d c0565d = this.f1871k;
        if (c0565d != null) {
            return c0565d.getDrawable();
        }
        if (this.f1873m) {
            return this.f1872l;
        }
        return null;
    }

    /* renamed from: E */
    public boolean m1854E() {
        Object obj;
        RunnableC0564c runnableC0564c = this.f1867A;
        if (runnableC0564c != null && (obj = this.f1684i) != null) {
            ((View) obj).removeCallbacks(runnableC0564c);
            this.f1867A = null;
            return true;
        }
        C0566e c0566e = this.f1885y;
        if (c0566e == null) {
            return false;
        }
        c0566e.m1790b();
        return true;
    }

    /* renamed from: F */
    public boolean m1855F() {
        C0562a c0562a = this.f1886z;
        if (c0562a == null) {
            return false;
        }
        c0562a.m1790b();
        return true;
    }

    /* renamed from: G */
    public boolean m1856G() {
        return this.f1867A != null || m1857H();
    }

    /* renamed from: H */
    public boolean m1857H() {
        C0566e c0566e = this.f1885y;
        return c0566e != null && c0566e.m1792d();
    }

    /* renamed from: I */
    public void m1858I(Configuration configuration) {
        if (!this.f1879s) {
            this.f1878r = C20331a.m65028b(this.f1677b).m65031d();
        }
        C0545d c0545d = this.f1678c;
        if (c0545d != null) {
            c0545d.mo1712N(true);
        }
    }

    /* renamed from: J */
    public void m1859J(boolean z11) {
        this.f1882v = z11;
    }

    /* renamed from: K */
    public void m1860K(ActionMenuView actionMenuView) {
        this.f1684i = actionMenuView;
        actionMenuView.initialize(this.f1678c);
    }

    /* renamed from: L */
    public void m1861L(Drawable drawable) {
        C0565d c0565d = this.f1871k;
        if (c0565d != null) {
            c0565d.setImageDrawable(drawable);
        } else {
            this.f1873m = true;
            this.f1872l = drawable;
        }
    }

    /* renamed from: M */
    public void m1862M(boolean z11) {
        this.f1874n = z11;
        this.f1875o = true;
    }

    /* renamed from: N */
    public boolean m1863N() {
        C0545d c0545d;
        if (!this.f1874n || m1857H() || (c0545d = this.f1678c) == null || this.f1684i == null || this.f1867A != null || c0545d.m1701B().isEmpty()) {
            return false;
        }
        RunnableC0564c runnableC0564c = new RunnableC0564c(new C0566e(this.f1677b, this.f1678c, this.f1871k, true));
        this.f1867A = runnableC0564c;
        ((View) this.f1684i).post(runnableC0564c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0542a, androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: a */
    public void mo1647a(C0545d c0545d, boolean z11) {
        m1851B();
        super.mo1647a(c0545d, z11);
    }

    @Override // androidx.core.view.AbstractC1668b.a
    /* renamed from: b */
    public void mo1864b(boolean z11) {
        if (z11) {
            super.mo1652g(null);
            return;
        }
        C0545d c0545d = this.f1678c;
        if (c0545d != null) {
            c0545d.m1733e(false);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: f */
    public void mo1651f(Parcelable parcelable) {
        int i11;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof SavedState) && (i11 = ((SavedState) parcelable).f1887a) > 0 && (menuItemFindItem = this.f1678c.findItem(i11)) != null) {
            mo1652g((SubMenuC0552k) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0542a, androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: g */
    public boolean mo1652g(SubMenuC0552k subMenuC0552k) {
        boolean z11 = false;
        if (!subMenuC0552k.hasVisibleItems()) {
            return false;
        }
        SubMenuC0552k subMenuC0552k2 = subMenuC0552k;
        while (subMenuC0552k2.m1804j0() != this.f1678c) {
            subMenuC0552k2 = (SubMenuC0552k) subMenuC0552k2.m1804j0();
        }
        View viewM1852C = m1852C(subMenuC0552k2.getItem());
        if (viewM1852C == null) {
            return false;
        }
        this.f1870D = subMenuC0552k.getItem().getItemId();
        int size = subMenuC0552k.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                break;
            }
            MenuItem item = subMenuC0552k.getItem(i11);
            if (item.isVisible() && item.getIcon() != null) {
                z11 = true;
                break;
            }
            i11++;
        }
        C0562a c0562a = new C0562a(this.f1677b, subMenuC0552k, viewM1852C);
        this.f1886z = c0562a;
        c0562a.m1795g(z11);
        this.f1886z.m1799k();
        super.mo1652g(subMenuC0552k);
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: h */
    public Parcelable mo1653h() {
        SavedState savedState = new SavedState();
        savedState.f1887a = this.f1870D;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0542a, androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: i */
    public void mo1654i(boolean z11) {
        super.mo1654i(z11);
        ((View) this.f1684i).requestLayout();
        C0545d c0545d = this.f1678c;
        boolean z12 = false;
        if (c0545d != null) {
            ArrayList arrayListM1753u = c0545d.m1753u();
            int size = arrayListM1753u.size();
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC1668b abstractC1668bMo1764a = ((C0547f) arrayListM1753u.get(i11)).mo1764a();
                if (abstractC1668bMo1764a != null) {
                    abstractC1668bMo1764a.m7557h(this);
                }
            }
        }
        C0545d c0545d2 = this.f1678c;
        ArrayList arrayListM1701B = c0545d2 != null ? c0545d2.m1701B() : null;
        if (this.f1874n && arrayListM1701B != null) {
            int size2 = arrayListM1701B.size();
            if (size2 == 1) {
                z12 = !((C0547f) arrayListM1701B.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z12 = true;
            }
        }
        if (z12) {
            if (this.f1871k == null) {
                this.f1871k = new C0565d(this.f1676a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1871k.getParent();
            if (viewGroup != this.f1684i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1871k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f1684i;
                actionMenuView.addView(this.f1871k, actionMenuView.m1869A());
            }
        } else {
            C0565d c0565d = this.f1871k;
            if (c0565d != null) {
                Object parent = c0565d.getParent();
                Object obj = this.f1684i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f1871k);
                }
            }
        }
        ((ActionMenuView) this.f1684i).setOverflowReserved(this.f1874n);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: j */
    public boolean mo1655j() {
        ArrayList arrayListM1705G;
        int size;
        int i11;
        int iM1868G;
        int i12;
        ActionMenuPresenter actionMenuPresenter = this;
        C0545d c0545d = actionMenuPresenter.f1678c;
        View view = null;
        int i13 = 0;
        if (c0545d != null) {
            arrayListM1705G = c0545d.m1705G();
            size = arrayListM1705G.size();
        } else {
            arrayListM1705G = null;
            size = 0;
        }
        int i14 = actionMenuPresenter.f1878r;
        int i15 = actionMenuPresenter.f1877q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f1684i;
        boolean z11 = false;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < size; i18++) {
            C0547f c0547f = (C0547f) arrayListM1705G.get(i18);
            if (c0547f.m1777o()) {
                i16++;
            } else if (c0547f.m1776n()) {
                i17++;
            } else {
                z11 = true;
            }
            if (actionMenuPresenter.f1882v && c0547f.isActionViewExpanded()) {
                i14 = 0;
            }
        }
        if (actionMenuPresenter.f1874n && (z11 || i17 + i16 > i14)) {
            i14--;
        }
        int i19 = i14 - i16;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f1884x;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f1880t) {
            int i21 = actionMenuPresenter.f1883w;
            iM1868G = i15 / i21;
            i11 = i21 + ((i15 % i21) / iM1868G);
        } else {
            i11 = 0;
            iM1868G = 0;
        }
        int i22 = 0;
        int i23 = 0;
        while (i22 < size) {
            C0547f c0547f2 = (C0547f) arrayListM1705G.get(i22);
            if (c0547f2.m1777o()) {
                View viewMo1684q = actionMenuPresenter.mo1684q(c0547f2, view, viewGroup);
                if (actionMenuPresenter.f1880t) {
                    iM1868G -= ActionMenuView.m1868G(viewMo1684q, i11, iM1868G, iMakeMeasureSpec, i13);
                } else {
                    viewMo1684q.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewMo1684q.getMeasuredWidth();
                i15 -= measuredWidth;
                if (i23 == 0) {
                    i23 = measuredWidth;
                }
                int groupId = c0547f2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                c0547f2.m1783u(true);
                i12 = size;
            } else if (c0547f2.m1776n()) {
                int groupId2 = c0547f2.getGroupId();
                boolean z12 = sparseBooleanArray.get(groupId2);
                boolean z13 = (i19 > 0 || z12) && i15 > 0 && (!actionMenuPresenter.f1880t || iM1868G > 0);
                boolean z14 = z13;
                i12 = size;
                if (z13) {
                    View viewMo1684q2 = actionMenuPresenter.mo1684q(c0547f2, null, viewGroup);
                    if (actionMenuPresenter.f1880t) {
                        int iM1868G2 = ActionMenuView.m1868G(viewMo1684q2, i11, iM1868G, iMakeMeasureSpec, 0);
                        iM1868G -= iM1868G2;
                        if (iM1868G2 == 0) {
                            z14 = false;
                        }
                    } else {
                        viewMo1684q2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z15 = z14;
                    int measuredWidth2 = viewMo1684q2.getMeasuredWidth();
                    i15 -= measuredWidth2;
                    if (i23 == 0) {
                        i23 = measuredWidth2;
                    }
                    z13 = z15 & (!actionMenuPresenter.f1880t ? i15 + i23 <= 0 : i15 < 0);
                }
                if (z13 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z12) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i24 = 0; i24 < i22; i24++) {
                        C0547f c0547f3 = (C0547f) arrayListM1705G.get(i24);
                        if (c0547f3.getGroupId() == groupId2) {
                            if (c0547f3.m1774l()) {
                                i19++;
                            }
                            c0547f3.m1783u(false);
                        }
                    }
                }
                if (z13) {
                    i19--;
                }
                c0547f2.m1783u(z13);
            } else {
                i12 = size;
                c0547f2.m1783u(false);
                i22++;
                view = null;
                actionMenuPresenter = this;
                size = i12;
                i13 = 0;
            }
            i22++;
            view = null;
            actionMenuPresenter = this;
            size = i12;
            i13 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0542a, androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: l */
    public void mo1679l(Context context, C0545d c0545d) {
        super.mo1679l(context, c0545d);
        Resources resources = context.getResources();
        C20331a c20331aM65028b = C20331a.m65028b(context);
        if (!this.f1875o) {
            this.f1874n = c20331aM65028b.m65033f();
        }
        if (!this.f1881u) {
            this.f1876p = c20331aM65028b.m65030c();
        }
        if (!this.f1879s) {
            this.f1878r = c20331aM65028b.m65031d();
        }
        int measuredWidth = this.f1876p;
        if (this.f1874n) {
            if (this.f1871k == null) {
                C0565d c0565d = new C0565d(this.f1676a);
                this.f1871k = c0565d;
                if (this.f1873m) {
                    c0565d.setImageDrawable(this.f1872l);
                    this.f1872l = null;
                    this.f1873m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1871k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f1871k.getMeasuredWidth();
        } else {
            this.f1871k = null;
        }
        this.f1877q = measuredWidth;
        this.f1883w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0542a
    /* renamed from: m */
    public void mo1680m(C0547f c0547f, InterfaceC0550i.a aVar) {
        aVar.initialize(c0547f, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f1684i);
        if (this.f1868B == null) {
            this.f1868B = new C0563b();
        }
        actionMenuItemView.setPopupCallback(this.f1868B);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0542a
    /* renamed from: o */
    public boolean mo1682o(ViewGroup viewGroup, int i11) {
        if (viewGroup.getChildAt(i11) == this.f1871k) {
            return false;
        }
        return super.mo1682o(viewGroup, i11);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0542a
    /* renamed from: q */
    public View mo1684q(C0547f c0547f, View view, ViewGroup viewGroup) {
        View actionView = c0547f.getActionView();
        if (actionView == null || c0547f.m1772j()) {
            actionView = super.mo1684q(c0547f, view, viewGroup);
        }
        actionView.setVisibility(c0547f.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0542a
    /* renamed from: r */
    public InterfaceC0550i mo1685r(ViewGroup viewGroup) {
        InterfaceC0550i interfaceC0550i = this.f1684i;
        InterfaceC0550i interfaceC0550iMo1685r = super.mo1685r(viewGroup);
        if (interfaceC0550i != interfaceC0550iMo1685r) {
            ((ActionMenuView) interfaceC0550iMo1685r).setPresenter(this);
        }
        return interfaceC0550iMo1685r;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0542a
    /* renamed from: t */
    public boolean mo1687t(int i11, C0547f c0547f) {
        return c0547f.m1774l();
    }
}
