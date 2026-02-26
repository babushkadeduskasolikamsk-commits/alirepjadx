package com.google.android.material.navigationrail;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.appcompat.widget.C0663o0;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import b20.C3279b;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.navigation.NavigationBarView;
import com.p125uc.webview.export.extension.UCCore;
import d20.AbstractC13952c;
import k10.AbstractC17637e;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import l10.AbstractC18834a;
import p598s2.C21374c;

/* loaded from: classes5.dex */
public class NavigationRailView extends NavigationBarView {

    /* renamed from: a */
    public final int f33884a;

    /* renamed from: b */
    public View f33885b;

    /* renamed from: c */
    public Boolean f33886c;

    /* renamed from: d */
    public Boolean f33887d;

    /* renamed from: e */
    public Boolean f33888e;

    /* renamed from: com.google.android.material.navigationrail.NavigationRailView$a */
    public class C10986a implements AbstractC10946e0.d {
        public C10986a() {
        }

        @Override // com.google.android.material.internal.AbstractC10946e0.d
        /* renamed from: a */
        public WindowInsetsCompat mo38119a(View view, WindowInsetsCompat windowInsetsCompat, AbstractC10946e0.e eVar) {
            C21374c c21374cM7460f = windowInsetsCompat.m7460f(WindowInsetsCompat.Type.m7483g());
            NavigationRailView navigationRailView = NavigationRailView.this;
            if (navigationRailView.m39315k(navigationRailView.f33886c)) {
                eVar.f33751b += c21374cM7460f.f63317b;
            }
            NavigationRailView navigationRailView2 = NavigationRailView.this;
            if (navigationRailView2.m39315k(navigationRailView2.f33887d)) {
                eVar.f33753d += c21374cM7460f.f63319d;
            }
            NavigationRailView navigationRailView3 = NavigationRailView.this;
            if (navigationRailView3.m39315k(navigationRailView3.f33888e)) {
                eVar.f33750a += AbstractC10946e0.m39128o(view) ? c21374cM7460f.f63318c : c21374cM7460f.f63316a;
            }
            eVar.m39133a(view);
            return windowInsetsCompat;
        }
    }

    public NavigationRailView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, AbstractC17644l.f51217M);
    }

    private C3279b getNavigationRailMenuView() {
        return (C3279b) getMenuView();
    }

    public final void applyWindowInsets() {
        AbstractC10946e0.m39119f(this, new C10986a());
    }

    /* renamed from: e */
    public void m39309e(int i11) {
        m39310f(LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this, false));
    }

    /* renamed from: f */
    public void m39310f(View view) {
        m39314j();
        this.f33885b = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = this.f33884a;
        addView(view, 0, layoutParams);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C3279b createNavigationBarMenuView(Context context) {
        return new C3279b(context);
    }

    @Nullable
    public View getHeaderView() {
        return this.f33885b;
    }

    public int getItemMinimumHeight() {
        return ((C3279b) getMenuView()).getItemMinimumHeight();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 7;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    /* renamed from: h */
    public final boolean m39312h() {
        View view = this.f33885b;
        return (view == null || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: i */
    public final int m39313i(int i11) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i11) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i11;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i11), suggestedMinimumWidth + getPaddingLeft() + getPaddingRight()), UCCore.VERIFY_POLICY_QUICK);
    }

    /* renamed from: j */
    public void m39314j() {
        View view = this.f33885b;
        if (view != null) {
            removeView(view);
            this.f33885b = null;
        }
    }

    /* renamed from: k */
    public final boolean m39315k(Boolean bool) {
        return bool != null ? bool.booleanValue() : ViewCompat.m7203E(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        C3279b navigationRailMenuView = getNavigationRailMenuView();
        int i15 = 0;
        if (m39312h()) {
            int bottom = this.f33885b.getBottom() + this.f33884a;
            int top = navigationRailMenuView.getTop();
            if (top < bottom) {
                i15 = bottom - top;
            }
        } else if (navigationRailMenuView.m14916e()) {
            i15 = this.f33884a;
        }
        if (i15 > 0) {
            navigationRailMenuView.layout(navigationRailMenuView.getLeft(), navigationRailMenuView.getTop() + i15, navigationRailMenuView.getRight(), navigationRailMenuView.getBottom() + i15);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        int iM39313i = m39313i(i11);
        super.onMeasure(iM39313i, i12);
        if (m39312h()) {
            measureChild(getNavigationRailMenuView(), iM39313i, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - this.f33885b.getMeasuredHeight()) - this.f33884a, Integer.MIN_VALUE));
        }
    }

    public void setItemMinimumHeight(@Px int i11) {
        ((C3279b) getMenuView()).setItemMinimumHeight(i11);
    }

    public void setMenuGravity(int i11) {
        getNavigationRailMenuView().setMenuGravity(i11);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i11, int i12) throws Resources.NotFoundException {
        super(context, attributeSet, i11, i12);
        this.f33886c = null;
        this.f33887d = null;
        this.f33888e = null;
        this.f33884a = getResources().getDimensionPixelSize(AbstractC17637e.f50940J0);
        Context context2 = getContext();
        C0663o0 c0663o0M39243j = AbstractC10968z.m39243j(context2, attributeSet, AbstractC17645m.f51756k7, i11, i12, new int[0]);
        int iM2360n = c0663o0M39243j.m2360n(AbstractC17645m.f51770l7, 0);
        if (iM2360n != 0) {
            m39309e(iM2360n);
        }
        setMenuGravity(c0663o0M39243j.m2357k(AbstractC17645m.f51798n7, 49));
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51784m7)) {
            setItemMinimumHeight(c0663o0M39243j.m2352f(AbstractC17645m.f51784m7, -1));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51840q7)) {
            this.f33886c = Boolean.valueOf(c0663o0M39243j.m2347a(AbstractC17645m.f51840q7, false));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51812o7)) {
            this.f33887d = Boolean.valueOf(c0663o0M39243j.m2347a(AbstractC17645m.f51812o7, false));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51826p7)) {
            this.f33888e = Boolean.valueOf(c0663o0M39243j.m2347a(AbstractC17645m.f51826p7, false));
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(AbstractC17637e.f50939J);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(AbstractC17637e.f50937I);
        float fM60535b = AbstractC18834a.m60535b(0.0f, 1.0f, 0.3f, 1.0f, AbstractC13952c.m49402f(context2) - 1.0f);
        float fM60536c = AbstractC18834a.m60536c(getItemPaddingTop(), dimensionPixelOffset, fM60535b);
        float fM60536c2 = AbstractC18834a.m60536c(getItemPaddingBottom(), dimensionPixelOffset2, fM60535b);
        setItemPaddingTop(Math.round(fM60536c));
        setItemPaddingBottom(Math.round(fM60536c2));
        c0663o0M39243j.m2367x();
        applyWindowInsets();
    }
}
