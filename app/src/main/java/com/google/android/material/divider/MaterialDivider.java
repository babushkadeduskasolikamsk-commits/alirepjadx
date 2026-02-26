package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.MaterialShapeDrawable;
import d20.AbstractC13952c;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;

/* loaded from: classes5.dex */
public class MaterialDivider extends View {

    /* renamed from: f */
    public static final int f33428f = AbstractC17644l.f51216L;

    /* renamed from: a */
    public final MaterialShapeDrawable f33429a;

    /* renamed from: b */
    public int f33430b;

    /* renamed from: c */
    public int f33431c;

    /* renamed from: d */
    public int f33432d;

    /* renamed from: e */
    public int f33433e;

    public MaterialDivider(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50841J);
    }

    public int getDividerColor() {
        return this.f33431c;
    }

    @Px
    public int getDividerInsetEnd() {
        return this.f33433e;
    }

    @Px
    public int getDividerInsetStart() {
        return this.f33432d;
    }

    public int getDividerThickness() {
        return this.f33430b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        int i11;
        super.onDraw(canvas);
        boolean z11 = ViewCompat.m7209H(this) == 1;
        int i12 = z11 ? this.f33433e : this.f33432d;
        if (z11) {
            width = getWidth();
            i11 = this.f33432d;
        } else {
            width = getWidth();
            i11 = this.f33433e;
        }
        this.f33429a.setBounds(i12, 0, width - i11, getBottom() - getTop());
        this.f33429a.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i12);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i13 = this.f33430b;
            if (i13 > 0 && measuredHeight != i13) {
                measuredHeight = i13;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(@ColorInt int i11) {
        if (this.f33431c != i11) {
            this.f33431c = i11;
            this.f33429a.setFillColor(ColorStateList.valueOf(i11));
            invalidate();
        }
    }

    public void setDividerColorResource(@ColorRes int i11) {
        setDividerColor(ContextCompat.m6900d(getContext(), i11));
    }

    public void setDividerInsetEnd(@Px int i11) {
        this.f33433e = i11;
    }

    public void setDividerInsetEndResource(@DimenRes int i11) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i11));
    }

    public void setDividerInsetStart(@Px int i11) {
        this.f33432d = i11;
    }

    public void setDividerInsetStartResource(@DimenRes int i11) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i11));
    }

    public void setDividerThickness(@Px int i11) {
        if (this.f33430b != i11) {
            this.f33430b = i11;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(@DimenRes int i11) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i11));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialDivider(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f33428f;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        Context context2 = getContext();
        this.f33429a = new MaterialShapeDrawable();
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51549V5, i11, i12, new int[0]);
        this.f33430b = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51601Z5, getResources().getDimensionPixelSize(AbstractC17637e.f50969Y));
        this.f33432d = typedArrayM39242i.getDimensionPixelOffset(AbstractC17645m.f51588Y5, 0);
        this.f33433e = typedArrayM39242i.getDimensionPixelOffset(AbstractC17645m.f51575X5, 0);
        setDividerColor(AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51562W5).getDefaultColor());
        typedArrayM39242i.recycle();
    }
}
