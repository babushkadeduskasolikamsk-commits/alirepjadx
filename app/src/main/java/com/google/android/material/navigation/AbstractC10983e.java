package com.google.android.material.navigation;

import a20.AbstractC0078i;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.C0547f;
import androidx.appcompat.view.menu.InterfaceC0550i;
import androidx.core.util.C1613h;
import androidx.core.util.InterfaceC1611f;
import androidx.core.view.ViewCompat;
import androidx.transition.AbstractC2835e;
import androidx.transition.C2836f;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.C10966x;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.HashSet;
import k10.AbstractC17635c;
import k10.AbstractC17640h;
import l10.AbstractC18834a;
import p007a3.C0105y;
import p239g4.C14718b;
import p378l0.AbstractC18815a;
import p404m0.AbstractC19008a;

/* renamed from: com.google.android.material.navigation.e */
/* loaded from: classes.dex */
public abstract class AbstractC10983e extends ViewGroup implements InterfaceC0550i {
    private static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    private static final int[] DISABLED_STATE_SET = {-16842910};
    private static final int ITEM_POOL_SIZE = 5;
    private static final int NO_PADDING = -1;

    @NonNull
    private final SparseArray<BadgeDrawable> badgeDrawables;

    @Nullable
    private AbstractC10981c[] buttons;
    private ColorStateList itemActiveIndicatorColor;
    private boolean itemActiveIndicatorEnabled;
    private int itemActiveIndicatorHeight;
    private int itemActiveIndicatorLabelPadding;
    private int itemActiveIndicatorMarginHorizontal;
    private boolean itemActiveIndicatorResizeable;
    private C11020a itemActiveIndicatorShapeAppearance;
    private int itemActiveIndicatorWidth;
    private Drawable itemBackground;
    private int itemBackgroundRes;

    @Dimension
    private int itemIconSize;

    @Nullable
    private ColorStateList itemIconTint;
    private int itemPaddingBottom;
    private int itemPaddingTop;
    private final InterfaceC1611f itemPool;

    @Nullable
    private ColorStateList itemRippleColor;

    @StyleRes
    private int itemTextAppearanceActive;
    private boolean itemTextAppearanceActiveBoldEnabled;

    @StyleRes
    private int itemTextAppearanceInactive;

    @Nullable
    private final ColorStateList itemTextColorDefault;
    private ColorStateList itemTextColorFromUser;
    private int labelVisibilityMode;
    private C0545d menu;

    @NonNull
    private final View.OnClickListener onClickListener;

    @NonNull
    private final SparseArray<View.OnTouchListener> onTouchListeners;
    private NavigationBarPresenter presenter;
    private int selectedItemId;
    private int selectedItemPosition;

    @Nullable
    private final C2836f set;

    /* renamed from: com.google.android.material.navigation.e$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0547f itemData = ((AbstractC10981c) view).getItemData();
            if (AbstractC10983e.this.menu.m1714P(itemData, AbstractC10983e.this.presenter, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public AbstractC10983e(Context context) {
        super(context);
        this.itemPool = new C1613h(5);
        this.onTouchListeners = new SparseArray<>(5);
        this.selectedItemId = 0;
        this.selectedItemPosition = 0;
        this.badgeDrawables = new SparseArray<>(5);
        this.itemPaddingTop = -1;
        this.itemPaddingBottom = -1;
        this.itemActiveIndicatorLabelPadding = -1;
        this.itemActiveIndicatorResizeable = false;
        this.itemTextColorDefault = createDefaultColorStateList(R.attr.textColorSecondary);
        if (isInEditMode()) {
            this.set = null;
        } else {
            C14718b c14718b = new C14718b();
            this.set = c14718b;
            c14718b.m13377r0(0);
            c14718b.mo13297Y(AbstractC0078i.m217f(getContext(), AbstractC17635c.f50846O, getResources().getInteger(AbstractC17640h.f51115b)));
            c14718b.mo13300a0(AbstractC0078i.m218g(getContext(), AbstractC17635c.f50855X, AbstractC18834a.f54914b));
            c14718b.m13369j0(new C10966x());
        }
        this.onClickListener = new a();
        ViewCompat.m7220M0(this, 1);
    }

    private AbstractC10981c getNewItem() {
        AbstractC10981c abstractC10981c = (AbstractC10981c) this.itemPool.mo7160b();
        return abstractC10981c == null ? createNavigationBarItemView(getContext()) : abstractC10981c;
    }

    private void setBadgeIfNeeded(@NonNull AbstractC10981c abstractC10981c) {
        BadgeDrawable badgeDrawable;
        int id2 = abstractC10981c.getId();
        if (m39301b(id2) && (badgeDrawable = this.badgeDrawables.get(id2)) != null) {
            abstractC10981c.setBadge(badgeDrawable);
        }
    }

    /* renamed from: a */
    public final Drawable m39300a() {
        if (this.itemActiveIndicatorShapeAppearance == null || this.itemActiveIndicatorColor == null) {
            return null;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.itemActiveIndicatorShapeAppearance);
        materialShapeDrawable.setFillColor(this.itemActiveIndicatorColor);
        return materialShapeDrawable;
    }

    /* renamed from: b */
    public final boolean m39301b(int i11) {
        return i11 != -1;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void buildMenuView() {
        removeAllViews();
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                if (abstractC10981c != null) {
                    this.itemPool.mo7159a(abstractC10981c);
                    abstractC10981c.clear();
                }
            }
        }
        if (this.menu.size() == 0) {
            this.selectedItemId = 0;
            this.selectedItemPosition = 0;
            this.buttons = null;
            return;
        }
        m39302c();
        this.buttons = new AbstractC10981c[this.menu.size()];
        boolean zIsShifting = isShifting(this.labelVisibilityMode, this.menu.m1705G().size());
        for (int i11 = 0; i11 < this.menu.size(); i11++) {
            this.presenter.m39250m(true);
            this.menu.getItem(i11).setCheckable(true);
            this.presenter.m39250m(false);
            AbstractC10981c newItem = getNewItem();
            this.buttons[i11] = newItem;
            newItem.setIconTintList(this.itemIconTint);
            newItem.setIconSize(this.itemIconSize);
            newItem.setTextColor(this.itemTextColorDefault);
            newItem.setTextAppearanceInactive(this.itemTextAppearanceInactive);
            newItem.setTextAppearanceActive(this.itemTextAppearanceActive);
            newItem.setTextAppearanceActiveBoldEnabled(this.itemTextAppearanceActiveBoldEnabled);
            newItem.setTextColor(this.itemTextColorFromUser);
            int i12 = this.itemPaddingTop;
            if (i12 != -1) {
                newItem.setItemPaddingTop(i12);
            }
            int i13 = this.itemPaddingBottom;
            if (i13 != -1) {
                newItem.setItemPaddingBottom(i13);
            }
            int i14 = this.itemActiveIndicatorLabelPadding;
            if (i14 != -1) {
                newItem.setActiveIndicatorLabelPadding(i14);
            }
            newItem.setActiveIndicatorWidth(this.itemActiveIndicatorWidth);
            newItem.setActiveIndicatorHeight(this.itemActiveIndicatorHeight);
            newItem.setActiveIndicatorMarginHorizontal(this.itemActiveIndicatorMarginHorizontal);
            newItem.setActiveIndicatorDrawable(m39300a());
            newItem.setActiveIndicatorResizeable(this.itemActiveIndicatorResizeable);
            newItem.setActiveIndicatorEnabled(this.itemActiveIndicatorEnabled);
            Drawable drawable = this.itemBackground;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.itemBackgroundRes);
            }
            newItem.setItemRippleColor(this.itemRippleColor);
            newItem.setShifting(zIsShifting);
            newItem.setLabelVisibilityMode(this.labelVisibilityMode);
            C0547f c0547f = (C0547f) this.menu.getItem(i11);
            newItem.initialize(c0547f, 0);
            newItem.setItemPosition(i11);
            int itemId = c0547f.getItemId();
            newItem.setOnTouchListener(this.onTouchListeners.get(itemId));
            newItem.setOnClickListener(this.onClickListener);
            int i15 = this.selectedItemId;
            if (i15 != 0 && itemId == i15) {
                this.selectedItemPosition = i11;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.menu.size() - 1, this.selectedItemPosition);
        this.selectedItemPosition = iMin;
        this.menu.getItem(iMin).setChecked(true);
    }

    /* renamed from: c */
    public final void m39302c() {
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < this.menu.size(); i11++) {
            hashSet.add(Integer.valueOf(this.menu.getItem(i11).getItemId()));
        }
        for (int i12 = 0; i12 < this.badgeDrawables.size(); i12++) {
            int iKeyAt = this.badgeDrawables.keyAt(i12);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.badgeDrawables.delete(iKeyAt);
            }
        }
    }

    @Nullable
    public ColorStateList createDefaultColorStateList(int i11) {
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
        int[] iArr = DISABLED_STATE_SET;
        return new ColorStateList(new int[][]{iArr, CHECKED_STATE_SET, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListM60965a.getColorForState(iArr, defaultColor), i12, defaultColor});
    }

    public abstract AbstractC10981c createNavigationBarItemView(Context context);

    /* renamed from: d */
    public final void m39303d(int i11) {
        if (m39301b(i11)) {
            return;
        }
        throw new IllegalArgumentException(i11 + " is not a valid view id");
    }

    @Nullable
    public AbstractC10981c findItemView(int i11) {
        m39303d(i11);
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr == null) {
            return null;
        }
        for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
            if (abstractC10981c.getId() == i11) {
                return abstractC10981c;
            }
        }
        return null;
    }

    @Px
    public int getActiveIndicatorLabelPadding() {
        return this.itemActiveIndicatorLabelPadding;
    }

    @Nullable
    public BadgeDrawable getBadge(int i11) {
        return this.badgeDrawables.get(i11);
    }

    public SparseArray<BadgeDrawable> getBadgeDrawables() {
        return this.badgeDrawables;
    }

    @Nullable
    public ColorStateList getIconTintList() {
        return this.itemIconTint;
    }

    @Nullable
    public ColorStateList getItemActiveIndicatorColor() {
        return this.itemActiveIndicatorColor;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.itemActiveIndicatorEnabled;
    }

    @Px
    public int getItemActiveIndicatorHeight() {
        return this.itemActiveIndicatorHeight;
    }

    @Px
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.itemActiveIndicatorMarginHorizontal;
    }

    @Nullable
    public C11020a getItemActiveIndicatorShapeAppearance() {
        return this.itemActiveIndicatorShapeAppearance;
    }

    @Px
    public int getItemActiveIndicatorWidth() {
        return this.itemActiveIndicatorWidth;
    }

    @Nullable
    public Drawable getItemBackground() {
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        return (abstractC10981cArr == null || abstractC10981cArr.length <= 0) ? this.itemBackground : abstractC10981cArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.itemBackgroundRes;
    }

    @Dimension
    public int getItemIconSize() {
        return this.itemIconSize;
    }

    @Px
    public int getItemPaddingBottom() {
        return this.itemPaddingBottom;
    }

    @Px
    public int getItemPaddingTop() {
        return this.itemPaddingTop;
    }

    @Nullable
    public ColorStateList getItemRippleColor() {
        return this.itemRippleColor;
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.itemTextAppearanceActive;
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.itemTextAppearanceInactive;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.itemTextColorFromUser;
    }

    public int getLabelVisibilityMode() {
        return this.labelVisibilityMode;
    }

    @Nullable
    public C0545d getMenu() {
        return this.menu;
    }

    public BadgeDrawable getOrCreateBadge(int i11) {
        m39303d(i11);
        BadgeDrawable badgeDrawableM37862d = this.badgeDrawables.get(i11);
        if (badgeDrawableM37862d == null) {
            badgeDrawableM37862d = BadgeDrawable.m37862d(getContext());
            this.badgeDrawables.put(i11, badgeDrawableM37862d);
        }
        AbstractC10981c abstractC10981cFindItemView = findItemView(i11);
        if (abstractC10981cFindItemView != null) {
            abstractC10981cFindItemView.setBadge(badgeDrawableM37862d);
        }
        return badgeDrawableM37862d;
    }

    public int getSelectedItemId() {
        return this.selectedItemId;
    }

    public int getSelectedItemPosition() {
        return this.selectedItemPosition;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i
    public void initialize(@NonNull C0545d c0545d) {
        this.menu = c0545d;
    }

    public boolean isItemActiveIndicatorResizeable() {
        return this.itemActiveIndicatorResizeable;
    }

    public boolean isShifting(int i11, int i12) {
        return i11 == -1 ? i12 > 3 : i11 == 0;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C0105y.m252W0(accessibilityNodeInfo).m335q0(C0105y.f.m366b(1, this.menu.m1705G().size(), false, 1));
    }

    public void removeBadge(int i11) {
        m39303d(i11);
        AbstractC10981c abstractC10981cFindItemView = findItemView(i11);
        if (abstractC10981cFindItemView != null) {
            abstractC10981cFindItemView.removeBadge();
        }
        this.badgeDrawables.put(i11, null);
    }

    public void restoreBadgeDrawables(SparseArray<BadgeDrawable> sparseArray) {
        for (int i11 = 0; i11 < sparseArray.size(); i11++) {
            int iKeyAt = sparseArray.keyAt(i11);
            if (this.badgeDrawables.indexOfKey(iKeyAt) < 0) {
                this.badgeDrawables.append(iKeyAt, sparseArray.get(iKeyAt));
            }
        }
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                BadgeDrawable badgeDrawable = this.badgeDrawables.get(abstractC10981c.getId());
                if (badgeDrawable != null) {
                    abstractC10981c.setBadge(badgeDrawable);
                }
            }
        }
    }

    public void setActiveIndicatorLabelPadding(@Px int i11) {
        this.itemActiveIndicatorLabelPadding = i11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setActiveIndicatorLabelPadding(i11);
            }
        }
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        this.itemIconTint = colorStateList;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(@Nullable ColorStateList colorStateList) {
        this.itemActiveIndicatorColor = colorStateList;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setActiveIndicatorDrawable(m39300a());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z11) {
        this.itemActiveIndicatorEnabled = z11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setActiveIndicatorEnabled(z11);
            }
        }
    }

    public void setItemActiveIndicatorHeight(@Px int i11) {
        this.itemActiveIndicatorHeight = i11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setActiveIndicatorHeight(i11);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(@Px int i11) {
        this.itemActiveIndicatorMarginHorizontal = i11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setActiveIndicatorMarginHorizontal(i11);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z11) {
        this.itemActiveIndicatorResizeable = z11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setActiveIndicatorResizeable(z11);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(@Nullable C11020a c11020a) {
        this.itemActiveIndicatorShapeAppearance = c11020a;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setActiveIndicatorDrawable(m39300a());
            }
        }
    }

    public void setItemActiveIndicatorWidth(@Px int i11) {
        this.itemActiveIndicatorWidth = i11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setActiveIndicatorWidth(i11);
            }
        }
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.itemBackground = drawable;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i11) {
        this.itemBackgroundRes = i11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setItemBackground(i11);
            }
        }
    }

    public void setItemIconSize(@Dimension int i11) {
        this.itemIconSize = i11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setIconSize(i11);
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setItemOnTouchListener(int i11, @Nullable View.OnTouchListener onTouchListener) {
        if (onTouchListener == null) {
            this.onTouchListeners.remove(i11);
        } else {
            this.onTouchListeners.put(i11, onTouchListener);
        }
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                if (abstractC10981c.getItemData().getItemId() == i11) {
                    abstractC10981c.setOnTouchListener(onTouchListener);
                }
            }
        }
    }

    public void setItemPaddingBottom(@Px int i11) {
        this.itemPaddingBottom = i11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setItemPaddingBottom(i11);
            }
        }
    }

    public void setItemPaddingTop(@Px int i11) {
        this.itemPaddingTop = i11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setItemPaddingTop(i11);
            }
        }
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.itemRippleColor = colorStateList;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(@StyleRes int i11) {
        this.itemTextAppearanceActive = i11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setTextAppearanceActive(i11);
                ColorStateList colorStateList = this.itemTextColorFromUser;
                if (colorStateList != null) {
                    abstractC10981c.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z11) {
        this.itemTextAppearanceActiveBoldEnabled = z11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setTextAppearanceActiveBoldEnabled(z11);
            }
        }
    }

    public void setItemTextAppearanceInactive(@StyleRes int i11) {
        this.itemTextAppearanceInactive = i11;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setTextAppearanceInactive(i11);
                ColorStateList colorStateList = this.itemTextColorFromUser;
                if (colorStateList != null) {
                    abstractC10981c.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.itemTextColorFromUser = colorStateList;
        AbstractC10981c[] abstractC10981cArr = this.buttons;
        if (abstractC10981cArr != null) {
            for (AbstractC10981c abstractC10981c : abstractC10981cArr) {
                abstractC10981c.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i11) {
        this.labelVisibilityMode = i11;
    }

    public void setPresenter(@NonNull NavigationBarPresenter navigationBarPresenter) {
        this.presenter = navigationBarPresenter;
    }

    public void tryRestoreSelectedItemId(int i11) {
        int size = this.menu.size();
        for (int i12 = 0; i12 < size; i12++) {
            MenuItem item = this.menu.getItem(i12);
            if (i11 == item.getItemId()) {
                this.selectedItemId = i11;
                this.selectedItemPosition = i12;
                item.setChecked(true);
                return;
            }
        }
    }

    public void updateMenuView() {
        C2836f c2836f;
        C0545d c0545d = this.menu;
        if (c0545d == null || this.buttons == null) {
            return;
        }
        int size = c0545d.size();
        if (size != this.buttons.length) {
            buildMenuView();
            return;
        }
        int i11 = this.selectedItemId;
        for (int i12 = 0; i12 < size; i12++) {
            MenuItem item = this.menu.getItem(i12);
            if (item.isChecked()) {
                this.selectedItemId = item.getItemId();
                this.selectedItemPosition = i12;
            }
        }
        if (i11 != this.selectedItemId && (c2836f = this.set) != null) {
            AbstractC2835e.m13362b(this, c2836f);
        }
        boolean zIsShifting = isShifting(this.labelVisibilityMode, this.menu.m1705G().size());
        for (int i13 = 0; i13 < size; i13++) {
            this.presenter.m39250m(true);
            this.buttons[i13].setLabelVisibilityMode(this.labelVisibilityMode);
            this.buttons[i13].setShifting(zIsShifting);
            this.buttons[i13].initialize((C0547f) this.menu.getItem(i13), 0);
            this.presenter.m39250m(false);
        }
    }
}
