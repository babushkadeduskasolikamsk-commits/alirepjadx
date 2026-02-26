package com.alibaba.felin.core.text;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatTextView;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class AutoResizeTextView extends AppCompatTextView {

    /* renamed from: h */
    public final RectF f15245h;

    /* renamed from: i */
    public final InterfaceC4387b f15246i;

    /* renamed from: j */
    public float f15247j;

    /* renamed from: k */
    public float f15248k;

    /* renamed from: l */
    public float f15249l;

    /* renamed from: m */
    public float f15250m;

    /* renamed from: n */
    public int f15251n;

    /* renamed from: o */
    public int f15252o;

    /* renamed from: p */
    public boolean f15253p;

    /* renamed from: q */
    public TextPaint f15254q;

    /* renamed from: com.alibaba.felin.core.text.AutoResizeTextView$a */
    public class C4386a implements InterfaceC4387b {

        /* renamed from: a */
        public final RectF f15255a = new RectF();

        public C4386a() {
        }

        @Override // com.alibaba.felin.core.text.AutoResizeTextView.InterfaceC4387b
        /* renamed from: a */
        public int mo18387a(int i11, RectF rectF) {
            AutoResizeTextView.this.f15254q.setTextSize(i11);
            TransformationMethod transformationMethod = AutoResizeTextView.this.getTransformationMethod();
            String string = transformationMethod != null ? transformationMethod.getTransformation(AutoResizeTextView.this.getText(), AutoResizeTextView.this).toString() : AutoResizeTextView.this.getText().toString();
            if (AutoResizeTextView.this.getMaxLines() == 1) {
                this.f15255a.bottom = AutoResizeTextView.this.f15254q.getFontSpacing();
                this.f15255a.right = AutoResizeTextView.this.f15254q.measureText(string);
            } else {
                StaticLayout staticLayout = new StaticLayout(string, AutoResizeTextView.this.f15254q, AutoResizeTextView.this.f15251n, Layout.Alignment.ALIGN_NORMAL, AutoResizeTextView.this.f15248k, AutoResizeTextView.this.f15249l, true);
                if (AutoResizeTextView.this.getMaxLines() != -1 && staticLayout.getLineCount() > AutoResizeTextView.this.getMaxLines()) {
                    return 1;
                }
                this.f15255a.bottom = staticLayout.getHeight();
                int lineCount = staticLayout.getLineCount();
                int lineRight = -1;
                for (int i12 = 0; i12 < lineCount; i12++) {
                    int lineEnd = staticLayout.getLineEnd(i12);
                    if (i12 < lineCount - 1 && lineEnd > 0 && lineEnd <= string.length() && !AutoResizeTextView.this.m18385w(string.charAt(lineEnd - 1), ' ')) {
                        return 1;
                    }
                    if (lineRight < staticLayout.getLineRight(i12) - staticLayout.getLineLeft(i12)) {
                        lineRight = ((int) staticLayout.getLineRight(i12)) - ((int) staticLayout.getLineLeft(i12));
                    }
                }
                this.f15255a.right = lineRight;
            }
            this.f15255a.offsetTo(0.0f, 0.0f);
            return rectF.contains(this.f15255a) ? -1 : 1;
        }
    }

    /* renamed from: com.alibaba.felin.core.text.AutoResizeTextView$b */
    public interface InterfaceC4387b {
        /* renamed from: a */
        int mo18387a(int i11, RectF rectF);
    }

    public AutoResizeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public int getMaxLines() {
        return this.f15252o;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 == i13 && i12 == i14) {
            return;
        }
        m18383u();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        super.onTextChanged(charSequence, i11, i12, i13);
        m18383u();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setAllCaps(boolean z11) {
        super.setAllCaps(z11);
        m18383u();
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f11, float f12) {
        super.setLineSpacing(f11, f12);
        this.f15248k = f12;
        this.f15249l = f11;
    }

    @Override // android.widget.TextView
    public void setLines(int i11) {
        super.setLines(i11);
        this.f15252o = i11;
        m18383u();
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i11) {
        super.setMaxLines(i11);
        this.f15252o = i11;
        m18383u();
    }

    public void setMinTextSize(float f11) {
        this.f15250m = f11;
        m18383u();
    }

    @Override // android.widget.TextView
    public void setSingleLine() {
        super.setSingleLine();
        this.f15252o = 1;
        m18383u();
    }

    @Override // android.widget.TextView
    public void setTextSize(float f11) {
        this.f15247j = f11;
        m18383u();
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        super.setTypeface(typeface);
        m18383u();
    }

    /* renamed from: u */
    public final void m18383u() {
        if (this.f15253p) {
            int i11 = (int) this.f15250m;
            int measuredHeight = (getMeasuredHeight() - getCompoundPaddingBottom()) - getCompoundPaddingTop();
            int measuredWidth = (getMeasuredWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
            this.f15251n = measuredWidth;
            if (measuredWidth <= 0) {
                return;
            }
            this.f15254q = new TextPaint(getPaint());
            RectF rectF = this.f15245h;
            rectF.right = this.f15251n;
            rectF.bottom = measuredHeight;
            m18386x(i11);
        }
    }

    /* renamed from: v */
    public final int m18384v(int i11, int i12, InterfaceC4387b interfaceC4387b, RectF rectF) {
        int i13 = i12 - 1;
        int i14 = i11;
        while (i11 <= i13) {
            i14 = (i11 + i13) >>> 1;
            int iMo18387a = interfaceC4387b.mo18387a(i14, rectF);
            if (iMo18387a >= 0) {
                if (iMo18387a <= 0) {
                    break;
                }
                i14--;
                i13 = i14;
            } else {
                int i15 = i14 + 1;
                i14 = i11;
                i11 = i15;
            }
        }
        return i14;
    }

    /* renamed from: w */
    public boolean m18385w(char c11, char c12) {
        return c11 == ' ' || c11 == '-';
    }

    /* renamed from: x */
    public final void m18386x(int i11) {
        int iM18384v = m18384v(i11, (int) this.f15247j, this.f15246i, this.f15245h);
        float f11 = iM18384v;
        float f12 = this.f15247j;
        if (f11 > f12) {
            iM18384v = (int) f12;
        }
        super.setTextSize(0, iM18384v);
    }

    public AutoResizeTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15245h = new RectF();
        this.f15248k = 1.0f;
        this.f15249l = 0.0f;
        this.f15253p = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64811z);
        float dimension = 12.0f;
        if (typedArrayObtainStyledAttributes != null) {
            dimension = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64472A, 12.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f15250m = TypedValue.applyDimension(2, dimension, getResources().getDisplayMetrics());
        this.f15247j = getTextSize();
        this.f15254q = new TextPaint(getPaint());
        if (this.f15252o == 0) {
            this.f15252o = -1;
        }
        this.f15246i = new C4386a();
        this.f15253p = true;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int i11, float f11) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        this.f15247j = TypedValue.applyDimension(i11, f11, resources.getDisplayMetrics());
        m18383u();
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z11) {
        super.setSingleLine(z11);
        if (z11) {
            this.f15252o = 1;
        } else {
            this.f15252o = -1;
        }
        m18383u();
    }
}
