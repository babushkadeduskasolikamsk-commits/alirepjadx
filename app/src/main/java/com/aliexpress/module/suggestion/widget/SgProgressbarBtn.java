package com.aliexpress.module.suggestion.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.res.AbstractC1576a;
import p018ak.AbstractC0247a;
import p563rq.AbstractC20863h;
import p686vt.AbstractC22579f;
import p686vt.AbstractC22580g;

/* loaded from: classes4.dex */
public class SgProgressbarBtn extends FrameLayout {

    /* renamed from: a */
    public ProgressBar f24919a;

    /* renamed from: b */
    public TextView f24920b;

    public SgProgressbarBtn(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setProgressBarVisibility(int i11) {
        this.f24919a.setVisibility(i11);
    }

    public void setText(String str) {
        this.f24920b.setText(str);
    }

    public void setTextColor(int i11) {
        this.f24920b.setTextColor(i11);
    }

    public void setTextSize(float f11) {
        this.f24920b.setTextSize(f11);
    }

    public SgProgressbarBtn(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        View viewInflate = LayoutInflater.from(context).inflate(AbstractC22580g.f67149b, this);
        this.f24919a = (ProgressBar) viewInflate.findViewById(AbstractC22579f.f67137j);
        this.f24920b = (TextView) viewInflate.findViewById(AbstractC22579f.f67147t);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC20863h.f61802k, i11, 0);
        try {
            this.f24920b.setText(typedArrayObtainStyledAttributes.getString(AbstractC20863h.f61803l));
            this.f24920b.setTypeface(AbstractC1576a.m7006h(context, AbstractC0247a.f606a));
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(AbstractC20863h.f61804m);
            if (colorStateList != null) {
                this.f24920b.setTextColor(colorStateList);
            }
            typedArrayObtainStyledAttributes.recycle();
            this.f24920b.setAllCaps(true);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
