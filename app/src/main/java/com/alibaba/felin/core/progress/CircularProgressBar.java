package com.alibaba.felin.core.progress;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import com.alibaba.felin.core.progress.CircularProgressDrawable;
import p613t2.AbstractC21672a;
import p620t9.AbstractC21809b;
import p620t9.AbstractC21811d;
import p620t9.AbstractC21812e;
import p620t9.AbstractC21813f;
import p620t9.AbstractC21815h;
import p620t9.AbstractC21817j;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class CircularProgressBar extends ProgressBar {
    public CircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m18225a(context, attributeSet, AbstractC21809b.f64342c, 0);
    }

    /* renamed from: a */
    public void m18225a(Context context, AttributeSet attributeSet, int i11, int i12) {
        if (isInEditMode()) {
            setIndeterminateDrawable(new CircularProgressDrawable.C4328b(context, true).m18228a());
            return;
        }
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64540K, i11, 0);
        int i13 = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64594T, 0);
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64576Q, -1358954497);
        int color2 = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64546L, resources.getColor(AbstractC21811d.f64344a));
        float dimension = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64582R, resources.getDimension(AbstractC21812e.f64351e));
        float f11 = typedArrayObtainStyledAttributes.getFloat(AbstractC21819l.f64588S, Float.parseFloat(resources.getString(AbstractC21817j.f64458b)));
        float f12 = typedArrayObtainStyledAttributes.getFloat(AbstractC21819l.f64570P, Float.parseFloat(resources.getString(AbstractC21817j.f64457a)));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64552M, 0);
        int integer = typedArrayObtainStyledAttributes.getInteger(AbstractC21819l.f64564O, resources.getInteger(AbstractC21815h.f64441b));
        int integer2 = typedArrayObtainStyledAttributes.getInteger(AbstractC21819l.f64558N, resources.getInteger(AbstractC21815h.f64440a));
        typedArrayObtainStyledAttributes.recycle();
        if (i13 == 1) {
            Drawable drawableM69447r = AbstractC21672a.m69447r(ContextCompat.m6903g(context, AbstractC21813f.f64373a));
            AbstractC21672a.m69444o(drawableM69447r, ColorStateList.valueOf(color));
            setIndeterminateDrawable(drawableM69447r);
            return;
        }
        int[] intArray = resourceId != 0 ? resources.getIntArray(resourceId) : null;
        CircularProgressDrawable.C4328b c4328bM18232e = new CircularProgressDrawable.C4328b(context).m18236i(f11).m18234g(f12).m18235h(dimension).m18233f(integer).m18232e(integer2);
        if (intArray == null || intArray.length <= 0) {
            c4328bM18232e.m18229b(color2);
        } else {
            c4328bM18232e.m18230c(intArray);
        }
        setIndeterminateDrawable(c4328bM18232e.m18228a());
    }

    public CircularProgressBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18225a(context, attributeSet, i11, 0);
    }
}
