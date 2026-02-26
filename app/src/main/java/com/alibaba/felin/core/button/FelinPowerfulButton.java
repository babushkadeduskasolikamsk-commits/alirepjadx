package com.alibaba.felin.core.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import p620t9.AbstractC21809b;
import p620t9.AbstractC21813f;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class FelinPowerfulButton extends AppCompatButton {

    /* renamed from: d */
    public boolean f14541d;

    /* renamed from: e */
    public int f14542e;

    /* renamed from: f */
    public int f14543f;

    /* renamed from: g */
    public int f14544g;

    /* renamed from: h */
    public int f14545h;

    /* renamed from: i */
    public GradientDrawable.Orientation f14546i;

    /* renamed from: j */
    public int f14547j;

    /* renamed from: k */
    public int f14548k;

    /* renamed from: l */
    public int f14549l;

    /* renamed from: m */
    public int[] f14550m;

    /* renamed from: n */
    public int f14551n;

    /* renamed from: o */
    public int f14552o;

    /* renamed from: p */
    public ColorStateList f14553p;

    /* renamed from: q */
    public int[][] f14554q;

    /* renamed from: r */
    public int f14555r;

    public FelinPowerfulButton(Context context, AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        this.f14551n = 0;
        this.f14552o = 0;
        this.f14554q = new int[3][];
        this.f14555r = 0;
        setDefaultRippleColor(context);
        int[][] iArr = this.f14554q;
        iArr[0] = new int[]{R.attr.state_enabled, R.attr.state_pressed};
        iArr[1] = new int[]{R.attr.state_enabled};
        iArr[2] = new int[]{-16842910};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64614W1);
        ColorStateList textColors = getTextColors();
        this.f14553p = textColors;
        this.f14551n = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64660d2, textColors.getColorForState(this.f14554q[1], getCurrentTextColor()));
        this.f14552o = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64709k2, -5921114);
        m18009e();
        this.f14549l = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64702j2, -2105377);
        this.f14544g = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64620X1, 0);
        this.f14545h = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64674f2, 0);
        this.f14541d = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64646b2, false);
        this.f14548k = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64639a2, -2039584);
        this.f14542e = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64688h2, 0);
        this.f14543f = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64695i2, Color.parseColor("#bdbdbd"));
        this.f14555r = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64626Y1, m18005d(2.0f));
        int i12 = this.f14544g;
        if (i12 == 1 || i12 == 2) {
            setStateListAnimator(null);
        }
        this.f14546i = m18006a(typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64667e2, 0));
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC21819l.f64653c2)) {
            int[] intArray = getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64653c2, 0));
            this.f14550m = new int[intArray.length];
            for (int i13 = 0; i13 < intArray.length; i13++) {
                this.f14550m[i13] = ContextCompat.m6900d(context, intArray[i13]);
            }
        } else {
            this.f14550m = new int[]{typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64681g2, -2039584), typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64632Z1, -2039584)};
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    public static int m18005d(float f11) {
        return (int) ((f11 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    private void setDefaultRippleColor(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{AbstractC21809b.f64341b});
        this.f14547j = typedArrayObtainStyledAttributes.getColor(0, -65536);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final GradientDrawable.Orientation m18006a(int i11) {
        switch (i11) {
            case 1:
                return GradientDrawable.Orientation.TR_BL;
            case 2:
                return GradientDrawable.Orientation.RIGHT_LEFT;
            case 3:
                return GradientDrawable.Orientation.BR_TL;
            case 4:
                return GradientDrawable.Orientation.BOTTOM_TOP;
            case 5:
                return GradientDrawable.Orientation.BL_TR;
            case 6:
                return GradientDrawable.Orientation.LEFT_RIGHT;
            case 7:
                return GradientDrawable.Orientation.TL_BR;
            default:
                return GradientDrawable.Orientation.TOP_BOTTOM;
        }
    }

    /* renamed from: b */
    public final Drawable m18007b(int i11, int i12) {
        return m18008c(i11, i12);
    }

    /* renamed from: c */
    public final Drawable m18008c(int i11, int i12) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(this.f14549l);
        if (this.f14544g == 2) {
            return (RippleDrawable) ContextCompat.m6903g(getContext(), AbstractC21813f.f64381i);
        }
        RippleDrawable rippleDrawable = (RippleDrawable) ContextCompat.m6903g(getContext(), AbstractC21813f.f64382j);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(this.f14554q[1], gradientDrawable);
        stateListDrawable.addState(this.f14554q[2], gradientDrawable2);
        rippleDrawable.setDrawableByLayerId(AbstractC21814g.f64435v, new InsetDrawable((Drawable) stateListDrawable, m18005d(4.0f), m18005d(6.0f), m18005d(4.0f), m18005d(6.0f)));
        gradientDrawable.setShape(0);
        gradientDrawable2.setShape(0);
        if (this.f14545h == 1) {
            float f11 = i12 / 2;
            gradientDrawable.setCornerRadius(f11);
            gradientDrawable2.setCornerRadius(f11);
        } else {
            gradientDrawable.setCornerRadius(this.f14555r);
            gradientDrawable2.setCornerRadius(this.f14555r);
        }
        if (this.f14544g == 2) {
            gradientDrawable.setColor(0);
            return rippleDrawable;
        }
        gradientDrawable.setOrientation(this.f14546i);
        gradientDrawable.setColors(this.f14550m);
        gradientDrawable.setGradientType(0);
        int i13 = this.f14542e;
        if (i13 > 0) {
            gradientDrawable.setStroke(i13, this.f14543f);
            gradientDrawable2.setStroke(this.f14542e, this.f14543f);
        }
        if (this.f14541d) {
            gradientDrawable.setColor(this.f14548k);
        }
        rippleDrawable.mutate();
        return rippleDrawable;
    }

    /* renamed from: e */
    public final void m18009e() {
        int i11 = this.f14551n;
        ColorStateList colorStateList = new ColorStateList(this.f14554q, new int[]{i11, i11, this.f14552o});
        this.f14553p = colorStateList;
        setTextColor(colorStateList);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i14, i14);
        setBackgroundDrawable(m18007b(i11, i12));
        setPadding(m18005d(8.0f), m18005d(4.0f), m18005d(8.0f), m18005d(4.0f));
    }
}
