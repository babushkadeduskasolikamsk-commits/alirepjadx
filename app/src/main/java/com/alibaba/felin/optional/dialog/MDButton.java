package com.alibaba.felin.optional.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import p549ra.AbstractC20715e;

/* loaded from: classes4.dex */
public class MDButton extends TextView {

    /* renamed from: a */
    public boolean f15426a;

    /* renamed from: b */
    public GravityEnum f15427b;

    /* renamed from: c */
    public int f15428c;

    /* renamed from: d */
    public Drawable f15429d;

    /* renamed from: e */
    public Drawable f15430e;

    public MDButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15426a = false;
        m18479a(context, attributeSet, 0, 0);
    }

    /* renamed from: a */
    public final void m18479a(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f15428c = context.getResources().getDimensionPixelSize(AbstractC20715e.f61014g);
        this.f15427b = GravityEnum.END;
    }

    /* renamed from: b */
    public void m18480b(boolean z11, boolean z12) {
        if (this.f15426a != z11 || z12) {
            setGravity(z11 ? this.f15427b.getGravityInt() | 16 : 17);
            setTextAlignment(z11 ? this.f15427b.getTextAlignment() : 4);
            AbstractC4428c.m18568n(this, z11 ? this.f15429d : this.f15430e);
            if (z11) {
                setPadding(this.f15428c, getPaddingTop(), this.f15428c, getPaddingBottom());
            }
            this.f15426a = z11;
        }
    }

    public void setAllCapsCompat(boolean z11) {
        setAllCaps(z11);
    }

    public void setDefaultSelector(Drawable drawable) {
        this.f15430e = drawable;
        if (this.f15426a) {
            return;
        }
        m18480b(false, true);
    }

    public void setStackedGravity(GravityEnum gravityEnum) {
        this.f15427b = gravityEnum;
    }

    public void setStackedSelector(Drawable drawable) {
        this.f15429d = drawable;
        if (this.f15426a) {
            m18480b(true, true);
        }
    }

    public MDButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15426a = false;
        m18479a(context, attributeSet, i11, 0);
    }
}
