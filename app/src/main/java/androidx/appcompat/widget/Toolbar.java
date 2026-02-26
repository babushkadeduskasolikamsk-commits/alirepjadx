package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.C0547f;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.appcompat.view.menu.SubMenuC0552k;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.AbstractC1676f;
import androidx.core.view.C1686k;
import androidx.core.view.InterfaceC1684j;
import androidx.core.view.InterfaceC1692n;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.extension.UCCore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.time.DurationKt;
import p315j$.util.Objects;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18824j;
import p404m0.AbstractC19008a;
import p503q0.C20337g;
import p503q0.InterfaceC20333c;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC1684j {

    /* renamed from: A */
    public ColorStateList f2218A;

    /* renamed from: B */
    public boolean f2219B;

    /* renamed from: C */
    public boolean f2220C;

    /* renamed from: D */
    public final ArrayList f2221D;

    /* renamed from: E */
    public final ArrayList f2222E;

    /* renamed from: F */
    public final int[] f2223F;

    /* renamed from: G */
    public final C1686k f2224G;

    /* renamed from: H */
    public ArrayList f2225H;

    /* renamed from: I */
    public InterfaceC0632h f2226I;

    /* renamed from: J */
    public final ActionMenuView.InterfaceC0572e f2227J;

    /* renamed from: K */
    public C0671s0 f2228K;

    /* renamed from: L */
    public ActionMenuPresenter f2229L;

    /* renamed from: M */
    public C0630f f2230M;

    /* renamed from: N */
    public InterfaceC0549h.a f2231N;

    /* renamed from: O */
    public C0545d.a f2232O;

    /* renamed from: P */
    public boolean f2233P;

    /* renamed from: Q */
    public OnBackInvokedCallback f2234Q;

    /* renamed from: R */
    public OnBackInvokedDispatcher f2235R;

    /* renamed from: S */
    public boolean f2236S;

    /* renamed from: V */
    public final Runnable f2237V;

    /* renamed from: a */
    public ActionMenuView f2238a;

    /* renamed from: b */
    public TextView f2239b;

    /* renamed from: c */
    public TextView f2240c;

    /* renamed from: d */
    public ImageButton f2241d;

    /* renamed from: e */
    public ImageView f2242e;

    /* renamed from: f */
    public Drawable f2243f;

    /* renamed from: g */
    public CharSequence f2244g;

    /* renamed from: h */
    public ImageButton f2245h;

    /* renamed from: i */
    public View f2246i;

    /* renamed from: j */
    public Context f2247j;

    /* renamed from: k */
    public int f2248k;

    /* renamed from: l */
    public int f2249l;

    /* renamed from: m */
    public int f2250m;

    /* renamed from: n */
    public int f2251n;

    /* renamed from: o */
    public int f2252o;

    /* renamed from: p */
    public int f2253p;

    /* renamed from: q */
    public int f2254q;

    /* renamed from: r */
    public int f2255r;

    /* renamed from: s */
    public int f2256s;

    /* renamed from: t */
    public C0649h0 f2257t;

    /* renamed from: u */
    public int f2258u;

    /* renamed from: v */
    public int f2259v;

    /* renamed from: w */
    public int f2260w;

    /* renamed from: x */
    public CharSequence f2261x;

    /* renamed from: y */
    public CharSequence f2262y;

    /* renamed from: z */
    public ColorStateList f2263z;

    /* renamed from: androidx.appcompat.widget.Toolbar$a */
    /* loaded from: classes3.dex */
    public class C0625a implements ActionMenuView.InterfaceC0572e {
        public C0625a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0572e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f2224G.m7640d(menuItem)) {
                return true;
            }
            InterfaceC0632h interfaceC0632h = Toolbar.this.f2226I;
            if (interfaceC0632h != null) {
                return interfaceC0632h.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$b */
    /* loaded from: classes3.dex */
    public class RunnableC0626b implements Runnable {
        public RunnableC0626b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.m2105Q();
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$c */
    /* loaded from: classes3.dex */
    public class C0627c implements C0545d.a {
        public C0627c() {
        }

        @Override // androidx.appcompat.view.menu.C0545d.a
        /* renamed from: a */
        public boolean mo1432a(C0545d c0545d, MenuItem menuItem) {
            C0545d.a aVar = Toolbar.this.f2232O;
            return aVar != null && aVar.mo1432a(c0545d, menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0545d.a
        /* renamed from: b */
        public void mo1435b(C0545d c0545d) {
            if (!Toolbar.this.f2238a.m1873E()) {
                Toolbar.this.f2224G.m7641e(c0545d);
            }
            C0545d.a aVar = Toolbar.this.f2232O;
            if (aVar != null) {
                aVar.mo1435b(c0545d);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$d */
    /* loaded from: classes3.dex */
    public class ViewOnClickListenerC0628d implements View.OnClickListener {
        public ViewOnClickListenerC0628d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.m2111e();
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$e */
    /* loaded from: classes3.dex */
    public static class C0629e {
        /* renamed from: a */
        public static OnBackInvokedDispatcher m2136a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        /* renamed from: b */
        public static OnBackInvokedCallback m2137b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.r0
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        /* renamed from: c */
        public static void m2138c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(DurationKt.NANOS_IN_MILLIS, (OnBackInvokedCallback) obj2);
        }

        /* renamed from: d */
        public static void m2139d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$f */
    /* loaded from: classes3.dex */
    public class C0630f implements InterfaceC0549h {

        /* renamed from: a */
        public C0545d f2270a;

        /* renamed from: b */
        public C0547f f2271b;

        public C0630f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h
        /* renamed from: a */
        public void mo1647a(C0545d c0545d, boolean z11) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h
        /* renamed from: c */
        public boolean mo1676c(C0545d c0545d, C0547f c0547f) {
            Toolbar.this.m2113g();
            ViewParent parent = Toolbar.this.f2245h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f2245h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f2245h);
            }
            Toolbar.this.f2246i = c0547f.getActionView();
            this.f2271b = c0547f;
            ViewParent parent2 = Toolbar.this.f2246i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f2246i);
                }
                C0631g c0631gGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                c0631gGenerateDefaultLayoutParams.f1260a = (toolbar4.f2251n & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) | 8388611;
                c0631gGenerateDefaultLayoutParams.f2273b = 2;
                toolbar4.f2246i.setLayoutParams(c0631gGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f2246i);
            }
            Toolbar.this.m2097I();
            Toolbar.this.requestLayout();
            c0547f.m1780r(true);
            KeyEvent.Callback callback = Toolbar.this.f2246i;
            if (callback instanceof InterfaceC20333c) {
                ((InterfaceC20333c) callback).onActionViewExpanded();
            }
            Toolbar.this.m2106R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h
        /* renamed from: f */
        public void mo1651f(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h
        /* renamed from: g */
        public boolean mo1652g(SubMenuC0552k subMenuC0552k) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h
        /* renamed from: h */
        public Parcelable mo1653h() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h
        /* renamed from: i */
        public void mo1654i(boolean z11) {
            if (this.f2271b != null) {
                C0545d c0545d = this.f2270a;
                if (c0545d != null) {
                    int size = c0545d.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        if (this.f2270a.getItem(i11) == this.f2271b) {
                            return;
                        }
                    }
                }
                mo1678k(this.f2270a, this.f2271b);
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
            KeyEvent.Callback callback = Toolbar.this.f2246i;
            if (callback instanceof InterfaceC20333c) {
                ((InterfaceC20333c) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f2246i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f2245h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f2246i = null;
            toolbar3.m2107a();
            this.f2271b = null;
            Toolbar.this.requestLayout();
            c0547f.m1780r(false);
            Toolbar.this.m2106R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h
        /* renamed from: l */
        public void mo1679l(Context context, C0545d c0545d) {
            C0547f c0547f;
            C0545d c0545d2 = this.f2270a;
            if (c0545d2 != null && (c0547f = this.f2271b) != null) {
                c0545d2.mo1735f(c0547f);
            }
            this.f2270a = c0545d;
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$h */
    /* loaded from: classes3.dex */
    public interface InterfaceC0632h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18815a.f54459N);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i11 = 0; i11 < menu.size(); i11++) {
            arrayList.add(menu.getItem(i11));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C20337g(getContext());
    }

    /* renamed from: A */
    public boolean m2089A() {
        ActionMenuView actionMenuView = this.f2238a;
        return actionMenuView != null && actionMenuView.m1872D();
    }

    /* renamed from: B */
    public boolean m2090B() {
        ActionMenuView actionMenuView = this.f2238a;
        return actionMenuView != null && actionMenuView.m1873E();
    }

    /* renamed from: C */
    public final int m2091C(View view, int i11, int[] iArr, int i12) {
        C0631g c0631g = (C0631g) view.getLayoutParams();
        int i13 = ((ViewGroup.MarginLayoutParams) c0631g).leftMargin - iArr[0];
        int iMax = i11 + Math.max(0, i13);
        iArr[0] = Math.max(0, -i13);
        int iM2123q = m2123q(view, i12);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM2123q, iMax + measuredWidth, view.getMeasuredHeight() + iM2123q);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) c0631g).rightMargin;
    }

    /* renamed from: D */
    public final int m2092D(View view, int i11, int[] iArr, int i12) {
        C0631g c0631g = (C0631g) view.getLayoutParams();
        int i13 = ((ViewGroup.MarginLayoutParams) c0631g).rightMargin - iArr[1];
        int iMax = i11 - Math.max(0, i13);
        iArr[1] = Math.max(0, -i13);
        int iM2123q = m2123q(view, i12);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM2123q, iMax, view.getMeasuredHeight() + iM2123q);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c0631g).leftMargin);
    }

    /* renamed from: E */
    public final int m2093E(View view, int i11, int i12, int i13, int i14, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i15 = marginLayoutParams.leftMargin - iArr[0];
        int i16 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i15) + Math.max(0, i16);
        iArr[0] = Math.max(0, -i15);
        iArr[1] = Math.max(0, -i16);
        view.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight() + iMax + i12, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i13, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i14, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* renamed from: F */
    public final void m2094F(View view, int i11, int i12, int i13, int i14, int i15) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i12, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i13, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i14, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i15 >= 0) {
            if (mode != 0) {
                i15 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i15);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i15, UCCore.VERIFY_POLICY_QUICK);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* renamed from: G */
    public final void m2095G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f2224G.m7638b(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f2225H = currentMenuItems2;
    }

    /* renamed from: H */
    public final void m2096H() {
        removeCallbacks(this.f2237V);
        post(this.f2237V);
    }

    /* renamed from: I */
    public void m2097I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((C0631g) childAt.getLayoutParams()).f2273b != 2 && childAt != this.f2238a) {
                removeViewAt(childCount);
                this.f2222E.add(childAt);
            }
        }
    }

    /* renamed from: J */
    public void m2098J(int i11, int i12) {
        m2114h();
        this.f2257t.m2276g(i11, i12);
    }

    /* renamed from: K */
    public void m2099K(C0545d c0545d, ActionMenuPresenter actionMenuPresenter) {
        if (c0545d == null && this.f2238a == null) {
            return;
        }
        m2117k();
        C0545d c0545dM1876I = this.f2238a.m1876I();
        if (c0545dM1876I == c0545d) {
            return;
        }
        if (c0545dM1876I != null) {
            c0545dM1876I.m1716R(this.f2229L);
            c0545dM1876I.m1716R(this.f2230M);
        }
        if (this.f2230M == null) {
            this.f2230M = new C0630f();
        }
        actionMenuPresenter.m1859J(true);
        if (c0545d != null) {
            c0545d.m1729c(actionMenuPresenter, this.f2247j);
            c0545d.m1729c(this.f2230M, this.f2247j);
        } else {
            actionMenuPresenter.mo1679l(this.f2247j, null);
            this.f2230M.mo1679l(this.f2247j, null);
            actionMenuPresenter.mo1654i(true);
            this.f2230M.mo1654i(true);
        }
        this.f2238a.setPopupTheme(this.f2248k);
        this.f2238a.setPresenter(actionMenuPresenter);
        this.f2229L = actionMenuPresenter;
        m2106R();
    }

    @Override // androidx.core.view.InterfaceC1684j
    /* renamed from: K0 */
    public void mo1129K0(InterfaceC1692n interfaceC1692n) {
        this.f2224G.m7637a(interfaceC1692n);
    }

    /* renamed from: L */
    public void m2100L(InterfaceC0549h.a aVar, C0545d.a aVar2) {
        this.f2231N = aVar;
        this.f2232O = aVar2;
        ActionMenuView actionMenuView = this.f2238a;
        if (actionMenuView != null) {
            actionMenuView.m1877J(aVar, aVar2);
        }
    }

    /* renamed from: M */
    public void m2101M(Context context, int i11) {
        this.f2250m = i11;
        TextView textView = this.f2240c;
        if (textView != null) {
            textView.setTextAppearance(context, i11);
        }
    }

    /* renamed from: N */
    public void m2102N(Context context, int i11) {
        this.f2249l = i11;
        TextView textView = this.f2239b;
        if (textView != null) {
            textView.setTextAppearance(context, i11);
        }
    }

    /* renamed from: O */
    public final boolean m2103O() {
        if (!this.f2233P) {
            return false;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (m2104P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: P */
    public final boolean m2104P(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: Q */
    public boolean m2105Q() {
        ActionMenuView actionMenuView = this.f2238a;
        return actionMenuView != null && actionMenuView.m1878K();
    }

    /* renamed from: R */
    public void m2106R() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM2136a = C0629e.m2136a(this);
            boolean z11 = m2128v() && onBackInvokedDispatcherM2136a != null && isAttachedToWindow() && this.f2236S;
            if (z11 && this.f2235R == null) {
                if (this.f2234Q == null) {
                    this.f2234Q = C0629e.m2137b(new Runnable() { // from class: androidx.appcompat.widget.p0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f2432a.m2111e();
                        }
                    });
                }
                C0629e.m2138c(onBackInvokedDispatcherM2136a, this.f2234Q);
                this.f2235R = onBackInvokedDispatcherM2136a;
                return;
            }
            if (z11 || (onBackInvokedDispatcher = this.f2235R) == null) {
                return;
            }
            C0629e.m2139d(onBackInvokedDispatcher, this.f2234Q);
            this.f2235R = null;
        }
    }

    /* renamed from: a */
    public void m2107a() {
        for (int size = this.f2222E.size() - 1; size >= 0; size--) {
            addView((View) this.f2222E.get(size));
        }
        this.f2222E.clear();
    }

    /* renamed from: b */
    public final void m2108b(List list, int i11) {
        boolean z11 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iM7584b = AbstractC1676f.m7584b(i11, getLayoutDirection());
        list.clear();
        if (!z11) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                C0631g c0631g = (C0631g) childAt.getLayoutParams();
                if (c0631g.f2273b == 0 && m2104P(childAt) && m2122p(c0631g.f1260a) == iM7584b) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i13 = childCount - 1; i13 >= 0; i13--) {
            View childAt2 = getChildAt(i13);
            C0631g c0631g2 = (C0631g) childAt2.getLayoutParams();
            if (c0631g2.f2273b == 0 && m2104P(childAt2) && m2122p(c0631g2.f1260a) == iM7584b) {
                list.add(childAt2);
            }
        }
    }

    /* renamed from: c */
    public final void m2109c(View view, boolean z11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C0631g c0631gGenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (C0631g) layoutParams;
        c0631gGenerateDefaultLayoutParams.f2273b = 1;
        if (!z11 || this.f2246i == null) {
            addView(view, c0631gGenerateDefaultLayoutParams);
        } else {
            view.setLayoutParams(c0631gGenerateDefaultLayoutParams);
            this.f2222E.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0631g);
    }

    /* renamed from: d */
    public boolean m2110d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f2238a) != null && actionMenuView.m1874F();
    }

    /* renamed from: e */
    public void m2111e() {
        C0630f c0630f = this.f2230M;
        C0547f c0547f = c0630f == null ? null : c0630f.f2271b;
        if (c0547f != null) {
            c0547f.collapseActionView();
        }
    }

    /* renamed from: f */
    public void m2112f() {
        ActionMenuView actionMenuView = this.f2238a;
        if (actionMenuView != null) {
            actionMenuView.m1882w();
        }
    }

    /* renamed from: g */
    public void m2113g() {
        if (this.f2245h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, AbstractC18815a.f54458M);
            this.f2245h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f2243f);
            this.f2245h.setContentDescription(this.f2244g);
            C0631g c0631gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0631gGenerateDefaultLayoutParams.f1260a = (this.f2251n & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) | 8388611;
            c0631gGenerateDefaultLayoutParams.f2273b = 2;
            this.f2245h.setLayoutParams(c0631gGenerateDefaultLayoutParams);
            this.f2245h.setOnClickListener(new ViewOnClickListenerC0628d());
        }
    }

    @Override // androidx.core.view.InterfaceC1684j
    /* renamed from: g0 */
    public void mo1139g0(InterfaceC1692n interfaceC1692n) {
        this.f2224G.m7642f(interfaceC1692n);
    }

    @Nullable
    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f2245h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Nullable
    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f2245h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C0649h0 c0649h0 = this.f2257t;
        if (c0649h0 != null) {
            return c0649h0.m2270a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i11 = this.f2259v;
        return i11 != Integer.MIN_VALUE ? i11 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C0649h0 c0649h0 = this.f2257t;
        if (c0649h0 != null) {
            return c0649h0.m2271b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        C0649h0 c0649h0 = this.f2257t;
        if (c0649h0 != null) {
            return c0649h0.m2272c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        C0649h0 c0649h0 = this.f2257t;
        if (c0649h0 != null) {
            return c0649h0.m2273d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i11 = this.f2258u;
        return i11 != Integer.MIN_VALUE ? i11 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        C0545d c0545dM1876I;
        ActionMenuView actionMenuView = this.f2238a;
        return (actionMenuView == null || (c0545dM1876I = actionMenuView.m1876I()) == null || !c0545dM1876I.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f2259v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f2258u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f2242e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f2242e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m2116j();
        return this.f2238a.getMenu();
    }

    @Nullable
    @VisibleForTesting
    public View getNavButtonView() {
        return this.f2241d;
    }

    @Nullable
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f2241d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Nullable
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f2241d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.f2229L;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        m2116j();
        return this.f2238a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f2247j;
    }

    @StyleRes
    public int getPopupTheme() {
        return this.f2248k;
    }

    public CharSequence getSubtitle() {
        return this.f2262y;
    }

    @Nullable
    @VisibleForTesting
    public final TextView getSubtitleTextView() {
        return this.f2240c;
    }

    public CharSequence getTitle() {
        return this.f2261x;
    }

    public int getTitleMarginBottom() {
        return this.f2256s;
    }

    public int getTitleMarginEnd() {
        return this.f2254q;
    }

    public int getTitleMarginStart() {
        return this.f2253p;
    }

    public int getTitleMarginTop() {
        return this.f2255r;
    }

    @Nullable
    @VisibleForTesting
    public final TextView getTitleTextView() {
        return this.f2239b;
    }

    @RestrictTo
    public InterfaceC0674u getWrapper() {
        if (this.f2228K == null) {
            this.f2228K = new C0671s0(this, true);
        }
        return this.f2228K;
    }

    /* renamed from: h */
    public final void m2114h() {
        if (this.f2257t == null) {
            this.f2257t = new C0649h0();
        }
    }

    /* renamed from: i */
    public final void m2115i() {
        if (this.f2242e == null) {
            this.f2242e = new AppCompatImageView(getContext());
        }
    }

    /* renamed from: j */
    public final void m2116j() {
        m2117k();
        if (this.f2238a.m1876I() == null) {
            C0545d c0545d = (C0545d) this.f2238a.getMenu();
            if (this.f2230M == null) {
                this.f2230M = new C0630f();
            }
            this.f2238a.setExpandedActionViewsExclusive(true);
            c0545d.m1729c(this.f2230M, this.f2247j);
            m2106R();
        }
    }

    /* renamed from: k */
    public final void m2117k() {
        if (this.f2238a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f2238a = actionMenuView;
            actionMenuView.setPopupTheme(this.f2248k);
            this.f2238a.setOnMenuItemClickListener(this.f2227J);
            this.f2238a.m1877J(this.f2231N, new C0627c());
            C0631g c0631gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0631gGenerateDefaultLayoutParams.f1260a = (this.f2251n & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) | 8388613;
            this.f2238a.setLayoutParams(c0631gGenerateDefaultLayoutParams);
            m2109c(this.f2238a, false);
        }
    }

    /* renamed from: l */
    public final void m2118l() {
        if (this.f2241d == null) {
            this.f2241d = new AppCompatImageButton(getContext(), null, AbstractC18815a.f54458M);
            C0631g c0631gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0631gGenerateDefaultLayoutParams.f1260a = (this.f2251n & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) | 8388611;
            this.f2241d.setLayoutParams(c0631gGenerateDefaultLayoutParams);
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C0631g generateDefaultLayoutParams() {
        return new C0631g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public C0631g generateLayoutParams(AttributeSet attributeSet) {
        return new C0631g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C0631g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0631g ? new C0631g((C0631g) layoutParams) : layoutParams instanceof ActionBar.C0479a ? new C0631g((ActionBar.C0479a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0631g((ViewGroup.MarginLayoutParams) layoutParams) : new C0631g(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2106R();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f2237V);
        m2106R();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2220C = false;
        }
        if (!this.f2220C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f2220C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2220C = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0297 A[LOOP:0: B:104:0x0295->B:105:0x0297, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b5 A[LOOP:1: B:107:0x02b3->B:108:0x02b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02eb A[LOOP:2: B:116:0x02e9->B:117:0x02eb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iCombineMeasuredStates2;
        int iMax2;
        int measuredHeight;
        int[] iArr2 = this.f2223F;
        boolean zM2506b = AbstractC0685z0.m2506b(this);
        int i13 = !zM2506b ? 1 : 0;
        if (m2104P(this.f2241d)) {
            m2094F(this.f2241d, i11, 0, i12, 0, this.f2252o);
            measuredWidth = this.f2241d.getMeasuredWidth() + m2125s(this.f2241d);
            iMax = Math.max(0, this.f2241d.getMeasuredHeight() + m2126t(this.f2241d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f2241d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m2104P(this.f2245h)) {
            m2094F(this.f2245h, i11, 0, i12, 0, this.f2252o);
            measuredWidth = this.f2245h.getMeasuredWidth() + m2125s(this.f2245h);
            iMax = Math.max(iMax, this.f2245h.getMeasuredHeight() + m2126t(this.f2245h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2245h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zM2506b ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (m2104P(this.f2238a)) {
            m2094F(this.f2238a, i11, iMax3, i12, 0, this.f2252o);
            measuredWidth2 = this.f2238a.getMeasuredWidth() + m2125s(this.f2238a);
            iMax = Math.max(iMax, this.f2238a.getMeasuredHeight() + m2126t(this.f2238a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2238a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i13] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (m2104P(this.f2246i)) {
            iArr = iArr2;
            iMax4 += m2093E(this.f2246i, i11, iMax4, i12, 0, iArr);
            iMax = Math.max(iMax, this.f2246i.getMeasuredHeight() + m2126t(this.f2246i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2246i.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (m2104P(this.f2242e)) {
            iMax4 += m2093E(this.f2242e, i11, iMax4, i12, 0, iArr);
            iMax = Math.max(iMax, this.f2242e.getMeasuredHeight() + m2126t(this.f2242e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2242e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (((C0631g) childAt.getLayoutParams()).f2273b == 0 && m2104P(childAt)) {
                iMax4 += m2093E(childAt, i11, iMax4, i12, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + m2126t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i15 = iMax4;
        int i16 = this.f2255r + this.f2256s;
        int i17 = this.f2253p + this.f2254q;
        if (m2104P(this.f2239b)) {
            m2093E(this.f2239b, i11, i15 + i17, i12, i16, iArr);
            int measuredWidth3 = this.f2239b.getMeasuredWidth() + m2125s(this.f2239b);
            int measuredHeight2 = this.f2239b.getMeasuredHeight() + m2126t(this.f2239b);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f2239b.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            measuredHeight = 0;
        }
        if (m2104P(this.f2240c)) {
            iMax2 = Math.max(iMax2, m2093E(this.f2240c, i11, i15 + i17, i12, i16 + measuredHeight, iArr));
            measuredHeight += this.f2240c.getMeasuredHeight() + m2126t(this.f2240c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f2240c.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, measuredHeight);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i15 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i11, (-16777216) & iCombineMeasuredStates2), m2103O() ? 0 : View.resolveSizeAndState(Math.max(iMax6 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i12, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        ActionMenuView actionMenuView = this.f2238a;
        C0545d c0545dM1876I = actionMenuView != null ? actionMenuView.m1876I() : null;
        int i11 = savedState.f2264c;
        if (i11 != 0 && this.f2230M != null && c0545dM1876I != null && (menuItemFindItem = c0545dM1876I.findItem(i11)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.f2265d) {
            m2096H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i11) {
        super.onRtlPropertiesChanged(i11);
        m2114h();
        this.f2257t.m2275f(i11 == 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0547f c0547f;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        C0630f c0630f = this.f2230M;
        if (c0630f != null && (c0547f = c0630f.f2271b) != null) {
            savedState.f2264c = c0547f.getItemId();
        }
        savedState.f2265d = m2090B();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2219B = false;
        }
        if (!this.f2219B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f2219B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2219B = false;
        }
        return true;
    }

    /* renamed from: p */
    public final int m2122p(int i11) {
        int layoutDirection = getLayoutDirection();
        int iM7584b = AbstractC1676f.m7584b(i11, layoutDirection) & 7;
        return (iM7584b == 1 || iM7584b == 3 || iM7584b == 5) ? iM7584b : layoutDirection == 1 ? 5 : 3;
    }

    /* renamed from: q */
    public final int m2123q(View view, int i11) {
        C0631g c0631g = (C0631g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i12 = i11 > 0 ? (measuredHeight - i11) / 2 : 0;
        int iM2124r = m2124r(c0631g.f1260a);
        if (iM2124r == 48) {
            return getPaddingTop() - i12;
        }
        if (iM2124r == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0631g).bottomMargin) - i12;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i13 = ((ViewGroup.MarginLayoutParams) c0631g).topMargin;
        if (iMax < i13) {
            iMax = i13;
        } else {
            int i14 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i15 = ((ViewGroup.MarginLayoutParams) c0631g).bottomMargin;
            if (i14 < i15) {
                iMax = Math.max(0, iMax - (i15 - i14));
            }
        }
        return paddingTop + iMax;
    }

    /* renamed from: r */
    public final int m2124r(int i11) {
        int i12 = i11 & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
        return (i12 == 16 || i12 == 48 || i12 == 80) ? i12 : this.f2260w & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
    }

    /* renamed from: s */
    public final int m2125s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    public void setBackInvokedCallbackEnabled(boolean z11) {
        if (this.f2236S != z11) {
            this.f2236S = z11;
            m2106R();
        }
    }

    public void setCollapseContentDescription(@StringRes int i11) {
        setCollapseContentDescription(i11 != 0 ? getContext().getText(i11) : null);
    }

    public void setCollapseIcon(@DrawableRes int i11) {
        setCollapseIcon(AbstractC19008a.m60966b(getContext(), i11));
    }

    @RestrictTo
    public void setCollapsible(boolean z11) {
        this.f2233P = z11;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i11) {
        if (i11 < 0) {
            i11 = Integer.MIN_VALUE;
        }
        if (i11 != this.f2259v) {
            this.f2259v = i11;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i11) {
        if (i11 < 0) {
            i11 = Integer.MIN_VALUE;
        }
        if (i11 != this.f2258u) {
            this.f2258u = i11;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(@DrawableRes int i11) {
        setLogo(AbstractC19008a.m60966b(getContext(), i11));
    }

    public void setLogoDescription(@StringRes int i11) {
        setLogoDescription(getContext().getText(i11));
    }

    public void setNavigationContentDescription(@StringRes int i11) {
        setNavigationContentDescription(i11 != 0 ? getContext().getText(i11) : null);
    }

    public void setNavigationIcon(@DrawableRes int i11) {
        setNavigationIcon(AbstractC19008a.m60966b(getContext(), i11));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m2118l();
        this.f2241d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC0632h interfaceC0632h) {
        this.f2226I = interfaceC0632h;
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        m2116j();
        this.f2238a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(@StyleRes int i11) {
        if (this.f2248k != i11) {
            this.f2248k = i11;
            if (i11 == 0) {
                this.f2247j = getContext();
            } else {
                this.f2247j = new ContextThemeWrapper(getContext(), i11);
            }
        }
    }

    public void setSubtitle(@StringRes int i11) {
        setSubtitle(getContext().getText(i11));
    }

    public void setSubtitleTextColor(@ColorInt int i11) {
        setSubtitleTextColor(ColorStateList.valueOf(i11));
    }

    public void setTitle(@StringRes int i11) {
        setTitle(getContext().getText(i11));
    }

    public void setTitleMarginBottom(int i11) {
        this.f2256s = i11;
        requestLayout();
    }

    public void setTitleMarginEnd(int i11) {
        this.f2254q = i11;
        requestLayout();
    }

    public void setTitleMarginStart(int i11) {
        this.f2253p = i11;
        requestLayout();
    }

    public void setTitleMarginTop(int i11) {
        this.f2255r = i11;
        requestLayout();
    }

    public void setTitleTextColor(@ColorInt int i11) {
        setTitleTextColor(ColorStateList.valueOf(i11));
    }

    /* renamed from: t */
    public final int m2126t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: u */
    public final int m2127u(List list, int[] iArr) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int size = list.size();
        int i13 = 0;
        int measuredWidth = 0;
        while (i13 < size) {
            View view = (View) list.get(i13);
            C0631g c0631g = (C0631g) view.getLayoutParams();
            int i14 = ((ViewGroup.MarginLayoutParams) c0631g).leftMargin - i11;
            int i15 = ((ViewGroup.MarginLayoutParams) c0631g).rightMargin - i12;
            int iMax = Math.max(0, i14);
            int iMax2 = Math.max(0, i15);
            int iMax3 = Math.max(0, -i14);
            int iMax4 = Math.max(0, -i15);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i13++;
            i12 = iMax4;
            i11 = iMax3;
        }
        return measuredWidth;
    }

    /* renamed from: v */
    public boolean m2128v() {
        C0630f c0630f = this.f2230M;
        return (c0630f == null || c0630f.f2271b == null) ? false : true;
    }

    /* renamed from: w */
    public boolean m2129w() {
        ActionMenuView actionMenuView = this.f2238a;
        return actionMenuView != null && actionMenuView.m1871C();
    }

    /* renamed from: x */
    public void mo2130x(int i11) {
        getMenuInflater().inflate(i11, getMenu());
    }

    /* renamed from: y */
    public void m2131y() {
        Iterator it = this.f2225H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        m2095G();
    }

    /* renamed from: z */
    public final boolean m2132z(View view) {
        return view.getParent() == this || this.f2222E.contains(view);
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$g */
    /* loaded from: classes3.dex */
    public static class C0631g extends ActionBar.C0479a {

        /* renamed from: b */
        public int f2273b;

        public C0631g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2273b = 0;
        }

        /* renamed from: a */
        public void m2140a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public C0631g(int i11, int i12) {
            super(i11, i12);
            this.f2273b = 0;
            this.f1260a = 8388627;
        }

        public C0631g(C0631g c0631g) {
            super((ActionBar.C0479a) c0631g);
            this.f2273b = 0;
            this.f2273b = c0631g.f2273b;
        }

        public C0631g(ActionBar.C0479a c0479a) {
            super(c0479a);
            this.f2273b = 0;
        }

        public C0631g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2273b = 0;
            m2140a(marginLayoutParams);
        }

        public C0631g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2273b = 0;
        }
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f2260w = 8388627;
        this.f2221D = new ArrayList();
        this.f2222E = new ArrayList();
        this.f2223F = new int[2];
        this.f2224G = new C1686k(new Runnable() { // from class: androidx.appcompat.widget.q0
            @Override // java.lang.Runnable
            public final void run() {
                this.f2435a.m2131y();
            }
        });
        this.f2225H = new ArrayList();
        this.f2227J = new C0625a();
        this.f2237V = new RunnableC0626b();
        C0663o0 c0663o0M2346v = C0663o0.m2346v(getContext(), attributeSet, AbstractC18824j.f54857p3, i11, 0);
        ViewCompat.m7302y0(this, context, AbstractC18824j.f54857p3, attributeSet, c0663o0M2346v.m2364r(), i11, 0);
        this.f2249l = c0663o0M2346v.m2360n(AbstractC18824j.f54733R3, 0);
        this.f2250m = c0663o0M2346v.m2360n(AbstractC18824j.f54688I3, 0);
        this.f2260w = c0663o0M2346v.m2358l(AbstractC18824j.f54862q3, this.f2260w);
        this.f2251n = c0663o0M2346v.m2358l(AbstractC18824j.f54867r3, 48);
        int iM2351e = c0663o0M2346v.m2351e(AbstractC18824j.f54703L3, 0);
        iM2351e = c0663o0M2346v.m2365s(AbstractC18824j.f54728Q3) ? c0663o0M2346v.m2351e(AbstractC18824j.f54728Q3, iM2351e) : iM2351e;
        this.f2256s = iM2351e;
        this.f2255r = iM2351e;
        this.f2254q = iM2351e;
        this.f2253p = iM2351e;
        int iM2351e2 = c0663o0M2346v.m2351e(AbstractC18824j.f54718O3, -1);
        if (iM2351e2 >= 0) {
            this.f2253p = iM2351e2;
        }
        int iM2351e3 = c0663o0M2346v.m2351e(AbstractC18824j.f54713N3, -1);
        if (iM2351e3 >= 0) {
            this.f2254q = iM2351e3;
        }
        int iM2351e4 = c0663o0M2346v.m2351e(AbstractC18824j.f54723P3, -1);
        if (iM2351e4 >= 0) {
            this.f2255r = iM2351e4;
        }
        int iM2351e5 = c0663o0M2346v.m2351e(AbstractC18824j.f54708M3, -1);
        if (iM2351e5 >= 0) {
            this.f2256s = iM2351e5;
        }
        this.f2252o = c0663o0M2346v.m2352f(AbstractC18824j.f54658C3, -1);
        int iM2351e6 = c0663o0M2346v.m2351e(AbstractC18824j.f54902y3, Integer.MIN_VALUE);
        int iM2351e7 = c0663o0M2346v.m2351e(AbstractC18824j.f54882u3, Integer.MIN_VALUE);
        int iM2352f = c0663o0M2346v.m2352f(AbstractC18824j.f54892w3, 0);
        int iM2352f2 = c0663o0M2346v.m2352f(AbstractC18824j.f54897x3, 0);
        m2114h();
        this.f2257t.m2274e(iM2352f, iM2352f2);
        if (iM2351e6 != Integer.MIN_VALUE || iM2351e7 != Integer.MIN_VALUE) {
            this.f2257t.m2276g(iM2351e6, iM2351e7);
        }
        this.f2258u = c0663o0M2346v.m2351e(AbstractC18824j.f54907z3, Integer.MIN_VALUE);
        this.f2259v = c0663o0M2346v.m2351e(AbstractC18824j.f54887v3, Integer.MIN_VALUE);
        this.f2243f = c0663o0M2346v.m2353g(AbstractC18824j.f54877t3);
        this.f2244g = c0663o0M2346v.m2362p(AbstractC18824j.f54872s3);
        CharSequence charSequenceM2362p = c0663o0M2346v.m2362p(AbstractC18824j.f54698K3);
        if (!TextUtils.isEmpty(charSequenceM2362p)) {
            setTitle(charSequenceM2362p);
        }
        CharSequence charSequenceM2362p2 = c0663o0M2346v.m2362p(AbstractC18824j.f54683H3);
        if (!TextUtils.isEmpty(charSequenceM2362p2)) {
            setSubtitle(charSequenceM2362p2);
        }
        this.f2247j = getContext();
        setPopupTheme(c0663o0M2346v.m2360n(AbstractC18824j.f54678G3, 0));
        Drawable drawableM2353g = c0663o0M2346v.m2353g(AbstractC18824j.f54673F3);
        if (drawableM2353g != null) {
            setNavigationIcon(drawableM2353g);
        }
        CharSequence charSequenceM2362p3 = c0663o0M2346v.m2362p(AbstractC18824j.f54668E3);
        if (!TextUtils.isEmpty(charSequenceM2362p3)) {
            setNavigationContentDescription(charSequenceM2362p3);
        }
        Drawable drawableM2353g2 = c0663o0M2346v.m2353g(AbstractC18824j.f54648A3);
        if (drawableM2353g2 != null) {
            setLogo(drawableM2353g2);
        }
        CharSequence charSequenceM2362p4 = c0663o0M2346v.m2362p(AbstractC18824j.f54653B3);
        if (!TextUtils.isEmpty(charSequenceM2362p4)) {
            setLogoDescription(charSequenceM2362p4);
        }
        if (c0663o0M2346v.m2365s(AbstractC18824j.f54738S3)) {
            setTitleTextColor(c0663o0M2346v.m2349c(AbstractC18824j.f54738S3));
        }
        if (c0663o0M2346v.m2365s(AbstractC18824j.f54693J3)) {
            setSubtitleTextColor(c0663o0M2346v.m2349c(AbstractC18824j.f54693J3));
        }
        if (c0663o0M2346v.m2365s(AbstractC18824j.f54663D3)) {
            mo2130x(c0663o0M2346v.m2360n(AbstractC18824j.f54663D3, 0));
        }
        c0663o0M2346v.m2367x();
    }

    public void setCollapseContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m2113g();
        }
        ImageButton imageButton = this.f2245h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            m2113g();
            this.f2245h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f2245h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f2243f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m2115i();
            if (!m2132z(this.f2242e)) {
                m2109c(this.f2242e, true);
            }
        } else {
            ImageView imageView = this.f2242e;
            if (imageView != null && m2132z(imageView)) {
                removeView(this.f2242e);
                this.f2222E.remove(this.f2242e);
            }
        }
        ImageView imageView2 = this.f2242e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m2115i();
        }
        ImageView imageView = this.f2242e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m2118l();
        }
        ImageButton imageButton = this.f2241d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            AbstractC0673t0.m2476a(this.f2241d, charSequence);
        }
    }

    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            m2118l();
            if (!m2132z(this.f2241d)) {
                m2109c(this.f2241d, true);
            }
        } else {
            ImageButton imageButton = this.f2241d;
            if (imageButton != null && m2132z(imageButton)) {
                removeView(this.f2241d);
                this.f2222E.remove(this.f2241d);
            }
        }
        ImageButton imageButton2 = this.f2241d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f2240c;
            if (textView != null && m2132z(textView)) {
                removeView(this.f2240c);
                this.f2222E.remove(this.f2240c);
            }
        } else {
            if (this.f2240c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f2240c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f2240c.setEllipsize(TextUtils.TruncateAt.END);
                int i11 = this.f2250m;
                if (i11 != 0) {
                    this.f2240c.setTextAppearance(context, i11);
                }
                ColorStateList colorStateList = this.f2218A;
                if (colorStateList != null) {
                    this.f2240c.setTextColor(colorStateList);
                }
            }
            if (!m2132z(this.f2240c)) {
                m2109c(this.f2240c, true);
            }
        }
        TextView textView2 = this.f2240c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f2262y = charSequence;
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f2218A = colorStateList;
        TextView textView = this.f2240c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f2239b;
            if (textView != null && m2132z(textView)) {
                removeView(this.f2239b);
                this.f2222E.remove(this.f2239b);
            }
        } else {
            if (this.f2239b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f2239b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f2239b.setEllipsize(TextUtils.TruncateAt.END);
                int i11 = this.f2249l;
                if (i11 != 0) {
                    this.f2239b.setTextAppearance(context, i11);
                }
                ColorStateList colorStateList = this.f2263z;
                if (colorStateList != null) {
                    this.f2239b.setTextColor(colorStateList);
                }
            }
            if (!m2132z(this.f2239b)) {
                m2109c(this.f2239b, true);
            }
        }
        TextView textView2 = this.f2239b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f2261x = charSequence;
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f2263z = colorStateList;
        TextView textView = this.f2239b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* loaded from: classes3.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0624a();

        /* renamed from: c */
        public int f2264c;

        /* renamed from: d */
        public boolean f2265d;

        /* renamed from: androidx.appcompat.widget.Toolbar$SavedState$a */
        public class C0624a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2264c = parcel.readInt();
            this.f2265d = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f2264c);
            parcel.writeInt(this.f2265d ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
