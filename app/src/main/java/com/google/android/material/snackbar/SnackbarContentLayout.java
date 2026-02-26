package com.google.android.material.snackbar;

import a20.AbstractC0078i;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import i20.InterfaceC15295a;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17639g;
import l10.AbstractC18834a;
import t10.AbstractC21671a;

@RestrictTo
/* loaded from: classes5.dex */
public class SnackbarContentLayout extends LinearLayout implements InterfaceC15295a {

    /* renamed from: a */
    public TextView f34325a;

    /* renamed from: b */
    public Button f34326b;

    /* renamed from: c */
    public final TimeInterpolator f34327c;

    /* renamed from: d */
    public int f34328d;

    public SnackbarContentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34327c = AbstractC0078i.m218g(context, AbstractC17635c.f50853V, AbstractC18834a.f54914b);
    }

    /* renamed from: d */
    public static void m39849d(View view, int i11, int i12) {
        if (ViewCompat.m7263f0(view)) {
            ViewCompat.m7234T0(view, ViewCompat.m7221N(view), i11, ViewCompat.m7219M(view), i12);
        } else {
            view.setPadding(view.getPaddingLeft(), i11, view.getPaddingRight(), i12);
        }
    }

    @Override // i20.InterfaceC15295a
    /* renamed from: a */
    public void mo39850a(int i11, int i12) {
        this.f34325a.setAlpha(0.0f);
        long j11 = i12;
        long j12 = i11;
        this.f34325a.animate().alpha(1.0f).setDuration(j11).setInterpolator(this.f34327c).setStartDelay(j12).start();
        if (this.f34326b.getVisibility() == 0) {
            this.f34326b.setAlpha(0.0f);
            this.f34326b.animate().alpha(1.0f).setDuration(j11).setInterpolator(this.f34327c).setStartDelay(j12).start();
        }
    }

    @Override // i20.InterfaceC15295a
    /* renamed from: b */
    public void mo39851b(int i11, int i12) {
        this.f34325a.setAlpha(1.0f);
        long j11 = i12;
        long j12 = i11;
        this.f34325a.animate().alpha(0.0f).setDuration(j11).setInterpolator(this.f34327c).setStartDelay(j12).start();
        if (this.f34326b.getVisibility() == 0) {
            this.f34326b.setAlpha(1.0f);
            this.f34326b.animate().alpha(0.0f).setDuration(j11).setInterpolator(this.f34327c).setStartDelay(j12).start();
        }
    }

    /* renamed from: c */
    public void m39852c(float f11) {
        if (f11 != 1.0f) {
            this.f34326b.setTextColor(AbstractC21671a.m69426k(AbstractC21671a.m69419d(this, AbstractC17635c.f50894s), this.f34326b.getCurrentTextColor(), f11));
        }
    }

    /* renamed from: e */
    public final boolean m39853e(int i11, int i12, int i13) {
        boolean z11;
        if (i11 != getOrientation()) {
            setOrientation(i11);
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f34325a.getPaddingTop() == i12 && this.f34325a.getPaddingBottom() == i13) {
            return z11;
        }
        m39849d(this.f34325a, i12, i13);
        return true;
    }

    public Button getActionView() {
        return this.f34326b;
    }

    public TextView getMessageView() {
        return this.f34325a;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f34325a = (TextView) findViewById(AbstractC17639g.f51088l0);
        this.f34326b = (Button) findViewById(AbstractC17639g.f51086k0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) throws Resources.NotFoundException {
        super.onMeasure(i11, i12);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(AbstractC17637e.f51000n);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(AbstractC17637e.f50998m);
        Layout layout = this.f34325a.getLayout();
        boolean z11 = layout != null && layout.getLineCount() > 1;
        if (!z11 || this.f34328d <= 0 || this.f34326b.getMeasuredWidth() <= this.f34328d) {
            if (!z11) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m39853e(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m39853e(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i11, i12);
    }

    public void setMaxInlineActionWidth(int i11) {
        this.f34328d = i11;
    }
}
