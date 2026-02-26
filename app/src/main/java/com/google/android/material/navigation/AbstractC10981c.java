package com.google.android.material.navigation;

import a20.AbstractC0078i;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.C0547f;
import androidx.appcompat.view.menu.InterfaceC0550i;
import androidx.appcompat.widget.AbstractC0673t0;
import androidx.core.content.ContextCompat;
import androidx.core.view.C1711y;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.badge.AbstractC10792a;
import com.google.android.material.badge.BadgeDrawable;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import d20.AbstractC13952c;
import e20.AbstractC14121b;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17638f;
import k10.AbstractC17639g;
import k10.AbstractC17640h;
import k10.AbstractC17643k;
import l10.AbstractC18834a;
import p007a3.C0105y;
import p613t2.AbstractC21672a;

/* renamed from: com.google.android.material.navigation.c */
/* loaded from: classes.dex */
public abstract class AbstractC10981c extends FrameLayout implements InterfaceC0550i.a {
    private static final d ACTIVE_INDICATOR_LABELED_TRANSFORM;
    private static final d ACTIVE_INDICATOR_UNLABELED_TRANSFORM;
    private static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    private static final int INVALID_ITEM_POSITION = -1;
    private ValueAnimator activeIndicatorAnimator;
    private int activeIndicatorDesiredHeight;
    private int activeIndicatorDesiredWidth;
    private boolean activeIndicatorEnabled;
    private int activeIndicatorLabelPadding;
    private int activeIndicatorMarginHorizontal;
    private float activeIndicatorProgress;
    private boolean activeIndicatorResizeable;
    private d activeIndicatorTransform;

    @Nullable
    private final View activeIndicatorView;

    @StyleRes
    private int activeTextAppearance;

    @Nullable
    private BadgeDrawable badgeDrawable;
    private final ImageView icon;

    @Nullable
    private final FrameLayout iconContainer;

    @Nullable
    private ColorStateList iconTint;
    private boolean initialized;
    private boolean isShifting;

    @Nullable
    Drawable itemBackground;

    @Nullable
    private C0547f itemData;
    private int itemPaddingBottom;
    private int itemPaddingTop;
    private int itemPosition;
    private ColorStateList itemRippleColor;
    private final ViewGroup labelGroup;
    private int labelVisibilityMode;
    private final TextView largeLabel;

    @Nullable
    private Drawable originalIconDrawable;
    private float scaleDownFactor;
    private float scaleUpFactor;
    private float shiftAmount;
    private final TextView smallLabel;

    @Nullable
    private Drawable wrappedIconDrawable;

    /* renamed from: com.google.android.material.navigation.c$a */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            if (AbstractC10981c.this.icon.getVisibility() == 0) {
                AbstractC10981c abstractC10981c = AbstractC10981c.this;
                abstractC10981c.m39293o(abstractC10981c.icon);
            }
        }
    }

    /* renamed from: com.google.android.material.navigation.c$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f33875a;

        public b(int i11) {
            this.f33875a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC10981c.this.m39294p(this.f33875a);
        }
    }

    /* renamed from: com.google.android.material.navigation.c$c */
    /* loaded from: classes5.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ float f33877a;

        public c(float f11) {
            this.f33877a = f11;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            AbstractC10981c.this.m39290i(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f33877a);
        }
    }

    /* renamed from: com.google.android.material.navigation.c$d */
    public static class d {
        public d() {
        }

        /* renamed from: a */
        public float m39296a(float f11, float f12) {
            return AbstractC18834a.m60535b(0.0f, 1.0f, f12 == 0.0f ? 0.8f : 0.0f, f12 == 0.0f ? 1.0f : 0.2f, f11);
        }

        /* renamed from: b */
        public float m39297b(float f11, float f12) {
            return AbstractC18834a.m60534a(0.4f, 1.0f, f11);
        }

        /* renamed from: c */
        public float mo39298c(float f11, float f12) {
            return 1.0f;
        }

        /* renamed from: d */
        public void m39299d(float f11, float f12, View view) {
            view.setScaleX(m39297b(f11, f12));
            view.setScaleY(mo39298c(f11, f12));
            view.setAlpha(m39296a(f11, f12));
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* renamed from: com.google.android.material.navigation.c$e */
    public static class e extends d {
        public e() {
            super(null);
        }

        @Override // com.google.android.material.navigation.AbstractC10981c.d
        /* renamed from: c */
        public float mo39298c(float f11, float f12) {
            return m39297b(f11, f12);
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        ACTIVE_INDICATOR_LABELED_TRANSFORM = new d(aVar);
        ACTIVE_INDICATOR_UNLABELED_TRANSFORM = new e(aVar);
    }

    public AbstractC10981c(Context context) {
        super(context);
        this.initialized = false;
        this.itemPosition = -1;
        this.activeTextAppearance = 0;
        this.activeIndicatorTransform = ACTIVE_INDICATOR_LABELED_TRANSFORM;
        this.activeIndicatorProgress = 0.0f;
        this.activeIndicatorEnabled = false;
        this.activeIndicatorDesiredWidth = 0;
        this.activeIndicatorDesiredHeight = 0;
        this.activeIndicatorResizeable = false;
        this.activeIndicatorMarginHorizontal = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.iconContainer = (FrameLayout) findViewById(AbstractC17639g.f51054P);
        this.activeIndicatorView = findViewById(AbstractC17639g.f51053O);
        ImageView imageView = (ImageView) findViewById(AbstractC17639g.f51055Q);
        this.icon = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(AbstractC17639g.f51056R);
        this.labelGroup = viewGroup;
        TextView textView = (TextView) findViewById(AbstractC17639g.f51058T);
        this.smallLabel = textView;
        TextView textView2 = (TextView) findViewById(AbstractC17639g.f51057S);
        this.largeLabel = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.itemPaddingTop = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.itemPaddingBottom = viewGroup.getPaddingBottom();
        this.activeIndicatorLabelPadding = getResources().getDimensionPixelSize(AbstractC17637e.f50935H);
        ViewCompat.m7220M0(textView, 2);
        ViewCompat.m7220M0(textView2, 2);
        setFocusable(true);
        m39283a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new a());
        }
    }

    /* renamed from: b */
    public static Drawable m39278b(ColorStateList colorStateList) {
        return new RippleDrawable(AbstractC14121b.m49893a(colorStateList), null, null);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.iconContainer;
        return frameLayout != null ? frameLayout : this.icon;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i11 = 0;
        for (int i12 = 0; i12 < iIndexOfChild; i12++) {
            View childAt = viewGroup.getChildAt(i12);
            if ((childAt instanceof AbstractC10981c) && childAt.getVisibility() == 0) {
                i11++;
            }
        }
        return i11;
    }

    private int getSuggestedIconHeight() {
        return ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin + getIconOrContainer().getMeasuredHeight();
    }

    private int getSuggestedIconWidth() {
        BadgeDrawable badgeDrawable = this.badgeDrawable;
        int minimumWidth = badgeDrawable == null ? 0 : badgeDrawable.getMinimumWidth() - this.badgeDrawable.getHorizontalOffset();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.icon.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    /* renamed from: j */
    public static void m39279j(TextView textView, int i11) throws Resources.NotFoundException {
        TextViewCompat.m7799q(textView, i11);
        int iM49405i = AbstractC13952c.m49405i(textView.getContext(), i11, 0);
        if (iM49405i != 0) {
            textView.setTextSize(0, iM49405i);
        }
    }

    /* renamed from: k */
    public static void m39280k(View view, float f11, float f12, int i11) {
        view.setScaleX(f11);
        view.setScaleY(f12);
        view.setVisibility(i11);
    }

    /* renamed from: l */
    public static void m39281l(View view, int i11, int i12) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i11;
        layoutParams.bottomMargin = i11;
        layoutParams.gravity = i12;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: r */
    public static void m39282r(View view, int i11) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i11);
    }

    /* renamed from: a */
    public final void m39283a(float f11, float f12) {
        this.shiftAmount = f11 - f12;
        this.scaleUpFactor = (f12 * 1.0f) / f11;
        this.scaleDownFactor = (f11 * 1.0f) / f12;
    }

    /* renamed from: c */
    public final FrameLayout m39284c(View view) {
        ImageView imageView = this.icon;
        if (view == imageView && AbstractC10792a.f32775a) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    public void clear() {
        removeBadge();
        this.itemData = null;
        this.activeIndicatorProgress = 0.0f;
        this.initialized = false;
    }

    /* renamed from: d */
    public final boolean m39285d() {
        return this.badgeDrawable != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.iconContainer;
        if (frameLayout != null && this.activeIndicatorEnabled) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e */
    public final boolean m39286e() {
        return this.activeIndicatorResizeable && this.labelVisibilityMode == 2;
    }

    /* renamed from: f */
    public final void m39287f(float f11) {
        if (!this.activeIndicatorEnabled || !this.initialized || !ViewCompat.m7254c0(this)) {
            m39290i(f11, f11);
            return;
        }
        ValueAnimator valueAnimator = this.activeIndicatorAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.activeIndicatorAnimator = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.activeIndicatorProgress, f11);
        this.activeIndicatorAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new c(f11));
        this.activeIndicatorAnimator.setInterpolator(AbstractC0078i.m218g(getContext(), AbstractC17635c.f50853V, AbstractC18834a.f54914b));
        this.activeIndicatorAnimator.setDuration(AbstractC0078i.m217f(getContext(), AbstractC17635c.f50843L, getResources().getInteger(AbstractC17640h.f51115b)));
        this.activeIndicatorAnimator.start();
    }

    /* renamed from: g */
    public final void m39288g() {
        C0547f c0547f = this.itemData;
        if (c0547f != null) {
            setChecked(c0547f.isChecked());
        }
    }

    @Nullable
    public Drawable getActiveIndicatorDrawable() {
        View view = this.activeIndicatorView;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    @Nullable
    public BadgeDrawable getBadge() {
        return this.badgeDrawable;
    }

    @DrawableRes
    public int getItemBackgroundResId() {
        return AbstractC17638f.f51037l;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i.a
    @Nullable
    public C0547f getItemData() {
        return this.itemData;
    }

    @DimenRes
    public int getItemDefaultMarginResId() {
        return AbstractC17637e.f50936H0;
    }

    @LayoutRes
    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.itemPosition;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.labelGroup.getLayoutParams();
        return getSuggestedIconHeight() + (this.labelGroup.getVisibility() == 0 ? this.activeIndicatorLabelPadding : 0) + layoutParams.topMargin + this.labelGroup.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.labelGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.labelGroup.getMeasuredWidth() + layoutParams.rightMargin);
    }

    /* renamed from: h */
    public final void m39289h() {
        Drawable drawableM39278b = this.itemBackground;
        RippleDrawable rippleDrawable = null;
        boolean z11 = true;
        if (this.itemRippleColor != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.activeIndicatorEnabled && getActiveIndicatorDrawable() != null && this.iconContainer != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(AbstractC14121b.m49897e(this.itemRippleColor), null, activeIndicatorDrawable);
                z11 = false;
            } else if (drawableM39278b == null) {
                drawableM39278b = m39278b(this.itemRippleColor);
            }
        }
        FrameLayout frameLayout = this.iconContainer;
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            this.iconContainer.setForeground(rippleDrawable);
        }
        ViewCompat.m7206F0(this, drawableM39278b);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z11);
        }
    }

    /* renamed from: i */
    public final void m39290i(float f11, float f12) {
        View view = this.activeIndicatorView;
        if (view != null) {
            this.activeIndicatorTransform.m39299d(f11, f12, view);
        }
        this.activeIndicatorProgress = f11;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i.a
    public void initialize(@NonNull C0547f c0547f, int i11) {
        this.itemData = c0547f;
        setCheckable(c0547f.isCheckable());
        setChecked(c0547f.isChecked());
        setEnabled(c0547f.isEnabled());
        setIcon(c0547f.getIcon());
        setTitle(c0547f.getTitle());
        setId(c0547f.getItemId());
        if (!TextUtils.isEmpty(c0547f.getContentDescription())) {
            setContentDescription(c0547f.getContentDescription());
        }
        CharSequence tooltipText = !TextUtils.isEmpty(c0547f.getTooltipText()) ? c0547f.getTooltipText() : c0547f.getTitle();
        if (Build.VERSION.SDK_INT > 23) {
            AbstractC0673t0.m2476a(this, tooltipText);
        }
        setVisibility(c0547f.isVisible() ? 0 : 8);
        this.initialized = true;
    }

    /* renamed from: m */
    public final void m39291m(View view) {
        if (m39285d() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            AbstractC10792a.m38017a(this.badgeDrawable, view, m39284c(view));
        }
    }

    /* renamed from: n */
    public final void m39292n(View view) {
        if (m39285d()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                AbstractC10792a.m38020d(this.badgeDrawable, view);
            }
            this.badgeDrawable = null;
        }
    }

    /* renamed from: o */
    public final void m39293o(View view) {
        if (m39285d()) {
            AbstractC10792a.m38021e(this.badgeDrawable, view, m39284c(view));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @NonNull
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        C0547f c0547f = this.itemData;
        if (c0547f != null && c0547f.isCheckable() && this.itemData.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, CHECKED_STATE_SET);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        BadgeDrawable badgeDrawable = this.badgeDrawable;
        if (badgeDrawable != null && badgeDrawable.isVisible()) {
            CharSequence title = this.itemData.getTitle();
            if (!TextUtils.isEmpty(this.itemData.getContentDescription())) {
                title = this.itemData.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + AVFSCacheConstants.COMMA_SEP + ((Object) this.badgeDrawable.getContentDescription()));
        }
        C0105y c0105yM252W0 = C0105y.m252W0(accessibilityNodeInfo);
        c0105yM252W0.m336r0(C0105y.g.m367a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            c0105yM252W0.m333p0(false);
            c0105yM252W0.m314f0(C0105y.a.f179i);
        }
        c0105yM252W0.m277J0(getResources().getString(AbstractC17643k.f51189k));
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        post(new b(i11));
    }

    /* renamed from: p */
    public final void m39294p(int i11) {
        if (this.activeIndicatorView == null || i11 <= 0) {
            return;
        }
        int iMin = Math.min(this.activeIndicatorDesiredWidth, i11 - (this.activeIndicatorMarginHorizontal * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.activeIndicatorView.getLayoutParams();
        layoutParams.height = m39286e() ? iMin : this.activeIndicatorDesiredHeight;
        layoutParams.width = iMin;
        this.activeIndicatorView.setLayoutParams(layoutParams);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i.a
    public boolean prefersCondensedTitle() {
        return false;
    }

    /* renamed from: q */
    public final void m39295q() {
        if (m39286e()) {
            this.activeIndicatorTransform = ACTIVE_INDICATOR_UNLABELED_TRANSFORM;
        } else {
            this.activeIndicatorTransform = ACTIVE_INDICATOR_LABELED_TRANSFORM;
        }
    }

    public void removeBadge() {
        m39292n(this.icon);
    }

    public void setActiveIndicatorDrawable(@Nullable Drawable drawable) {
        View view = this.activeIndicatorView;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        m39289h();
    }

    public void setActiveIndicatorEnabled(boolean z11) {
        this.activeIndicatorEnabled = z11;
        m39289h();
        View view = this.activeIndicatorView;
        if (view != null) {
            view.setVisibility(z11 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i11) {
        this.activeIndicatorDesiredHeight = i11;
        m39294p(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i11) {
        if (this.activeIndicatorLabelPadding != i11) {
            this.activeIndicatorLabelPadding = i11;
            m39288g();
        }
    }

    public void setActiveIndicatorMarginHorizontal(@Px int i11) {
        this.activeIndicatorMarginHorizontal = i11;
        m39294p(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z11) {
        this.activeIndicatorResizeable = z11;
    }

    public void setActiveIndicatorWidth(int i11) {
        this.activeIndicatorDesiredWidth = i11;
        m39294p(getWidth());
    }

    public void setBadge(@NonNull BadgeDrawable badgeDrawable) {
        ImageView imageView;
        if (this.badgeDrawable == badgeDrawable) {
            return;
        }
        if (m39285d() && (imageView = this.icon) != null) {
            m39292n(imageView);
        }
        this.badgeDrawable = badgeDrawable;
        ImageView imageView2 = this.icon;
        if (imageView2 != null) {
            m39291m(imageView2);
        }
    }

    public void setCheckable(boolean z11) {
        refreshDrawableState();
    }

    public void setChecked(boolean z11) {
        this.largeLabel.setPivotX(r0.getWidth() / 2);
        this.largeLabel.setPivotY(r0.getBaseline());
        this.smallLabel.setPivotX(r0.getWidth() / 2);
        this.smallLabel.setPivotY(r0.getBaseline());
        m39287f(z11 ? 1.0f : 0.0f);
        int i11 = this.labelVisibilityMode;
        if (i11 != -1) {
            if (i11 == 0) {
                if (z11) {
                    m39281l(getIconOrContainer(), this.itemPaddingTop, 49);
                    m39282r(this.labelGroup, this.itemPaddingBottom);
                    this.largeLabel.setVisibility(0);
                } else {
                    m39281l(getIconOrContainer(), this.itemPaddingTop, 17);
                    m39282r(this.labelGroup, 0);
                    this.largeLabel.setVisibility(4);
                }
                this.smallLabel.setVisibility(4);
            } else if (i11 == 1) {
                m39282r(this.labelGroup, this.itemPaddingBottom);
                if (z11) {
                    m39281l(getIconOrContainer(), (int) (this.itemPaddingTop + this.shiftAmount), 49);
                    m39280k(this.largeLabel, 1.0f, 1.0f, 0);
                    TextView textView = this.smallLabel;
                    float f11 = this.scaleUpFactor;
                    m39280k(textView, f11, f11, 4);
                } else {
                    m39281l(getIconOrContainer(), this.itemPaddingTop, 49);
                    TextView textView2 = this.largeLabel;
                    float f12 = this.scaleDownFactor;
                    m39280k(textView2, f12, f12, 4);
                    m39280k(this.smallLabel, 1.0f, 1.0f, 0);
                }
            } else if (i11 == 2) {
                m39281l(getIconOrContainer(), this.itemPaddingTop, 17);
                this.largeLabel.setVisibility(8);
                this.smallLabel.setVisibility(8);
            }
        } else if (this.isShifting) {
            if (z11) {
                m39281l(getIconOrContainer(), this.itemPaddingTop, 49);
                m39282r(this.labelGroup, this.itemPaddingBottom);
                this.largeLabel.setVisibility(0);
            } else {
                m39281l(getIconOrContainer(), this.itemPaddingTop, 17);
                m39282r(this.labelGroup, 0);
                this.largeLabel.setVisibility(4);
            }
            this.smallLabel.setVisibility(4);
        } else {
            m39282r(this.labelGroup, this.itemPaddingBottom);
            if (z11) {
                m39281l(getIconOrContainer(), (int) (this.itemPaddingTop + this.shiftAmount), 49);
                m39280k(this.largeLabel, 1.0f, 1.0f, 0);
                TextView textView3 = this.smallLabel;
                float f13 = this.scaleUpFactor;
                m39280k(textView3, f13, f13, 4);
            } else {
                m39281l(getIconOrContainer(), this.itemPaddingTop, 49);
                TextView textView4 = this.largeLabel;
                float f14 = this.scaleDownFactor;
                m39280k(textView4, f14, f14, 4);
                m39280k(this.smallLabel, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z11);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.smallLabel.setEnabled(z11);
        this.largeLabel.setEnabled(z11);
        this.icon.setEnabled(z11);
        if (z11) {
            ViewCompat.m7236U0(this, C1711y.m7731b(getContext(), 1002));
        } else {
            ViewCompat.m7236U0(this, null);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (drawable == this.originalIconDrawable) {
            return;
        }
        this.originalIconDrawable = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = AbstractC21672a.m69447r(drawable).mutate();
            this.wrappedIconDrawable = drawable;
            ColorStateList colorStateList = this.iconTint;
            if (colorStateList != null) {
                AbstractC21672a.m69444o(drawable, colorStateList);
            }
        }
        this.icon.setImageDrawable(drawable);
    }

    public void setIconSize(int i11) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.icon.getLayoutParams();
        layoutParams.width = i11;
        layoutParams.height = i11;
        this.icon.setLayoutParams(layoutParams);
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        Drawable drawable;
        this.iconTint = colorStateList;
        if (this.itemData == null || (drawable = this.wrappedIconDrawable) == null) {
            return;
        }
        AbstractC21672a.m69444o(drawable, colorStateList);
        this.wrappedIconDrawable.invalidateSelf();
    }

    public void setItemBackground(int i11) {
        setItemBackground(i11 == 0 ? null : ContextCompat.m6903g(getContext(), i11));
    }

    public void setItemPaddingBottom(int i11) {
        if (this.itemPaddingBottom != i11) {
            this.itemPaddingBottom = i11;
            m39288g();
        }
    }

    public void setItemPaddingTop(int i11) {
        if (this.itemPaddingTop != i11) {
            this.itemPaddingTop = i11;
            m39288g();
        }
    }

    public void setItemPosition(int i11) {
        this.itemPosition = i11;
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.itemRippleColor = colorStateList;
        m39289h();
    }

    public void setLabelVisibilityMode(int i11) {
        if (this.labelVisibilityMode != i11) {
            this.labelVisibilityMode = i11;
            m39295q();
            m39294p(getWidth());
            m39288g();
        }
    }

    public void setShifting(boolean z11) {
        if (this.isShifting != z11) {
            this.isShifting = z11;
            m39288g();
        }
    }

    public void setShortcut(boolean z11, char c11) {
    }

    public void setTextAppearanceActive(@StyleRes int i11) throws Resources.NotFoundException {
        this.activeTextAppearance = i11;
        m39279j(this.largeLabel, i11);
        m39283a(this.smallLabel.getTextSize(), this.largeLabel.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z11) throws Resources.NotFoundException {
        setTextAppearanceActive(this.activeTextAppearance);
        TextView textView = this.largeLabel;
        textView.setTypeface(textView.getTypeface(), z11 ? 1 : 0);
    }

    public void setTextAppearanceInactive(@StyleRes int i11) throws Resources.NotFoundException {
        m39279j(this.smallLabel, i11);
        m39283a(this.smallLabel.getTextSize(), this.largeLabel.getTextSize());
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.smallLabel.setTextColor(colorStateList);
            this.largeLabel.setTextColor(colorStateList);
        }
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.smallLabel.setText(charSequence);
        this.largeLabel.setText(charSequence);
        C0547f c0547f = this.itemData;
        if (c0547f == null || TextUtils.isEmpty(c0547f.getContentDescription())) {
            setContentDescription(charSequence);
        }
        C0547f c0547f2 = this.itemData;
        if (c0547f2 != null && !TextUtils.isEmpty(c0547f2.getTooltipText())) {
            charSequence = this.itemData.getTooltipText();
        }
        if (Build.VERSION.SDK_INT > 23) {
            AbstractC0673t0.m2476a(this, charSequence);
        }
    }

    public boolean showsIcon() {
        return true;
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.itemBackground = drawable;
        m39289h();
    }
}
