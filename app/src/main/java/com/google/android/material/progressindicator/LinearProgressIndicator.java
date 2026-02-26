package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import c20.AbstractC3571b;
import c20.C3574e;
import c20.C3578i;
import c20.C3580k;
import c20.C3581l;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import k10.AbstractC17635c;
import k10.AbstractC17644l;

/* loaded from: classes5.dex */
public class LinearProgressIndicator extends BaseProgressIndicator {

    /* renamed from: p */
    public static final int f33913p = AbstractC17644l.f51213I;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IndeterminateAnimationType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IndicatorDirection {
    }

    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50834C);
    }

    /* renamed from: s */
    private void m39335s() {
        setIndeterminateDrawable(C3578i.m15602s(getContext(), (LinearProgressIndicatorSpec) this.f33891a));
        setProgressDrawable(C3574e.m15573u(getContext(), (LinearProgressIndicatorSpec) this.f33891a));
    }

    public int getIndeterminateAnimationType() {
        return ((LinearProgressIndicatorSpec) this.f33891a).f33914g;
    }

    public int getIndicatorDirection() {
        return ((LinearProgressIndicatorSpec) this.f33891a).f33915h;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: o */
    public void mo39330o(int i11, boolean z11) {
        AbstractC3571b abstractC3571b = this.f33891a;
        if (abstractC3571b != null && ((LinearProgressIndicatorSpec) abstractC3571b).f33914g == 0 && isIndeterminate()) {
            return;
        }
        super.mo39330o(i11, z11);
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        AbstractC3571b abstractC3571b = this.f33891a;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) abstractC3571b;
        boolean z12 = true;
        if (((LinearProgressIndicatorSpec) abstractC3571b).f33915h != 1 && ((ViewCompat.m7209H(this) != 1 || ((LinearProgressIndicatorSpec) this.f33891a).f33915h != 2) && (ViewCompat.m7209H(this) != 0 || ((LinearProgressIndicatorSpec) this.f33891a).f33915h != 3))) {
            z12 = false;
        }
        linearProgressIndicatorSpec.f33916i = z12;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        int paddingLeft = i11 - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i12 - (getPaddingTop() + getPaddingBottom());
        C3578i indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        C3574e progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public LinearProgressIndicatorSpec mo39324i(Context context, AttributeSet attributeSet) {
        return new LinearProgressIndicatorSpec(context, attributeSet);
    }

    public void setIndeterminateAnimationType(int i11) {
        if (((LinearProgressIndicatorSpec) this.f33891a).f33914g == i11) {
            return;
        }
        if (m39332q() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        AbstractC3571b abstractC3571b = this.f33891a;
        ((LinearProgressIndicatorSpec) abstractC3571b).f33914g = i11;
        ((LinearProgressIndicatorSpec) abstractC3571b).mo15538e();
        if (i11 == 0) {
            getIndeterminateDrawable().setAnimatorDelegate(new C3580k((LinearProgressIndicatorSpec) this.f33891a));
        } else {
            getIndeterminateDrawable().setAnimatorDelegate(new C3581l(getContext(), (LinearProgressIndicatorSpec) this.f33891a));
        }
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(@NonNull int... iArr) {
        super.setIndicatorColor(iArr);
        ((LinearProgressIndicatorSpec) this.f33891a).mo15538e();
    }

    public void setIndicatorDirection(int i11) {
        AbstractC3571b abstractC3571b = this.f33891a;
        ((LinearProgressIndicatorSpec) abstractC3571b).f33915h = i11;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) abstractC3571b;
        boolean z11 = true;
        if (i11 != 1 && ((ViewCompat.m7209H(this) != 1 || ((LinearProgressIndicatorSpec) this.f33891a).f33915h != 2) && (ViewCompat.m7209H(this) != 0 || i11 != 3))) {
            z11 = false;
        }
        linearProgressIndicatorSpec.f33916i = z11;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i11) {
        super.setTrackCornerRadius(i11);
        ((LinearProgressIndicatorSpec) this.f33891a).mo15538e();
        invalidate();
    }

    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11, f33913p);
        m39335s();
    }
}
