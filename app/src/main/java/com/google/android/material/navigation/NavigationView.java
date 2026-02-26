package com.google.android.material.navigation;

import a20.C0072c;
import a20.C0077h;
import a20.InterfaceC0071b;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.C0547f;
import androidx.appcompat.widget.C0663o0;
import androidx.core.content.ContextCompat;
import androidx.core.view.AbstractC1676f;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.view.BackEventCompat;
import com.google.android.material.internal.AbstractC10941c;
import com.google.android.material.internal.AbstractC10948f0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.internal.C10958p;
import com.google.android.material.internal.C10959q;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.p125uc.webview.export.extension.UCCore;
import d20.AbstractC13952c;
import e20.AbstractC14121b;
import g20.AbstractC14700i;
import g20.AbstractC14706o;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p10.AbstractC20008a;
import p315j$.util.Objects;
import p378l0.AbstractC18815a;
import p404m0.AbstractC19008a;
import p503q0.C20337g;
import v10.AbstractC22329c;

/* loaded from: classes5.dex */
public class NavigationView extends ScrimInsetsFrameLayout implements InterfaceC0071b {

    /* renamed from: u */
    public static final int[] f33850u = {R.attr.state_checked};

    /* renamed from: v */
    public static final int[] f33851v = {-16842910};

    /* renamed from: w */
    public static final int f33852w = AbstractC17644l.f51237n;

    /* renamed from: h */
    public final C10958p f33853h;

    /* renamed from: i */
    public final C10959q f33854i;

    /* renamed from: j */
    public final int f33855j;

    /* renamed from: k */
    public final int[] f33856k;

    /* renamed from: l */
    public MenuInflater f33857l;

    /* renamed from: m */
    public ViewTreeObserver.OnGlobalLayoutListener f33858m;

    /* renamed from: n */
    public boolean f33859n;

    /* renamed from: o */
    public boolean f33860o;

    /* renamed from: p */
    public int f33861p;

    /* renamed from: q */
    public final AbstractC14706o f33862q;

    /* renamed from: r */
    public final C0077h f33863r;

    /* renamed from: s */
    public final C0072c f33864s;

    /* renamed from: t */
    public final DrawerLayout.InterfaceC1946e f33865t;

    /* renamed from: com.google.android.material.navigation.NavigationView$a */
    public class C10975a extends DrawerLayout.AbstractC1948g {
        public C10975a() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC1946e
        /* renamed from: a */
        public void mo9151a(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                final C0072c c0072c = navigationView.f33864s;
                Objects.requireNonNull(c0072c);
                view.post(new Runnable() { // from class: com.google.android.material.navigation.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        c0072c.m176e();
                    }
                });
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC1946e
        /* renamed from: b */
        public void mo9152b(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                navigationView.f33864s.m177f();
            }
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$b */
    public class C10976b implements C0545d.a {
        public C10976b() {
        }

        @Override // androidx.appcompat.view.menu.C0545d.a
        /* renamed from: a */
        public boolean mo1432a(C0545d c0545d, MenuItem menuItem) {
            NavigationView.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0545d.a
        /* renamed from: b */
        public void mo1435b(C0545d c0545d) {
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$c */
    public class ViewTreeObserverOnGlobalLayoutListenerC10977c implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC10977c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.f33856k);
            boolean z11 = true;
            boolean z12 = NavigationView.this.f33856k[1] == 0;
            NavigationView.this.f33854i.m39160D(z12);
            NavigationView navigationView2 = NavigationView.this;
            navigationView2.setDrawTopInsetForeground(z12 && navigationView2.m39268q());
            NavigationView.this.setDrawLeftInsetForeground(NavigationView.this.f33856k[0] == 0 || NavigationView.this.f33856k[0] + NavigationView.this.getWidth() == 0);
            Activity activityM39104a = AbstractC10941c.m39104a(NavigationView.this.getContext());
            if (activityM39104a != null) {
                Rect rectM39134a = AbstractC10948f0.m39134a(activityM39104a);
                boolean z13 = rectM39134a.height() - NavigationView.this.getHeight() == NavigationView.this.f33856k[1];
                boolean z14 = Color.alpha(activityM39104a.getWindow().getNavigationBarColor()) != 0;
                NavigationView navigationView3 = NavigationView.this;
                navigationView3.setDrawBottomInsetForeground(z13 && z14 && navigationView3.m39267p());
                if (rectM39134a.width() != NavigationView.this.f33856k[0] && rectM39134a.width() - NavigationView.this.getWidth() != NavigationView.this.f33856k[0]) {
                    z11 = false;
                }
                NavigationView.this.setDrawRightInsetForeground(z11);
            }
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$d */
    public interface InterfaceC10978d {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12;
        int i13;
        int i14 = f33852w;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i14), attributeSet, i11);
        C10959q c10959q = new C10959q();
        this.f33854i = c10959q;
        this.f33856k = new int[2];
        this.f33859n = true;
        this.f33860o = true;
        this.f33861p = 0;
        this.f33862q = AbstractC14706o.m51803a(this);
        this.f33863r = new C0077h(this);
        this.f33864s = new C0072c(this);
        this.f33865t = new C10975a();
        Context context2 = getContext();
        C10958p c10958p = new C10958p(context2);
        this.f33853h = c10958p;
        C0663o0 c0663o0M39243j = AbstractC10968z.m39243j(context2, attributeSet, AbstractC17645m.f51854r7, i11, i14, new int[0]);
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51868s7)) {
            ViewCompat.m7206F0(this, c0663o0M39243j.m2353g(AbstractC17645m.f51868s7));
        }
        this.f33861p = c0663o0M39243j.m2352f(AbstractC17645m.f51952y7, 0);
        Drawable background = getBackground();
        ColorStateList colorStateListM71222g = AbstractC22329c.m71222g(background);
        if (background == null || colorStateListM71222g != null) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(C11020a.m39497e(context2, attributeSet, i11, i14).m39541m());
            if (colorStateListM71222g != null) {
                materialShapeDrawable.setFillColor(colorStateListM71222g);
            }
            materialShapeDrawable.m39485v(context2);
            ViewCompat.m7206F0(this, materialShapeDrawable);
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51966z7)) {
            setElevation(c0663o0M39243j.m2352f(AbstractC17645m.f51966z7, 0));
        }
        setFitsSystemWindows(c0663o0M39243j.m2347a(AbstractC17645m.f51882t7, false));
        this.f33855j = c0663o0M39243j.m2352f(AbstractC17645m.f51896u7, 0);
        ColorStateList colorStateListM2349c = c0663o0M39243j.m2365s(AbstractC17645m.f51538U7) ? c0663o0M39243j.m2349c(AbstractC17645m.f51538U7) : null;
        int iM2360n = c0663o0M39243j.m2365s(AbstractC17645m.f51577X7) ? c0663o0M39243j.m2360n(AbstractC17645m.f51577X7, 0) : 0;
        if (iM2360n == 0 && colorStateListM2349c == null) {
            colorStateListM2349c = m39261j(R.attr.textColorSecondary);
        }
        ColorStateList colorStateListM2349c2 = c0663o0M39243j.m2365s(AbstractC17645m.f51328F7) ? c0663o0M39243j.m2349c(AbstractC17645m.f51328F7) : m39261j(R.attr.textColorSecondary);
        int iM2360n2 = c0663o0M39243j.m2365s(AbstractC17645m.f51468P7) ? c0663o0M39243j.m2360n(AbstractC17645m.f51468P7, 0) : 0;
        boolean zM2347a = c0663o0M39243j.m2347a(AbstractC17645m.f51482Q7, true);
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51314E7)) {
            setItemIconSize(c0663o0M39243j.m2352f(AbstractC17645m.f51314E7, 0));
        }
        ColorStateList colorStateListM2349c3 = c0663o0M39243j.m2365s(AbstractC17645m.f51496R7) ? c0663o0M39243j.m2349c(AbstractC17645m.f51496R7) : null;
        if (iM2360n2 == 0 && colorStateListM2349c3 == null) {
            colorStateListM2349c3 = m39261j(R.attr.textColorPrimary);
        }
        Drawable drawableM2353g = c0663o0M39243j.m2353g(AbstractC17645m.f51272B7);
        if (drawableM2353g == null && m39264m(c0663o0M39243j)) {
            drawableM2353g = m39262k(c0663o0M39243j);
            ColorStateList colorStateListM49398b = AbstractC13952c.m49398b(context2, c0663o0M39243j, AbstractC17645m.f51356H7);
            if (colorStateListM49398b != null) {
                c10959q.m39166J(new RippleDrawable(AbstractC14121b.m49897e(colorStateListM49398b), null, m39263l(c0663o0M39243j, null)));
            }
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51286C7)) {
            i12 = 0;
            setItemHorizontalPadding(c0663o0M39243j.m2352f(AbstractC17645m.f51286C7, 0));
        } else {
            i12 = 0;
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51510S7)) {
            setItemVerticalPadding(c0663o0M39243j.m2352f(AbstractC17645m.f51510S7, i12));
        }
        setDividerInsetStart(c0663o0M39243j.m2352f(AbstractC17645m.f51938x7, i12));
        setDividerInsetEnd(c0663o0M39243j.m2352f(AbstractC17645m.f51924w7, i12));
        setSubheaderInsetStart(c0663o0M39243j.m2352f(AbstractC17645m.f51564W7, i12));
        setSubheaderInsetEnd(c0663o0M39243j.m2352f(AbstractC17645m.f51551V7, i12));
        setTopInsetScrimEnabled(c0663o0M39243j.m2347a(AbstractC17645m.f51590Y7, this.f33859n));
        setBottomInsetScrimEnabled(c0663o0M39243j.m2347a(AbstractC17645m.f51910v7, this.f33860o));
        int iM2352f = c0663o0M39243j.m2352f(AbstractC17645m.f51300D7, i12);
        setItemMaxLines(c0663o0M39243j.m2357k(AbstractC17645m.f51342G7, 1));
        c10958p.mo1721W(new C10976b());
        c10959q.m39164H(1);
        c10959q.mo1679l(context2, c10958p);
        if (iM2360n != 0) {
            c10959q.m39180X(iM2360n);
        }
        c10959q.m39177U(colorStateListM2349c);
        c10959q.m39170N(colorStateListM2349c2);
        c10959q.m39176T(getOverScrollMode());
        if (iM2360n2 != 0) {
            c10959q.m39172P(iM2360n2);
        }
        c10959q.m39173Q(zM2347a);
        c10959q.m39174R(colorStateListM2349c3);
        c10959q.m39165I(drawableM2353g);
        c10959q.m39168L(iM2352f);
        c10958p.m1727b(c10959q);
        addView((View) c10959q.m39196y(this));
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51524T7)) {
            i13 = 0;
            m39266o(c0663o0M39243j.m2360n(AbstractC17645m.f51524T7, 0));
        } else {
            i13 = 0;
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51258A7)) {
            m39265n(c0663o0M39243j.m2360n(AbstractC17645m.f51258A7, i13));
        }
        c0663o0M39243j.m2367x();
        m39271t();
    }

    private MenuInflater getMenuInflater() {
        if (this.f33857l == null) {
            this.f33857l = new C20337g(getContext());
        }
        return this.f33857l;
    }

    /* renamed from: j */
    private ColorStateList m39261j(int i11) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i11, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListM60965a = AbstractC19008a.m60965a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(AbstractC18815a.f54481v, typedValue, true)) {
            return null;
        }
        int i12 = typedValue.data;
        int defaultColor = colorStateListM60965a.getDefaultColor();
        int[] iArr = f33851v;
        return new ColorStateList(new int[][]{iArr, f33850u, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateListM60965a.getColorForState(iArr, defaultColor), i12, defaultColor});
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: a */
    public void mo168a() {
        m39270s();
        this.f33863r.m205f();
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: b */
    public void mo169b(BackEventCompat backEventCompat) {
        m39270s();
        this.f33863r.m209j(backEventCompat);
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: c */
    public void mo170c(BackEventCompat backEventCompat) {
        this.f33863r.m211l(backEventCompat, ((DrawerLayout.C1947f) m39270s().second).f6960a);
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: d */
    public void mo171d() {
        Pair pairM39270s = m39270s();
        DrawerLayout drawerLayout = (DrawerLayout) pairM39270s.first;
        BackEventCompat backEventCompatM165c = this.f33863r.m165c();
        if (backEventCompatM165c == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.m9126d(this);
            return;
        }
        this.f33863r.m207h(backEventCompatM165c, ((DrawerLayout.C1947f) pairM39270s.second).f6960a, AbstractC10980b.m39276b(drawerLayout, this), AbstractC10980b.m39277c(drawerLayout));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f33862q.m51807e(canvas, new AbstractC20008a.a() { // from class: com.google.android.material.navigation.f
            @Override // p10.AbstractC20008a.a
            /* renamed from: a */
            public final void mo39304a(Canvas canvas2) {
                super/*android.widget.FrameLayout*/.dispatchDraw(canvas2);
            }
        });
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    /* renamed from: e */
    public void mo38967e(WindowInsetsCompat windowInsetsCompat) {
        this.f33854i.m39184m(windowInsetsCompat);
    }

    @VisibleForTesting
    public C0077h getBackHelper() {
        return this.f33863r;
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.f33854i.m39185n();
    }

    @Px
    public int getDividerInsetEnd() {
        return this.f33854i.m39186o();
    }

    @Px
    public int getDividerInsetStart() {
        return this.f33854i.m39187p();
    }

    public int getHeaderCount() {
        return this.f33854i.m39188q();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f33854i.m39189r();
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.f33854i.m39190s();
    }

    @Dimension
    public int getItemIconPadding() {
        return this.f33854i.m39191t();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f33854i.m39194w();
    }

    public int getItemMaxLines() {
        return this.f33854i.m39192u();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f33854i.m39193v();
    }

    @Px
    public int getItemVerticalPadding() {
        return this.f33854i.m39195x();
    }

    @NonNull
    public Menu getMenu() {
        return this.f33853h;
    }

    @Px
    public int getSubheaderInsetEnd() {
        return this.f33854i.m39197z();
    }

    @Px
    public int getSubheaderInsetStart() {
        return this.f33854i.m39157A();
    }

    /* renamed from: k */
    public final Drawable m39262k(C0663o0 c0663o0) {
        return m39263l(c0663o0, AbstractC13952c.m49398b(getContext(), c0663o0, AbstractC17645m.f51398K7));
    }

    /* renamed from: l */
    public final Drawable m39263l(C0663o0 c0663o0, ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(C11020a.m39494b(getContext(), c0663o0.m2360n(AbstractC17645m.f51370I7, 0), c0663o0.m2360n(AbstractC17645m.f51384J7, 0)).m39541m());
        materialShapeDrawable.setFillColor(colorStateList);
        return new InsetDrawable((Drawable) materialShapeDrawable, c0663o0.m2352f(AbstractC17645m.f51440N7, 0), c0663o0.m2352f(AbstractC17645m.f51454O7, 0), c0663o0.m2352f(AbstractC17645m.f51426M7, 0), c0663o0.m2352f(AbstractC17645m.f51412L7, 0));
    }

    /* renamed from: m */
    public final boolean m39264m(C0663o0 c0663o0) {
        return c0663o0.m2365s(AbstractC17645m.f51370I7) || c0663o0.m2365s(AbstractC17645m.f51384J7);
    }

    /* renamed from: n */
    public View m39265n(int i11) {
        return this.f33854i.m39159C(i11);
    }

    /* renamed from: o */
    public void m39266o(int i11) {
        this.f33854i.m39181Y(true);
        getMenuInflater().inflate(i11, this.f33853h);
        this.f33854i.m39181Y(false);
        this.f33854i.mo1654i(false);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC14700i.m51800e(this);
        ViewParent parent = getParent();
        if ((parent instanceof DrawerLayout) && this.f33864s.m173b()) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            drawerLayout.m9113I(this.f33865t);
            drawerLayout.m9123a(this.f33865t);
            if (drawerLayout.m9105A(this)) {
                this.f33864s.m176e();
            }
        }
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f33858m);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            ((DrawerLayout) parent).m9113I(this.f33865t);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        if (mode == Integer.MIN_VALUE) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i11), this.f33855j), UCCore.VERIFY_POLICY_QUICK);
        } else if (mode == 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(this.f33855j, UCCore.VERIFY_POLICY_QUICK);
        }
        super.onMeasure(i11, i12);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        this.f33853h.m1718T(savedState.f33866c);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f33866c = bundle;
        this.f33853h.m1720V(bundle);
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        m39269r(i11, i12);
    }

    /* renamed from: p */
    public boolean m39267p() {
        return this.f33860o;
    }

    /* renamed from: q */
    public boolean m39268q() {
        return this.f33859n;
    }

    /* renamed from: r */
    public final void m39269r(int i11, int i12) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof DrawerLayout.C1947f) && this.f33861p > 0 && (getBackground() instanceof MaterialShapeDrawable)) {
            boolean z11 = AbstractC1676f.m7584b(((DrawerLayout.C1947f) getLayoutParams()).f6960a, ViewCompat.m7209H(this)) == 3;
            MaterialShapeDrawable materialShapeDrawable = (MaterialShapeDrawable) getBackground();
            C11020a.b bVarM39542o = materialShapeDrawable.getShapeAppearanceModel().m39514v().m39542o(this.f33861p);
            if (z11) {
                bVarM39542o.m39535E(0.0f);
                bVarM39542o.m39549v(0.0f);
            } else {
                bVarM39542o.m39539I(0.0f);
                bVarM39542o.m39553z(0.0f);
            }
            C11020a c11020aM39541m = bVarM39542o.m39541m();
            materialShapeDrawable.setShapeAppearanceModel(c11020aM39541m);
            this.f33862q.m51809g(this, c11020aM39541m);
            this.f33862q.m51808f(this, new RectF(0.0f, 0.0f, i11, i12));
            this.f33862q.m51811i(this, true);
        }
    }

    /* renamed from: s */
    public final Pair m39270s() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof DrawerLayout.C1947f)) {
            return new Pair((DrawerLayout) parent, (DrawerLayout.C1947f) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    public void setBottomInsetScrimEnabled(boolean z11) {
        this.f33860o = z11;
    }

    public void setCheckedItem(@IdRes int i11) {
        MenuItem menuItemFindItem = this.f33853h.findItem(i11);
        if (menuItemFindItem != null) {
            this.f33854i.m39161E((C0547f) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(@Px int i11) {
        this.f33854i.m39162F(i11);
    }

    public void setDividerInsetStart(@Px int i11) {
        this.f33854i.m39163G(i11);
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        AbstractC14700i.m51799d(this, f11);
    }

    @RestrictTo
    @VisibleForTesting
    public void setForceCompatClippingEnabled(boolean z11) {
        this.f33862q.m51810h(this, z11);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f33854i.m39165I(drawable);
    }

    public void setItemBackgroundResource(@DrawableRes int i11) {
        setItemBackground(ContextCompat.m6903g(getContext(), i11));
    }

    public void setItemHorizontalPadding(@Dimension int i11) {
        this.f33854i.m39167K(i11);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i11) {
        this.f33854i.m39167K(getResources().getDimensionPixelSize(i11));
    }

    public void setItemIconPadding(@Dimension int i11) {
        this.f33854i.m39168L(i11);
    }

    public void setItemIconPaddingResource(int i11) {
        this.f33854i.m39168L(getResources().getDimensionPixelSize(i11));
    }

    public void setItemIconSize(@Dimension int i11) {
        this.f33854i.m39169M(i11);
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f33854i.m39170N(colorStateList);
    }

    public void setItemMaxLines(int i11) {
        this.f33854i.m39171O(i11);
    }

    public void setItemTextAppearance(@StyleRes int i11) {
        this.f33854i.m39172P(i11);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z11) {
        this.f33854i.m39173Q(z11);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f33854i.m39174R(colorStateList);
    }

    public void setItemVerticalPadding(@Px int i11) {
        this.f33854i.m39175S(i11);
    }

    public void setItemVerticalPaddingResource(@DimenRes int i11) {
        this.f33854i.m39175S(getResources().getDimensionPixelSize(i11));
    }

    public void setNavigationItemSelectedListener(@Nullable InterfaceC10978d interfaceC10978d) {
    }

    @Override // android.view.View
    public void setOverScrollMode(int i11) {
        super.setOverScrollMode(i11);
        C10959q c10959q = this.f33854i;
        if (c10959q != null) {
            c10959q.m39176T(i11);
        }
    }

    public void setSubheaderInsetEnd(@Px int i11) {
        this.f33854i.m39178V(i11);
    }

    public void setSubheaderInsetStart(@Px int i11) {
        this.f33854i.m39179W(i11);
    }

    public void setTopInsetScrimEnabled(boolean z11) {
        this.f33859n = z11;
    }

    /* renamed from: t */
    public final void m39271t() {
        this.f33858m = new ViewTreeObserverOnGlobalLayoutListenerC10977c();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f33858m);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10974a();

        /* renamed from: c */
        public Bundle f33866c;

        /* renamed from: com.google.android.material.navigation.NavigationView$SavedState$a */
        public class C10974a implements Parcelable.ClassLoaderCreator {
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
            this.f33866c = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeBundle(this.f33866c);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f33853h.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f33854i.m39161E((C0547f) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
