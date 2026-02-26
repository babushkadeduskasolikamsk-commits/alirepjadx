package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import com.google.android.material.timepicker.ClockHandView;
import com.p125uc.webview.export.extension.UCCore;
import d20.AbstractC13952c;
import java.util.Arrays;
import k10.AbstractC17635c;
import k10.AbstractC17636d;
import k10.AbstractC17637e;
import k10.AbstractC17639g;
import k10.AbstractC17641i;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import p007a3.C0105y;
import p404m0.AbstractC19008a;

/* loaded from: classes5.dex */
class ClockFaceView extends RadialViewGroup implements ClockHandView.InterfaceC11108b {

    /* renamed from: A */
    public final ClockHandView f34677A;

    /* renamed from: B */
    public final Rect f34678B;

    /* renamed from: C */
    public final RectF f34679C;

    /* renamed from: D */
    public final Rect f34680D;

    /* renamed from: E */
    public final SparseArray f34681E;

    /* renamed from: F */
    public final C1665a f34682F;

    /* renamed from: G */
    public final int[] f34683G;

    /* renamed from: H */
    public final float[] f34684H;

    /* renamed from: I */
    public final int f34685I;

    /* renamed from: J */
    public final int f34686J;

    /* renamed from: K */
    public final int f34687K;

    /* renamed from: L */
    public final int f34688L;

    /* renamed from: M */
    public String[] f34689M;

    /* renamed from: N */
    public float f34690N;

    /* renamed from: O */
    public final ColorStateList f34691O;

    /* renamed from: com.google.android.material.timepicker.ClockFaceView$a */
    public class ViewTreeObserverOnPreDrawListenerC11105a implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC11105a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.mo40319E(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f34677A.m40335i()) - ClockFaceView.this.f34685I);
            return true;
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockFaceView$b */
    public class C11106b extends C1665a {
        public C11106b() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            int iIntValue = ((Integer) view.getTag(AbstractC17639g.f51099r)).intValue();
            if (iIntValue > 0) {
                c0105y.m295S0((View) ClockFaceView.this.f34681E.get(iIntValue - 1));
            }
            c0105y.m336r0(C0105y.g.m367a(0, 1, iIntValue, 1, false, view.isSelected()));
            c0105y.m333p0(true);
            c0105y.m307b(C0105y.a.f179i);
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: j */
        public boolean mo7534j(View view, int i11, Bundle bundle) {
            if (i11 != 16) {
                return super.mo7534j(view, i11, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f34678B);
            float fCenterX = ClockFaceView.this.f34678B.centerX();
            float fCenterY = ClockFaceView.this.f34678B.centerY();
            ClockFaceView.this.f34677A.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.f34677A.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50840I);
    }

    /* renamed from: P */
    public static float m40318P(float f11, float f12, float f13) {
        return Math.max(Math.max(f11, f12), f13);
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    /* renamed from: E */
    public void mo40319E(int i11) {
        if (i11 != m40347D()) {
            super.mo40319E(i11);
            this.f34677A.m40338l(m40347D());
        }
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    /* renamed from: G */
    public void mo40320G() {
        super.mo40320G();
        for (int i11 = 0; i11 < this.f34681E.size(); i11++) {
            ((TextView) this.f34681E.get(i11)).setVisibility(0);
        }
    }

    /* renamed from: M */
    public final void m40321M() {
        RectF rectFM40331e = this.f34677A.m40331e();
        TextView textViewM40323O = m40323O(rectFM40331e);
        for (int i11 = 0; i11 < this.f34681E.size(); i11++) {
            TextView textView = (TextView) this.f34681E.get(i11);
            if (textView != null) {
                textView.setSelected(textView == textViewM40323O);
                textView.getPaint().setShader(m40322N(rectFM40331e, textView));
                textView.invalidate();
            }
        }
    }

    /* renamed from: N */
    public final RadialGradient m40322N(RectF rectF, TextView textView) {
        textView.getHitRect(this.f34678B);
        this.f34679C.set(this.f34678B);
        textView.getLineBounds(0, this.f34680D);
        RectF rectF2 = this.f34679C;
        Rect rect = this.f34680D;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f34679C)) {
            return new RadialGradient(rectF.centerX() - this.f34679C.left, rectF.centerY() - this.f34679C.top, rectF.width() * 0.5f, this.f34683G, this.f34684H, Shader.TileMode.CLAMP);
        }
        return null;
    }

    /* renamed from: O */
    public final TextView m40323O(RectF rectF) {
        float f11 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i11 = 0; i11 < this.f34681E.size(); i11++) {
            TextView textView2 = (TextView) this.f34681E.get(i11);
            if (textView2 != null) {
                textView2.getHitRect(this.f34678B);
                this.f34679C.set(this.f34678B);
                this.f34679C.union(rectF);
                float fWidth = this.f34679C.width() * this.f34679C.height();
                if (fWidth < f11) {
                    textView = textView2;
                    f11 = fWidth;
                }
            }
        }
        return textView;
    }

    /* renamed from: Q */
    public void m40324Q(String[] strArr, int i11) {
        this.f34689M = strArr;
        m40325R(i11);
    }

    /* renamed from: R */
    public final void m40325R(int i11) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f34681E.size();
        boolean z11 = false;
        for (int i12 = 0; i12 < Math.max(this.f34689M.length, size); i12++) {
            TextView textView = (TextView) this.f34681E.get(i12);
            if (i12 >= this.f34689M.length) {
                removeView(textView);
                this.f34681E.remove(i12);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(AbstractC17641i.f51141o, (ViewGroup) this, false);
                    this.f34681E.put(i12, textView);
                    addView(textView);
                }
                textView.setText(this.f34689M[i12]);
                textView.setTag(AbstractC17639g.f51099r, Integer.valueOf(i12));
                int i13 = (i12 / 12) + 1;
                textView.setTag(AbstractC17639g.f51089m, Integer.valueOf(i13));
                if (i13 > 1) {
                    z11 = true;
                }
                ViewCompat.m7196A0(textView, this.f34682F);
                textView.setTextColor(this.f34691O);
                if (i11 != 0) {
                    textView.setContentDescription(getResources().getString(i11, this.f34689M[i12]));
                }
            }
        }
        this.f34677A.m40342p(z11);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.InterfaceC11108b
    /* renamed from: b */
    public void mo40326b(float f11, boolean z11) {
        if (Math.abs(this.f34690N - f11) > 0.001f) {
            this.f34690N = f11;
            m40321M();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C0105y.m252W0(accessibilityNodeInfo).m335q0(C0105y.f.m366b(1, this.f34689M.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        m40321M();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iM40318P = (int) (this.f34688L / m40318P(this.f34686J / displayMetrics.heightPixels, this.f34687K / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iM40318P, UCCore.VERIFY_POLICY_QUICK);
        setMeasuredDimension(iM40318P, iM40318P);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f34678B = new Rect();
        this.f34679C = new RectF();
        this.f34680D = new Rect();
        this.f34681E = new SparseArray();
        this.f34684H = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51877t2, i11, AbstractC17644l.f51221Q);
        Resources resources = getResources();
        ColorStateList colorStateListM49397a = AbstractC13952c.m49397a(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51905v2);
        this.f34691O = colorStateListM49397a;
        LayoutInflater.from(context).inflate(AbstractC17641i.f51142p, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(AbstractC17639g.f51087l);
        this.f34677A = clockHandView;
        this.f34685I = resources.getDimensionPixelSize(AbstractC17637e.f50963V);
        int colorForState = colorStateListM49397a.getColorForState(new int[]{R.attr.state_selected}, colorStateListM49397a.getDefaultColor());
        this.f34683G = new int[]{colorForState, colorForState, colorStateListM49397a.getDefaultColor()};
        clockHandView.m40328b(this);
        int defaultColor = AbstractC19008a.m60965a(context, AbstractC17636d.f50916l).getDefaultColor();
        ColorStateList colorStateListM49397a2 = AbstractC13952c.m49397a(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51891u2);
        setBackgroundColor(colorStateListM49397a2 != null ? colorStateListM49397a2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC11105a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f34682F = new C11106b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        m40324Q(strArr, 0);
        this.f34686J = resources.getDimensionPixelSize(AbstractC17637e.f50993j0);
        this.f34687K = resources.getDimensionPixelSize(AbstractC17637e.f50995k0);
        this.f34688L = resources.getDimensionPixelSize(AbstractC17637e.f50967X);
    }
}
