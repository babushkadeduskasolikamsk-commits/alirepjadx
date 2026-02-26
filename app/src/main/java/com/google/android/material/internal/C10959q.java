package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.C0547f;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.appcompat.view.menu.InterfaceC0550i;
import androidx.appcompat.view.menu.SubMenuC0552k;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.C2614u;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import k10.AbstractC17637e;
import k10.AbstractC17641i;
import p007a3.C0105y;

/* renamed from: com.google.android.material.internal.q */
/* loaded from: classes5.dex */
public class C10959q implements InterfaceC0549h {

    /* renamed from: A */
    public int f33763A;

    /* renamed from: B */
    public int f33764B;

    /* renamed from: a */
    public NavigationMenuView f33767a;

    /* renamed from: b */
    public LinearLayout f33768b;

    /* renamed from: c */
    public InterfaceC0549h.a f33769c;

    /* renamed from: d */
    public C0545d f33770d;

    /* renamed from: e */
    public int f33771e;

    /* renamed from: f */
    public c f33772f;

    /* renamed from: g */
    public LayoutInflater f33773g;

    /* renamed from: i */
    public ColorStateList f33775i;

    /* renamed from: l */
    public ColorStateList f33778l;

    /* renamed from: m */
    public ColorStateList f33779m;

    /* renamed from: n */
    public Drawable f33780n;

    /* renamed from: o */
    public RippleDrawable f33781o;

    /* renamed from: p */
    public int f33782p;

    /* renamed from: q */
    public int f33783q;

    /* renamed from: r */
    public int f33784r;

    /* renamed from: s */
    public int f33785s;

    /* renamed from: t */
    public int f33786t;

    /* renamed from: u */
    public int f33787u;

    /* renamed from: v */
    public int f33788v;

    /* renamed from: w */
    public int f33789w;

    /* renamed from: x */
    public boolean f33790x;

    /* renamed from: z */
    public int f33792z;

    /* renamed from: h */
    public int f33774h = 0;

    /* renamed from: j */
    public int f33776j = 0;

    /* renamed from: k */
    public boolean f33777k = true;

    /* renamed from: y */
    public boolean f33791y = true;

    /* renamed from: C */
    public int f33765C = -1;

    /* renamed from: D */
    public final View.OnClickListener f33766D = new a();

    /* renamed from: com.google.android.material.internal.q$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z11 = true;
            C10959q.this.m39181Y(true);
            C0547f itemData = ((NavigationMenuItemView) view).getItemData();
            C10959q c10959q = C10959q.this;
            boolean zM1714P = c10959q.f33770d.m1714P(itemData, c10959q, 0);
            if (itemData != null && itemData.isCheckable() && zM1714P) {
                C10959q.this.f33772f.m39210V(itemData);
            } else {
                z11 = false;
            }
            C10959q.this.m39181Y(false);
            if (z11) {
                C10959q.this.mo1654i(false);
            }
        }
    }

    /* renamed from: com.google.android.material.internal.q$b */
    public static class b extends l {
        public b(View view) {
            super(view);
        }
    }

    /* renamed from: com.google.android.material.internal.q$c */
    public class c extends RecyclerView.Adapter {

        /* renamed from: d */
        public final ArrayList f33794d = new ArrayList();

        /* renamed from: e */
        public C0547f f33795e;

        /* renamed from: f */
        public boolean f33796f;

        /* renamed from: com.google.android.material.internal.q$c$a */
        public class a extends C1665a {

            /* renamed from: d */
            public final /* synthetic */ int f33798d;

            /* renamed from: e */
            public final /* synthetic */ boolean f33799e;

            public a(int i11, boolean z11) {
                this.f33798d = i11;
                this.f33799e = z11;
            }

            @Override // androidx.core.view.C1665a
            /* renamed from: g */
            public void mo7531g(View view, C0105y c0105y) {
                super.mo7531g(view, c0105y);
                c0105y.m336r0(C0105y.g.m367a(c.this.m39199K(this.f33798d), 1, 1, 1, this.f33799e, view.isSelected()));
            }
        }

        public c() {
            m39207S();
        }

        /* renamed from: K */
        public final int m39199K(int i11) {
            int i12 = i11;
            for (int i13 = 0; i13 < i11; i13++) {
                if (C10959q.this.f33772f.mo11317i(i13) == 2 || C10959q.this.f33772f.mo11317i(i13) == 3) {
                    i12--;
                }
            }
            return i12;
        }

        /* renamed from: L */
        public final void m39200L(int i11, int i12) {
            while (i11 < i12) {
                ((g) this.f33794d.get(i11)).f33804b = true;
                i11++;
            }
        }

        /* renamed from: M */
        public Bundle m39201M() {
            Bundle bundle = new Bundle();
            C0547f c0547f = this.f33795e;
            if (c0547f != null) {
                bundle.putInt("android:menu:checked", c0547f.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f33794d.size();
            for (int i11 = 0; i11 < size; i11++) {
                e eVar = (e) this.f33794d.get(i11);
                if (eVar instanceof g) {
                    C0547f c0547fM39215a = ((g) eVar).m39215a();
                    View actionView = c0547fM39215a != null ? c0547fM39215a.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(c0547fM39215a.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        /* renamed from: N */
        public C0547f m39202N() {
            return this.f33795e;
        }

        /* renamed from: O */
        public int m39203O() {
            int i11 = 0;
            for (int i12 = 0; i12 < C10959q.this.f33772f.mo11122g(); i12++) {
                int iMo11317i = C10959q.this.f33772f.mo11317i(i12);
                if (iMo11317i == 0 || iMo11317i == 1) {
                    i11++;
                }
            }
            return i11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: P, reason: merged with bridge method [inline-methods] */
        public void mo11318x(l lVar, int i11) {
            int iMo11317i = mo11317i(i11);
            if (iMo11317i != 0) {
                if (iMo11317i != 1) {
                    if (iMo11317i != 2) {
                        return;
                    }
                    f fVar = (f) this.f33794d.get(i11);
                    lVar.f9228a.setPadding(C10959q.this.f33786t, fVar.m39214b(), C10959q.this.f33787u, fVar.m39213a());
                    return;
                }
                TextView textView = (TextView) lVar.f9228a;
                textView.setText(((g) this.f33794d.get(i11)).m39215a().getTitle());
                TextViewCompat.m7799q(textView, C10959q.this.f33774h);
                textView.setPadding(C10959q.this.f33788v, textView.getPaddingTop(), C10959q.this.f33789w, textView.getPaddingBottom());
                ColorStateList colorStateList = C10959q.this.f33775i;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                m39209U(textView, i11, true);
                return;
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.f9228a;
            navigationMenuItemView.setIconTintList(C10959q.this.f33779m);
            navigationMenuItemView.setTextAppearance(C10959q.this.f33776j);
            ColorStateList colorStateList2 = C10959q.this.f33778l;
            if (colorStateList2 != null) {
                navigationMenuItemView.setTextColor(colorStateList2);
            }
            Drawable drawable = C10959q.this.f33780n;
            ViewCompat.m7206F0(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
            RippleDrawable rippleDrawable = C10959q.this.f33781o;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            g gVar = (g) this.f33794d.get(i11);
            navigationMenuItemView.setNeedsEmptyIcon(gVar.f33804b);
            C10959q c10959q = C10959q.this;
            int i12 = c10959q.f33782p;
            int i13 = c10959q.f33783q;
            navigationMenuItemView.setPadding(i12, i13, i12, i13);
            navigationMenuItemView.setIconPadding(C10959q.this.f33784r);
            C10959q c10959q2 = C10959q.this;
            if (c10959q2.f33790x) {
                navigationMenuItemView.setIconSize(c10959q2.f33785s);
            }
            navigationMenuItemView.setMaxLines(C10959q.this.f33792z);
            navigationMenuItemView.m38958y(gVar.m39215a(), C10959q.this.f33777k);
            m39209U(navigationMenuItemView, i11, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: Q, reason: merged with bridge method [inline-methods] */
        public l mo11319z(ViewGroup viewGroup, int i11) {
            if (i11 == 0) {
                C10959q c10959q = C10959q.this;
                return new i(c10959q.f33773g, viewGroup, c10959q.f33766D);
            }
            if (i11 == 1) {
                return new k(C10959q.this.f33773g, viewGroup);
            }
            if (i11 == 2) {
                return new j(C10959q.this.f33773g, viewGroup);
            }
            if (i11 != 3) {
                return null;
            }
            return new b(C10959q.this.f33768b);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: R, reason: merged with bridge method [inline-methods] */
        public void mo11671E(l lVar) {
            if (lVar instanceof i) {
                ((NavigationMenuItemView) lVar.f9228a).m38959z();
            }
        }

        /* renamed from: S */
        public final void m39207S() {
            if (this.f33796f) {
                return;
            }
            this.f33796f = true;
            this.f33794d.clear();
            this.f33794d.add(new d());
            int size = C10959q.this.f33770d.m1705G().size();
            int i11 = -1;
            boolean z11 = false;
            int size2 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                C0547f c0547f = (C0547f) C10959q.this.f33770d.m1705G().get(i12);
                if (c0547f.isChecked()) {
                    m39210V(c0547f);
                }
                if (c0547f.isCheckable()) {
                    c0547f.m1782t(false);
                }
                if (c0547f.hasSubMenu()) {
                    SubMenu subMenu = c0547f.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i12 != 0) {
                            this.f33794d.add(new f(C10959q.this.f33764B, 0));
                        }
                        this.f33794d.add(new g(c0547f));
                        int size3 = this.f33794d.size();
                        int size4 = subMenu.size();
                        boolean z12 = false;
                        for (int i13 = 0; i13 < size4; i13++) {
                            C0547f c0547f2 = (C0547f) subMenu.getItem(i13);
                            if (c0547f2.isVisible()) {
                                if (!z12 && c0547f2.getIcon() != null) {
                                    z12 = true;
                                }
                                if (c0547f2.isCheckable()) {
                                    c0547f2.m1782t(false);
                                }
                                if (c0547f.isChecked()) {
                                    m39210V(c0547f);
                                }
                                this.f33794d.add(new g(c0547f2));
                            }
                        }
                        if (z12) {
                            m39200L(size3, this.f33794d.size());
                        }
                    }
                } else {
                    int groupId = c0547f.getGroupId();
                    if (groupId != i11) {
                        size2 = this.f33794d.size();
                        z11 = c0547f.getIcon() != null;
                        if (i12 != 0) {
                            size2++;
                            ArrayList arrayList = this.f33794d;
                            int i14 = C10959q.this.f33764B;
                            arrayList.add(new f(i14, i14));
                        }
                    } else if (!z11 && c0547f.getIcon() != null) {
                        m39200L(size2, this.f33794d.size());
                        z11 = true;
                    }
                    g gVar = new g(c0547f);
                    gVar.f33804b = z11;
                    this.f33794d.add(gVar);
                    i11 = groupId;
                }
            }
            this.f33796f = false;
        }

        /* renamed from: T */
        public void m39208T(Bundle bundle) {
            C0547f c0547fM39215a;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            C0547f c0547fM39215a2;
            int i11 = bundle.getInt("android:menu:checked", 0);
            if (i11 != 0) {
                this.f33796f = true;
                int size = this.f33794d.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        break;
                    }
                    e eVar = (e) this.f33794d.get(i12);
                    if ((eVar instanceof g) && (c0547fM39215a2 = ((g) eVar).m39215a()) != null && c0547fM39215a2.getItemId() == i11) {
                        m39210V(c0547fM39215a2);
                        break;
                    }
                    i12++;
                }
                this.f33796f = false;
                m39207S();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f33794d.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    e eVar2 = (e) this.f33794d.get(i13);
                    if ((eVar2 instanceof g) && (c0547fM39215a = ((g) eVar2).m39215a()) != null && (actionView = c0547fM39215a.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(c0547fM39215a.getItemId())) != null) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        /* renamed from: U */
        public final void m39209U(View view, int i11, boolean z11) {
            ViewCompat.m7196A0(view, new a(i11, z11));
        }

        /* renamed from: V */
        public void m39210V(C0547f c0547f) {
            if (this.f33795e == c0547f || !c0547f.isCheckable()) {
                return;
            }
            C0547f c0547f2 = this.f33795e;
            if (c0547f2 != null) {
                c0547f2.setChecked(false);
            }
            this.f33795e = c0547f;
            c0547f.setChecked(true);
        }

        /* renamed from: W */
        public void m39211W(boolean z11) {
            this.f33796f = z11;
        }

        /* renamed from: X */
        public void m39212X() {
            m39207S();
            m11887m();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: g */
        public int mo11122g() {
            return this.f33794d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: h */
        public long mo11123h(int i11) {
            return i11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: i */
        public int mo11317i(int i11) {
            e eVar = (e) this.f33794d.get(i11);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).m39215a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }
    }

    /* renamed from: com.google.android.material.internal.q$d */
    public static class d implements e {
    }

    /* renamed from: com.google.android.material.internal.q$e */
    public interface e {
    }

    /* renamed from: com.google.android.material.internal.q$f */
    public static class f implements e {

        /* renamed from: a */
        public final int f33801a;

        /* renamed from: b */
        public final int f33802b;

        public f(int i11, int i12) {
            this.f33801a = i11;
            this.f33802b = i12;
        }

        /* renamed from: a */
        public int m39213a() {
            return this.f33802b;
        }

        /* renamed from: b */
        public int m39214b() {
            return this.f33801a;
        }
    }

    /* renamed from: com.google.android.material.internal.q$g */
    public static class g implements e {

        /* renamed from: a */
        public final C0547f f33803a;

        /* renamed from: b */
        public boolean f33804b;

        public g(C0547f c0547f) {
            this.f33803a = c0547f;
        }

        /* renamed from: a */
        public C0547f m39215a() {
            return this.f33803a;
        }
    }

    /* renamed from: com.google.android.material.internal.q$h */
    public class h extends C2614u {
        public h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.C2614u, androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            c0105y.m335q0(C0105y.f.m365a(C10959q.this.f33772f.m39203O(), 1, false));
        }
    }

    /* renamed from: com.google.android.material.internal.q$i */
    public static class i extends l {
        public i(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(AbstractC17641i.f51133g, viewGroup, false));
            this.f9228a.setOnClickListener(onClickListener);
        }
    }

    /* renamed from: com.google.android.material.internal.q$j */
    public static class j extends l {
        public j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(AbstractC17641i.f51135i, viewGroup, false));
        }
    }

    /* renamed from: com.google.android.material.internal.q$k */
    public static class k extends l {
        public k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(AbstractC17641i.f51136j, viewGroup, false));
        }
    }

    /* renamed from: com.google.android.material.internal.q$l */
    public static abstract class l extends RecyclerView.AbstractC2584z {
        public l(View view) {
            super(view);
        }
    }

    /* renamed from: A */
    public int m39157A() {
        return this.f33788v;
    }

    /* renamed from: B */
    public final boolean m39158B() {
        return m39188q() > 0;
    }

    /* renamed from: C */
    public View m39159C(int i11) {
        View viewInflate = this.f33773g.inflate(i11, (ViewGroup) this.f33768b, false);
        m39183d(viewInflate);
        return viewInflate;
    }

    /* renamed from: D */
    public void m39160D(boolean z11) {
        if (this.f33791y != z11) {
            this.f33791y = z11;
            m39182Z();
        }
    }

    /* renamed from: E */
    public void m39161E(C0547f c0547f) {
        this.f33772f.m39210V(c0547f);
    }

    /* renamed from: F */
    public void m39162F(int i11) {
        this.f33787u = i11;
        mo1654i(false);
    }

    /* renamed from: G */
    public void m39163G(int i11) {
        this.f33786t = i11;
        mo1654i(false);
    }

    /* renamed from: H */
    public void m39164H(int i11) {
        this.f33771e = i11;
    }

    /* renamed from: I */
    public void m39165I(Drawable drawable) {
        this.f33780n = drawable;
        mo1654i(false);
    }

    /* renamed from: J */
    public void m39166J(RippleDrawable rippleDrawable) {
        this.f33781o = rippleDrawable;
        mo1654i(false);
    }

    /* renamed from: K */
    public void m39167K(int i11) {
        this.f33782p = i11;
        mo1654i(false);
    }

    /* renamed from: L */
    public void m39168L(int i11) {
        this.f33784r = i11;
        mo1654i(false);
    }

    /* renamed from: M */
    public void m39169M(int i11) {
        if (this.f33785s != i11) {
            this.f33785s = i11;
            this.f33790x = true;
            mo1654i(false);
        }
    }

    /* renamed from: N */
    public void m39170N(ColorStateList colorStateList) {
        this.f33779m = colorStateList;
        mo1654i(false);
    }

    /* renamed from: O */
    public void m39171O(int i11) {
        this.f33792z = i11;
        mo1654i(false);
    }

    /* renamed from: P */
    public void m39172P(int i11) {
        this.f33776j = i11;
        mo1654i(false);
    }

    /* renamed from: Q */
    public void m39173Q(boolean z11) {
        this.f33777k = z11;
        mo1654i(false);
    }

    /* renamed from: R */
    public void m39174R(ColorStateList colorStateList) {
        this.f33778l = colorStateList;
        mo1654i(false);
    }

    /* renamed from: S */
    public void m39175S(int i11) {
        this.f33783q = i11;
        mo1654i(false);
    }

    /* renamed from: T */
    public void m39176T(int i11) {
        this.f33765C = i11;
        NavigationMenuView navigationMenuView = this.f33767a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i11);
        }
    }

    /* renamed from: U */
    public void m39177U(ColorStateList colorStateList) {
        this.f33775i = colorStateList;
        mo1654i(false);
    }

    /* renamed from: V */
    public void m39178V(int i11) {
        this.f33789w = i11;
        mo1654i(false);
    }

    /* renamed from: W */
    public void m39179W(int i11) {
        this.f33788v = i11;
        mo1654i(false);
    }

    /* renamed from: X */
    public void m39180X(int i11) {
        this.f33774h = i11;
        mo1654i(false);
    }

    /* renamed from: Y */
    public void m39181Y(boolean z11) {
        c cVar = this.f33772f;
        if (cVar != null) {
            cVar.m39211W(z11);
        }
    }

    /* renamed from: Z */
    public final void m39182Z() {
        int i11 = (m39158B() || !this.f33791y) ? 0 : this.f33763A;
        NavigationMenuView navigationMenuView = this.f33767a;
        navigationMenuView.setPadding(0, i11, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: a */
    public void mo1647a(C0545d c0545d, boolean z11) {
        InterfaceC0549h.a aVar = this.f33769c;
        if (aVar != null) {
            aVar.mo1477a(c0545d, z11);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: c */
    public boolean mo1676c(C0545d c0545d, C0547f c0547f) {
        return false;
    }

    /* renamed from: d */
    public void m39183d(View view) {
        this.f33768b.addView(view);
        NavigationMenuView navigationMenuView = this.f33767a;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: f */
    public void mo1651f(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f33767a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f33772f.m39208T(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.f33768b.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: g */
    public boolean mo1652g(SubMenuC0552k subMenuC0552k) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    public int getId() {
        return this.f33771e;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: h */
    public Parcelable mo1653h() {
        Bundle bundle = new Bundle();
        if (this.f33767a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f33767a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f33772f;
        if (cVar != null) {
            bundle.putBundle("android:menu:adapter", cVar.m39201M());
        }
        if (this.f33768b != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.f33768b.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: i */
    public void mo1654i(boolean z11) {
        c cVar = this.f33772f;
        if (cVar != null) {
            cVar.m39212X();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: j */
    public boolean mo1655j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: k */
    public boolean mo1678k(C0545d c0545d, C0547f c0547f) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: l */
    public void mo1679l(Context context, C0545d c0545d) {
        this.f33773g = LayoutInflater.from(context);
        this.f33770d = c0545d;
        this.f33764B = context.getResources().getDimensionPixelOffset(AbstractC17637e.f50996l);
    }

    /* renamed from: m */
    public void m39184m(WindowInsetsCompat windowInsetsCompat) {
        int iM7466l = windowInsetsCompat.m7466l();
        if (this.f33763A != iM7466l) {
            this.f33763A = iM7466l;
            m39182Z();
        }
        NavigationMenuView navigationMenuView = this.f33767a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, windowInsetsCompat.m7463i());
        ViewCompat.m7275l(this.f33768b, windowInsetsCompat);
    }

    /* renamed from: n */
    public C0547f m39185n() {
        return this.f33772f.m39202N();
    }

    /* renamed from: o */
    public int m39186o() {
        return this.f33787u;
    }

    /* renamed from: p */
    public int m39187p() {
        return this.f33786t;
    }

    /* renamed from: q */
    public int m39188q() {
        return this.f33768b.getChildCount();
    }

    /* renamed from: r */
    public Drawable m39189r() {
        return this.f33780n;
    }

    /* renamed from: s */
    public int m39190s() {
        return this.f33782p;
    }

    /* renamed from: t */
    public int m39191t() {
        return this.f33784r;
    }

    /* renamed from: u */
    public int m39192u() {
        return this.f33792z;
    }

    /* renamed from: v */
    public ColorStateList m39193v() {
        return this.f33778l;
    }

    /* renamed from: w */
    public ColorStateList m39194w() {
        return this.f33779m;
    }

    /* renamed from: x */
    public int m39195x() {
        return this.f33783q;
    }

    /* renamed from: y */
    public InterfaceC0550i m39196y(ViewGroup viewGroup) {
        if (this.f33767a == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.f33773g.inflate(AbstractC17641i.f51137k, viewGroup, false);
            this.f33767a = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new h(this.f33767a));
            if (this.f33772f == null) {
                this.f33772f = new c();
            }
            int i11 = this.f33765C;
            if (i11 != -1) {
                this.f33767a.setOverScrollMode(i11);
            }
            LinearLayout linearLayout = (LinearLayout) this.f33773g.inflate(AbstractC17641i.f51134h, (ViewGroup) this.f33767a, false);
            this.f33768b = linearLayout;
            ViewCompat.m7220M0(linearLayout, 2);
            this.f33767a.setAdapter(this.f33772f);
        }
        return this.f33767a;
    }

    /* renamed from: z */
    public int m39197z() {
        return this.f33789w;
    }
}
