package com.alibaba.felin.core.snackbar;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.p125uc.webview.export.extension.UCCore;
import p620t9.AbstractC21812e;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21816i;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class FelinTopSnackbar$SnackbarLayout extends LinearLayout {

    /* renamed from: a */
    public TextView f15075a;

    /* renamed from: b */
    public Button f15076b;

    /* renamed from: c */
    public int f15077c;

    /* renamed from: d */
    public int f15078d;

    /* renamed from: com.alibaba.felin.core.snackbar.FelinTopSnackbar$SnackbarLayout$a */
    public interface InterfaceC4370a {
    }

    /* renamed from: com.alibaba.felin.core.snackbar.FelinTopSnackbar$SnackbarLayout$b */
    public interface InterfaceC4371b {
    }

    public FelinTopSnackbar$SnackbarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64512F4);
        this.f15077c = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64519G4, -1);
        this.f15078d = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64533I4, -1);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC21819l.f64526H4)) {
            ViewCompat.m7214J0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64526H4, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        setClickable(true);
        LayoutInflater.from(context).inflate(AbstractC21816i.f64450i, this);
        ViewCompat.m7200C0(this, 1);
    }

    /* renamed from: a */
    public static void m18310a(View view, int i11, int i12) {
        if (ViewCompat.m7263f0(view)) {
            ViewCompat.m7234T0(view, ViewCompat.m7221N(view), i11, ViewCompat.m7219M(view), i12);
        } else {
            view.setPadding(view.getPaddingLeft(), i11, view.getPaddingRight(), i12);
        }
    }

    /* renamed from: b */
    public final boolean m18311b(int i11, int i12, int i13) {
        boolean z11;
        if (i11 != getOrientation()) {
            setOrientation(i11);
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f15075a.getPaddingTop() == i12 && this.f15075a.getPaddingBottom() == i13) {
            return z11;
        }
        m18310a(this.f15075a, i12, i13);
        return true;
    }

    public Button getActionView() {
        return this.f15076b;
    }

    public TextView getMessageView() {
        return this.f15075a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f15075a = (TextView) findViewById(AbstractC21814g.f64397G);
        this.f15076b = (Button) findViewById(AbstractC21814g.f64396F);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) throws Resources.NotFoundException {
        super.onMeasure(i11, i12);
        if (this.f15077c > 0) {
            int measuredWidth = getMeasuredWidth();
            int i13 = this.f15077c;
            if (measuredWidth > i13) {
                i11 = View.MeasureSpec.makeMeasureSpec(i13, UCCore.VERIFY_POLICY_QUICK);
                super.onMeasure(i11, i12);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(AbstractC21812e.f64370x);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(AbstractC21812e.f64369w);
        boolean z11 = this.f15075a.getLayout().getLineCount() > 1;
        if (!z11 || this.f15078d <= 0 || this.f15076b.getMeasuredWidth() <= this.f15078d) {
            if (!z11) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m18311b(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m18311b(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i11, i12);
    }

    public void setOnAttachStateChangeListener(InterfaceC4370a interfaceC4370a) {
    }

    public void setOnLayoutChangeListener(InterfaceC4371b interfaceC4371b) {
    }
}
