package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.C0663o0;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.navigation.AbstractC10983e;
import com.google.android.material.navigation.NavigationBarView;
import com.p125uc.webview.export.extension.UCCore;
import k10.AbstractC17635c;
import k10.AbstractC17636d;
import k10.AbstractC17637e;
import k10.AbstractC17644l;
import k10.AbstractC17645m;

/* loaded from: classes.dex */
public class BottomNavigationView extends NavigationBarView {
    private static final int MAX_ITEM_COUNT = 5;

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$a */
    public class C10811a implements AbstractC10946e0.d {
        public C10811a() {
        }

        @Override // com.google.android.material.internal.AbstractC10946e0.d
        /* renamed from: a */
        public WindowInsetsCompat mo38119a(View view, WindowInsetsCompat windowInsetsCompat, AbstractC10946e0.e eVar) {
            eVar.f33753d += windowInsetsCompat.m7463i();
            boolean z11 = ViewCompat.m7209H(view) == 1;
            int iM7464j = windowInsetsCompat.m7464j();
            int iM7465k = windowInsetsCompat.m7465k();
            eVar.f33750a += z11 ? iM7465k : iM7464j;
            int i11 = eVar.f33752c;
            if (!z11) {
                iM7464j = iM7465k;
            }
            eVar.f33752c = i11 + iM7464j;
            eVar.m39133a(view);
            return windowInsetsCompat;
        }
    }

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$b */
    /* loaded from: classes5.dex */
    public interface InterfaceC10812b extends NavigationBarView.InterfaceC10972b {
    }

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$c */
    public interface InterfaceC10813c extends NavigationBarView.InterfaceC10973c {
    }

    public BottomNavigationView(@NonNull Context context) {
        this(context, null);
    }

    private void addCompatibilityTopDivider(@NonNull Context context) {
        View view = new View(context);
        view.setBackgroundColor(ContextCompat.m6900d(context, AbstractC17636d.f50905a));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(AbstractC17637e.f50986g)));
        addView(view);
    }

    private void applyWindowInsets() {
        AbstractC10946e0.m39119f(this, new C10811a());
    }

    private int makeMinHeightSpec(int i11) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i11) == 1073741824 || suggestedMinimumHeight <= 0) {
            return i11;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i11), suggestedMinimumHeight + getPaddingTop() + getPaddingBottom()), UCCore.VERIFY_POLICY_QUICK);
    }

    private boolean shouldDrawCompatibilityTopDivider() {
        return false;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    @NonNull
    @RestrictTo
    public AbstractC10983e createNavigationBarMenuView(@NonNull Context context) {
        return new BottomNavigationMenuView(context);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 5;
    }

    public boolean isItemHorizontalTranslationEnabled() {
        return ((BottomNavigationMenuView) getMenuView()).isItemHorizontalTranslationEnabled();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, makeMinHeightSpec(i12));
    }

    public void setItemHorizontalTranslationEnabled(boolean z11) {
        BottomNavigationMenuView bottomNavigationMenuView = (BottomNavigationMenuView) getMenuView();
        if (bottomNavigationMenuView.isItemHorizontalTranslationEnabled() != z11) {
            bottomNavigationMenuView.setItemHorizontalTranslationEnabled(z11);
            getPresenter().mo1654i(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(@Nullable InterfaceC10812b interfaceC10812b) {
        setOnItemReselectedListener(interfaceC10812b);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(@Nullable InterfaceC10813c interfaceC10813c) {
        setOnItemSelectedListener(interfaceC10813c);
    }

    public BottomNavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50864d);
    }

    public BottomNavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, AbstractC17644l.f51233j);
    }

    public BottomNavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Context context2 = getContext();
        C0663o0 c0663o0M39243j = AbstractC10968z.m39243j(context2, attributeSet, AbstractC17645m.f51363I0, i11, i12, new int[0]);
        setItemHorizontalTranslationEnabled(c0663o0M39243j.m2347a(AbstractC17645m.f51405L0, true));
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51377J0)) {
            setMinimumHeight(c0663o0M39243j.m2352f(AbstractC17645m.f51377J0, 0));
        }
        if (c0663o0M39243j.m2347a(AbstractC17645m.f51391K0, true) && shouldDrawCompatibilityTopDivider()) {
            addCompatibilityTopDivider(context2);
        }
        c0663o0M39243j.m2367x();
        applyWindowInsets();
    }
}
