package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import c20.AbstractC3571b;
import c20.C3574e;
import c20.C3578i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import k10.AbstractC17635c;
import k10.AbstractC17644l;

/* loaded from: classes5.dex */
public class CircularProgressIndicator extends BaseProgressIndicator {

    /* renamed from: p */
    public static final int f33909p = AbstractC17644l.f51208D;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IndicatorDirection {
    }

    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50874i);
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec) this.f33891a).f33912i;
    }

    @Px
    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec) this.f33891a).f33911h;
    }

    @Px
    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec) this.f33891a).f33910g;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public CircularProgressIndicatorSpec mo39324i(Context context, AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    /* renamed from: s */
    public final void m39334s() {
        setIndeterminateDrawable(C3578i.m15601r(getContext(), (CircularProgressIndicatorSpec) this.f33891a));
        setProgressDrawable(C3574e.m15572t(getContext(), (CircularProgressIndicatorSpec) this.f33891a));
    }

    public void setIndicatorDirection(int i11) {
        ((CircularProgressIndicatorSpec) this.f33891a).f33912i = i11;
        invalidate();
    }

    public void setIndicatorInset(@Px int i11) {
        AbstractC3571b abstractC3571b = this.f33891a;
        if (((CircularProgressIndicatorSpec) abstractC3571b).f33911h != i11) {
            ((CircularProgressIndicatorSpec) abstractC3571b).f33911h = i11;
            invalidate();
        }
    }

    public void setIndicatorSize(@Px int i11) {
        int iMax = Math.max(i11, getTrackThickness() * 2);
        AbstractC3571b abstractC3571b = this.f33891a;
        if (((CircularProgressIndicatorSpec) abstractC3571b).f33910g != iMax) {
            ((CircularProgressIndicatorSpec) abstractC3571b).f33910g = iMax;
            ((CircularProgressIndicatorSpec) abstractC3571b).mo15538e();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i11) {
        super.setTrackThickness(i11);
        ((CircularProgressIndicatorSpec) this.f33891a).mo15538e();
    }

    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11, f33909p);
        m39334s();
    }
}
