package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import p352k2.AbstractC17649d;

/* loaded from: classes3.dex */
public class MotionTelltales extends MockView {

    /* renamed from: l */
    public Paint f5642l;

    /* renamed from: m */
    public MotionLayout f5643m;

    /* renamed from: n */
    public float[] f5644n;

    /* renamed from: o */
    public Matrix f5645o;

    /* renamed from: p */
    public int f5646p;

    /* renamed from: q */
    public int f5647q;

    /* renamed from: r */
    public float f5648r;

    public MotionTelltales(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f5642l = new Paint();
        this.f5644n = new float[2];
        this.f5645o = new Matrix();
        this.f5646p = 0;
        this.f5647q = -65281;
        this.f5648r = 0.25f;
        m6367a(context, attributeSet);
    }

    /* renamed from: a */
    public final void m6367a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17649d.f52325r5);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52333s5) {
                    this.f5647q = typedArrayObtainStyledAttributes.getColor(index, this.f5647q);
                } else if (index == AbstractC17649d.f52349u5) {
                    this.f5646p = typedArrayObtainStyledAttributes.getInt(index, this.f5646p);
                } else if (index == AbstractC17649d.f52341t5) {
                    this.f5648r = typedArrayObtainStyledAttributes.getFloat(index, this.f5648r);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f5642l.setColor(this.f5647q);
        this.f5642l.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.f5645o);
        if (this.f5643m == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.f5643m = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (int i11 = 0; i11 < 5; i11++) {
            float f11 = fArr[i11];
            for (int i12 = 0; i12 < 5; i12++) {
                float f12 = fArr[i12];
                this.f5643m.m5689g0(this, f12, f11, this.f5644n, this.f5646p);
                this.f5645o.mapVectors(this.f5644n);
                float f13 = width * f12;
                float f14 = height * f11;
                float[] fArr2 = this.f5644n;
                float f15 = fArr2[0];
                float f16 = this.f5648r;
                float f17 = f14 - (fArr2[1] * f16);
                this.f5645o.mapVectors(fArr2);
                canvas.drawLine(f13, f14, f13 - (f15 * f16), f17, this.f5642l);
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f5636f = charSequence.toString();
        requestLayout();
    }
}
