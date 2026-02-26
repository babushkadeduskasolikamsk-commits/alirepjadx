package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import p205f2.AbstractC14401a;
import p205f2.AbstractC14402b;
import p205f2.AbstractC14403c;
import p205f2.AbstractC14404d;

/* loaded from: classes3.dex */
public class CardView extends FrameLayout {
    private static final int[] COLOR_BACKGROUND_ATTR = {R.attr.colorBackground};
    private static final InterfaceC1372c IMPL;
    private final InterfaceC1371b mCardViewDelegate;
    private boolean mCompatPadding;
    final Rect mContentPadding;
    private boolean mPreventCornerOverlap;
    final Rect mShadowBounds;
    int mUserSetMinHeight;
    int mUserSetMinWidth;

    /* renamed from: androidx.cardview.widget.CardView$a */
    public class C1369a implements InterfaceC1371b {

        /* renamed from: a */
        public Drawable f4752a;

        public C1369a() {
        }

        @Override // androidx.cardview.widget.InterfaceC1371b
        /* renamed from: b */
        public void mo5432b(int i11, int i12, int i13, int i14) {
            CardView.this.mShadowBounds.set(i11, i12, i13, i14);
            CardView cardView = CardView.this;
            Rect rect = cardView.mContentPadding;
            CardView.super.setPadding(i11 + rect.left, i12 + rect.top, i13 + rect.right, i14 + rect.bottom);
        }

        @Override // androidx.cardview.widget.InterfaceC1371b
        /* renamed from: c */
        public void mo5433c(Drawable drawable) {
            this.f4752a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.InterfaceC1371b
        /* renamed from: d */
        public boolean mo5434d() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.InterfaceC1371b
        /* renamed from: e */
        public Drawable mo5435e() {
            return this.f4752a;
        }

        @Override // androidx.cardview.widget.InterfaceC1371b
        /* renamed from: f */
        public boolean mo5436f() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.InterfaceC1371b
        /* renamed from: g */
        public View mo5437g() {
            return CardView.this;
        }
    }

    static {
        C1370a c1370a = new C1370a();
        IMPL = c1370a;
        c1370a.mo5449l();
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC14401a.f42615a);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return IMPL.mo5442e(this.mCardViewDelegate);
    }

    public float getCardElevation() {
        return IMPL.mo5446i(this.mCardViewDelegate);
    }

    @Px
    public int getContentPaddingBottom() {
        return this.mContentPadding.bottom;
    }

    @Px
    public int getContentPaddingLeft() {
        return this.mContentPadding.left;
    }

    @Px
    public int getContentPaddingRight() {
        return this.mContentPadding.right;
    }

    @Px
    public int getContentPaddingTop() {
        return this.mContentPadding.top;
    }

    public float getMaxCardElevation() {
        return IMPL.mo5441d(this.mCardViewDelegate);
    }

    public boolean getPreventCornerOverlap() {
        return this.mPreventCornerOverlap;
    }

    public float getRadius() {
        return IMPL.mo5439b(this.mCardViewDelegate);
    }

    public boolean getUseCompatPadding() {
        return this.mCompatPadding;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        if (IMPL instanceof C1370a) {
            super.onMeasure(i11, i12);
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.mo5450m(this.mCardViewDelegate)), View.MeasureSpec.getSize(i11)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i12);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i12 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.mo5443f(this.mCardViewDelegate)), View.MeasureSpec.getSize(i12)), mode2);
        }
        super.onMeasure(i11, i12);
    }

    public void setCardBackgroundColor(@ColorInt int i11) {
        IMPL.mo5451n(this.mCardViewDelegate, ColorStateList.valueOf(i11));
    }

    public void setCardElevation(float f11) {
        IMPL.mo5440c(this.mCardViewDelegate, f11);
    }

    public void setContentPadding(@Px int i11, @Px int i12, @Px int i13, @Px int i14) {
        this.mContentPadding.set(i11, i12, i13, i14);
        IMPL.mo5448k(this.mCardViewDelegate);
    }

    public void setMaxCardElevation(float f11) {
        IMPL.mo5452o(this.mCardViewDelegate, f11);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i11) {
        this.mUserSetMinHeight = i11;
        super.setMinimumHeight(i11);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i11) {
        this.mUserSetMinWidth = i11;
        super.setMinimumWidth(i11);
    }

    @Override // android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i11, int i12, int i13, int i14) {
    }

    public void setPreventCornerOverlap(boolean z11) {
        if (z11 != this.mPreventCornerOverlap) {
            this.mPreventCornerOverlap = z11;
            IMPL.mo5444g(this.mCardViewDelegate);
        }
    }

    public void setRadius(float f11) {
        IMPL.mo5438a(this.mCardViewDelegate, f11);
    }

    public void setUseCompatPadding(boolean z11) {
        if (this.mCompatPadding != z11) {
            this.mCompatPadding = z11;
            IMPL.mo5447j(this.mCardViewDelegate);
        }
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i11);
        Rect rect = new Rect();
        this.mContentPadding = rect;
        this.mShadowBounds = new Rect();
        C1369a c1369a = new C1369a();
        this.mCardViewDelegate = c1369a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC14404d.f42619a, i11, AbstractC14403c.f42618a);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC14404d.f42622d)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(AbstractC14404d.f42622d);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(COLOR_BACKGROUND_ATTR);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(AbstractC14402b.f42617b) : getResources().getColor(AbstractC14402b.f42616a));
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(AbstractC14404d.f42623e, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(AbstractC14404d.f42624f, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(AbstractC14404d.f42625g, 0.0f);
        this.mCompatPadding = typedArrayObtainStyledAttributes.getBoolean(AbstractC14404d.f42627i, false);
        this.mPreventCornerOverlap = typedArrayObtainStyledAttributes.getBoolean(AbstractC14404d.f42626h, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC14404d.f42628j, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC14404d.f42630l, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC14404d.f42632n, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC14404d.f42631m, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC14404d.f42629k, dimensionPixelSize);
        float f11 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.mUserSetMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC14404d.f42620b, 0);
        this.mUserSetMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC14404d.f42621c, 0);
        typedArrayObtainStyledAttributes.recycle();
        IMPL.mo5445h(c1369a, context, colorStateList, dimension, dimension2, f11);
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        IMPL.mo5451n(this.mCardViewDelegate, colorStateList);
    }
}
