package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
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
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.InterfaceC0550i;
import androidx.appcompat.widget.C0663o0;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import d20.AbstractC13952c;
import g20.AbstractC14700i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import k10.AbstractC17637e;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p503q0.C20337g;
import p613t2.AbstractC21672a;
import v10.AbstractC22329c;

/* loaded from: classes.dex */
public abstract class NavigationBarView extends FrameLayout {
    public static final int LABEL_VISIBILITY_AUTO = -1;
    public static final int LABEL_VISIBILITY_LABELED = 1;
    public static final int LABEL_VISIBILITY_SELECTED = 0;
    public static final int LABEL_VISIBILITY_UNLABELED = 2;
    private static final int MENU_PRESENTER_ID = 1;

    @NonNull
    private final C10982d menu;
    private MenuInflater menuInflater;

    @NonNull
    private final AbstractC10983e menuView;

    @NonNull
    private final NavigationBarPresenter presenter;
    private InterfaceC10972b reselectedListener;
    private InterfaceC10973c selectedListener;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes5.dex */
    public @interface LabelVisibility {
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10970a();

        /* renamed from: c */
        public Bundle f33848c;

        /* renamed from: com.google.android.material.navigation.NavigationBarView$SavedState$a */
        public class C10970a implements Parcelable.ClassLoaderCreator {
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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: b */
        public final void m39253b(Parcel parcel, ClassLoader classLoader) {
            this.f33848c = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeBundle(this.f33848c);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m39253b(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarView$a */
    public class C10971a implements C0545d.a {
        public C10971a() {
        }

        @Override // androidx.appcompat.view.menu.C0545d.a
        /* renamed from: a */
        public boolean mo1432a(C0545d c0545d, MenuItem menuItem) {
            if (NavigationBarView.this.reselectedListener == null || menuItem.getItemId() != NavigationBarView.this.getSelectedItemId()) {
                return (NavigationBarView.this.selectedListener == null || NavigationBarView.this.selectedListener.mo17742a(menuItem)) ? false : true;
            }
            NavigationBarView.this.reselectedListener.mo29328a(menuItem);
            return true;
        }

        @Override // androidx.appcompat.view.menu.C0545d.a
        /* renamed from: b */
        public void mo1435b(C0545d c0545d) {
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarView$b */
    /* loaded from: classes5.dex */
    public interface InterfaceC10972b {
        /* renamed from: a */
        void mo29328a(MenuItem menuItem);
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarView$c */
    public interface InterfaceC10973c {
        /* renamed from: a */
        boolean mo17742a(MenuItem menuItem);
    }

    public NavigationBarView(Context context, AttributeSet attributeSet, int i11, int i12) throws Resources.NotFoundException {
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        NavigationBarPresenter navigationBarPresenter = new NavigationBarPresenter();
        this.presenter = navigationBarPresenter;
        Context context2 = getContext();
        C0663o0 c0663o0M39243j = AbstractC10968z.m39243j(context2, attributeSet, AbstractC17645m.f51523T6, i11, i12, AbstractC17645m.f51700g7, AbstractC17645m.f51672e7);
        C10982d c10982d = new C10982d(context2, getClass(), getMaxItemCount());
        this.menu = c10982d;
        AbstractC10983e abstractC10983eCreateNavigationBarMenuView = createNavigationBarMenuView(context2);
        this.menuView = abstractC10983eCreateNavigationBarMenuView;
        navigationBarPresenter.m39249d(abstractC10983eCreateNavigationBarMenuView);
        navigationBarPresenter.m39248b(1);
        abstractC10983eCreateNavigationBarMenuView.setPresenter(navigationBarPresenter);
        c10982d.m1727b(navigationBarPresenter);
        navigationBarPresenter.mo1679l(getContext(), c10982d);
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51616a7)) {
            abstractC10983eCreateNavigationBarMenuView.setIconTintList(c0663o0M39243j.m2349c(AbstractC17645m.f51616a7));
        } else {
            abstractC10983eCreateNavigationBarMenuView.setIconTintList(abstractC10983eCreateNavigationBarMenuView.createDefaultColorStateList(R.attr.textColorSecondary));
        }
        setItemIconSize(c0663o0M39243j.m2352f(AbstractC17645m.f51602Z6, getResources().getDimensionPixelSize(AbstractC17637e.f50934G0)));
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51700g7)) {
            setItemTextAppearanceInactive(c0663o0M39243j.m2360n(AbstractC17645m.f51700g7, 0));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51672e7)) {
            setItemTextAppearanceActive(c0663o0M39243j.m2360n(AbstractC17645m.f51672e7, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(c0663o0M39243j.m2347a(AbstractC17645m.f51686f7, true));
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51714h7)) {
            setItemTextColor(c0663o0M39243j.m2349c(AbstractC17645m.f51714h7));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListM71222g = AbstractC22329c.m71222g(background);
        if (background == null || colorStateListM71222g != null) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(C11020a.m39497e(context2, attributeSet, i11, i12).m39541m());
            if (colorStateListM71222g != null) {
                materialShapeDrawable.setFillColor(colorStateListM71222g);
            }
            materialShapeDrawable.m39485v(context2);
            ViewCompat.m7206F0(this, materialShapeDrawable);
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51644c7)) {
            setItemPaddingTop(c0663o0M39243j.m2352f(AbstractC17645m.f51644c7, 0));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51630b7)) {
            setItemPaddingBottom(c0663o0M39243j.m2352f(AbstractC17645m.f51630b7, 0));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51537U6)) {
            setActiveIndicatorLabelPadding(c0663o0M39243j.m2352f(AbstractC17645m.f51537U6, 0));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51563W6)) {
            setElevation(c0663o0M39243j.m2352f(AbstractC17645m.f51563W6, 0));
        }
        AbstractC21672a.m69444o(getBackground().mutate(), AbstractC13952c.m49398b(context2, c0663o0M39243j, AbstractC17645m.f51550V6));
        setLabelVisibilityMode(c0663o0M39243j.m2358l(AbstractC17645m.f51728i7, -1));
        int iM2360n = c0663o0M39243j.m2360n(AbstractC17645m.f51589Y6, 0);
        if (iM2360n != 0) {
            abstractC10983eCreateNavigationBarMenuView.setItemBackgroundRes(iM2360n);
        } else {
            setItemRippleColor(AbstractC13952c.m49398b(context2, c0663o0M39243j, AbstractC17645m.f51658d7));
        }
        int iM2360n2 = c0663o0M39243j.m2360n(AbstractC17645m.f51576X6, 0);
        if (iM2360n2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iM2360n2, AbstractC17645m.f51439N6);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51467P6, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51453O6, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC17645m.f51495R6, 0));
            setItemActiveIndicatorColor(AbstractC13952c.m49397a(context2, typedArrayObtainStyledAttributes, AbstractC17645m.f51481Q6));
            setItemActiveIndicatorShapeAppearance(C11020a.m39494b(context2, typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51509S6, 0), 0).m39541m());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51742j7)) {
            inflateMenu(c0663o0M39243j.m2360n(AbstractC17645m.f51742j7, 0));
        }
        c0663o0M39243j.m2367x();
        addView(abstractC10983eCreateNavigationBarMenuView);
        c10982d.mo1721W(new C10971a());
    }

    private MenuInflater getMenuInflater() {
        if (this.menuInflater == null) {
            this.menuInflater = new C20337g(getContext());
        }
        return this.menuInflater;
    }

    public abstract AbstractC10983e createNavigationBarMenuView(Context context);

    @Px
    public int getActiveIndicatorLabelPadding() {
        return this.menuView.getActiveIndicatorLabelPadding();
    }

    @Nullable
    public BadgeDrawable getBadge(int i11) {
        return this.menuView.getBadge(i11);
    }

    @Nullable
    public ColorStateList getItemActiveIndicatorColor() {
        return this.menuView.getItemActiveIndicatorColor();
    }

    @Px
    public int getItemActiveIndicatorHeight() {
        return this.menuView.getItemActiveIndicatorHeight();
    }

    @Px
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.menuView.getItemActiveIndicatorMarginHorizontal();
    }

    @Nullable
    public C11020a getItemActiveIndicatorShapeAppearance() {
        return this.menuView.getItemActiveIndicatorShapeAppearance();
    }

    @Px
    public int getItemActiveIndicatorWidth() {
        return this.menuView.getItemActiveIndicatorWidth();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.menuView.getItemBackground();
    }

    @DrawableRes
    @Deprecated
    public int getItemBackgroundResource() {
        return this.menuView.getItemBackgroundRes();
    }

    @Dimension
    public int getItemIconSize() {
        return this.menuView.getItemIconSize();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.menuView.getIconTintList();
    }

    @Px
    public int getItemPaddingBottom() {
        return this.menuView.getItemPaddingBottom();
    }

    @Px
    public int getItemPaddingTop() {
        return this.menuView.getItemPaddingTop();
    }

    @Nullable
    public ColorStateList getItemRippleColor() {
        return this.menuView.getItemRippleColor();
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.menuView.getItemTextAppearanceActive();
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.menuView.getItemTextAppearanceInactive();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.menuView.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.menuView.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    @NonNull
    public Menu getMenu() {
        return this.menu;
    }

    @NonNull
    @RestrictTo
    public InterfaceC0550i getMenuView() {
        return this.menuView;
    }

    @NonNull
    public BadgeDrawable getOrCreateBadge(int i11) {
        return this.menuView.getOrCreateBadge(i11);
    }

    @NonNull
    @RestrictTo
    public NavigationBarPresenter getPresenter() {
        return this.presenter;
    }

    @IdRes
    public int getSelectedItemId() {
        return this.menuView.getSelectedItemId();
    }

    public void inflateMenu(int i11) {
        this.presenter.m39250m(true);
        getMenuInflater().inflate(i11, this.menu);
        this.presenter.m39250m(false);
        this.presenter.mo1654i(true);
    }

    public boolean isItemActiveIndicatorEnabled() {
        return this.menuView.getItemActiveIndicatorEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC14700i.m51800e(this);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@Nullable Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        this.menu.m1718T(savedState.f33848c);
    }

    @Override // android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f33848c = bundle;
        this.menu.m1720V(bundle);
        return savedState;
    }

    public void removeBadge(int i11) {
        this.menuView.removeBadge(i11);
    }

    public void setActiveIndicatorLabelPadding(@Px int i11) {
        this.menuView.setActiveIndicatorLabelPadding(i11);
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        AbstractC14700i.m51799d(this, f11);
    }

    public void setItemActiveIndicatorColor(@Nullable ColorStateList colorStateList) {
        this.menuView.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z11) {
        this.menuView.setItemActiveIndicatorEnabled(z11);
    }

    public void setItemActiveIndicatorHeight(@Px int i11) {
        this.menuView.setItemActiveIndicatorHeight(i11);
    }

    public void setItemActiveIndicatorMarginHorizontal(@Px int i11) {
        this.menuView.setItemActiveIndicatorMarginHorizontal(i11);
    }

    public void setItemActiveIndicatorShapeAppearance(@Nullable C11020a c11020a) {
        this.menuView.setItemActiveIndicatorShapeAppearance(c11020a);
    }

    public void setItemActiveIndicatorWidth(@Px int i11) {
        this.menuView.setItemActiveIndicatorWidth(i11);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.menuView.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(@DrawableRes int i11) {
        this.menuView.setItemBackgroundRes(i11);
    }

    public void setItemIconSize(@Dimension int i11) {
        this.menuView.setItemIconSize(i11);
    }

    public void setItemIconSizeRes(@DimenRes int i11) {
        setItemIconSize(getResources().getDimensionPixelSize(i11));
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.menuView.setIconTintList(colorStateList);
    }

    public void setItemOnTouchListener(int i11, @Nullable View.OnTouchListener onTouchListener) {
        this.menuView.setItemOnTouchListener(i11, onTouchListener);
    }

    public void setItemPaddingBottom(@Px int i11) {
        this.menuView.setItemPaddingBottom(i11);
    }

    public void setItemPaddingTop(@Px int i11) {
        this.menuView.setItemPaddingTop(i11);
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.menuView.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(@StyleRes int i11) {
        this.menuView.setItemTextAppearanceActive(i11);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z11) {
        this.menuView.setItemTextAppearanceActiveBoldEnabled(z11);
    }

    public void setItemTextAppearanceInactive(@StyleRes int i11) {
        this.menuView.setItemTextAppearanceInactive(i11);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.menuView.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i11) {
        if (this.menuView.getLabelVisibilityMode() != i11) {
            this.menuView.setLabelVisibilityMode(i11);
            this.presenter.mo1654i(false);
        }
    }

    public void setOnItemReselectedListener(@Nullable InterfaceC10972b interfaceC10972b) {
        this.reselectedListener = interfaceC10972b;
    }

    public void setOnItemSelectedListener(@Nullable InterfaceC10973c interfaceC10973c) {
        this.selectedListener = interfaceC10973c;
    }

    public void setSelectedItemId(@IdRes int i11) {
        MenuItem menuItemFindItem = this.menu.findItem(i11);
        if (menuItemFindItem == null || this.menu.m1714P(menuItemFindItem, this.presenter, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
