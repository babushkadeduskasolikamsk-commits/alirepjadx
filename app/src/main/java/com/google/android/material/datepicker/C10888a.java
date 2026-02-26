package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.util.AbstractC1614i;
import androidx.core.view.ViewCompat;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import d20.AbstractC13952c;
import k10.AbstractC17645m;

/* renamed from: com.google.android.material.datepicker.a */
/* loaded from: classes5.dex */
public final class C10888a {

    /* renamed from: a */
    public final Rect f33364a;

    /* renamed from: b */
    public final ColorStateList f33365b;

    /* renamed from: c */
    public final ColorStateList f33366c;

    /* renamed from: d */
    public final ColorStateList f33367d;

    /* renamed from: e */
    public final int f33368e;

    /* renamed from: f */
    public final C11020a f33369f;

    public C10888a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i11, C11020a c11020a, Rect rect) {
        AbstractC1614i.m7165d(rect.left);
        AbstractC1614i.m7165d(rect.top);
        AbstractC1614i.m7165d(rect.right);
        AbstractC1614i.m7165d(rect.bottom);
        this.f33364a = rect;
        this.f33365b = colorStateList2;
        this.f33366c = colorStateList;
        this.f33367d = colorStateList3;
        this.f33368e = i11;
        this.f33369f = c11020a;
    }

    /* renamed from: a */
    public static C10888a m38690a(Context context, int i11) throws Resources.NotFoundException {
        AbstractC1614i.m7163b(i11 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, AbstractC17645m.f51796n5);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC17645m.f51810o5, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC17645m.f51838q5, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC17645m.f51824p5, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC17645m.f51852r5, 0));
        ColorStateList colorStateListM49397a = AbstractC13952c.m49397a(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51866s5);
        ColorStateList colorStateListM49397a2 = AbstractC13952c.m49397a(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51936x5);
        ColorStateList colorStateListM49397a3 = AbstractC13952c.m49397a(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51908v5);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51922w5, 0);
        C11020a c11020aM39541m = C11020a.m39494b(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51880t5, 0), typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51894u5, 0)).m39541m();
        typedArrayObtainStyledAttributes.recycle();
        return new C10888a(colorStateListM49397a, colorStateListM49397a2, colorStateListM49397a3, dimensionPixelSize, c11020aM39541m, rect);
    }

    /* renamed from: b */
    public int m38691b() {
        return this.f33364a.bottom;
    }

    /* renamed from: c */
    public int m38692c() {
        return this.f33364a.top;
    }

    /* renamed from: d */
    public void m38693d(TextView textView) {
        m38694e(textView, null, null);
    }

    /* renamed from: e */
    public void m38694e(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable();
        materialShapeDrawable.setShapeAppearanceModel(this.f33369f);
        materialShapeDrawable2.setShapeAppearanceModel(this.f33369f);
        if (colorStateList == null) {
            colorStateList = this.f33366c;
        }
        materialShapeDrawable.setFillColor(colorStateList);
        materialShapeDrawable.m39466F(this.f33368e, this.f33367d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f33365b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f33365b.withAlpha(30), materialShapeDrawable, materialShapeDrawable2);
        Rect rect = this.f33364a;
        ViewCompat.m7206F0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
