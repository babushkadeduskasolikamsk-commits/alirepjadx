package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import p352k2.AbstractC17649d;

/* loaded from: classes3.dex */
public class Constraints extends ViewGroup {

    /* renamed from: a */
    public C1496a f5769a;

    public Constraints(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m6420c(attributeSet);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1495a generateDefaultLayoutParams() {
        return new C1495a(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1495a generateLayoutParams(AttributeSet attributeSet) {
        return new C1495a(getContext(), attributeSet);
    }

    /* renamed from: c */
    public final void m6420c(AttributeSet attributeSet) {
    }

    public C1496a getConstraintSet() {
        if (this.f5769a == null) {
            this.f5769a = new C1496a();
        }
        this.f5769a.m6446k(this);
        return this.f5769a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.C1493b(layoutParams);
    }

    /* renamed from: androidx.constraintlayout.widget.Constraints$a */
    public static class C1495a extends ConstraintLayout.C1493b {

        /* renamed from: A0 */
        public float f5770A0;

        /* renamed from: B0 */
        public float f5771B0;

        /* renamed from: p0 */
        public float f5772p0;

        /* renamed from: q0 */
        public boolean f5773q0;

        /* renamed from: r0 */
        public float f5774r0;

        /* renamed from: s0 */
        public float f5775s0;

        /* renamed from: t0 */
        public float f5776t0;

        /* renamed from: u0 */
        public float f5777u0;

        /* renamed from: v0 */
        public float f5778v0;

        /* renamed from: w0 */
        public float f5779w0;

        /* renamed from: x0 */
        public float f5780x0;

        /* renamed from: y0 */
        public float f5781y0;

        /* renamed from: z0 */
        public float f5782z0;

        public C1495a(int i11, int i12) {
            super(i11, i12);
            this.f5772p0 = 1.0f;
            this.f5773q0 = false;
            this.f5774r0 = 0.0f;
            this.f5775s0 = 0.0f;
            this.f5776t0 = 0.0f;
            this.f5777u0 = 0.0f;
            this.f5778v0 = 1.0f;
            this.f5779w0 = 1.0f;
            this.f5780x0 = 0.0f;
            this.f5781y0 = 0.0f;
            this.f5782z0 = 0.0f;
            this.f5770A0 = 0.0f;
            this.f5771B0 = 0.0f;
        }

        public C1495a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5772p0 = 1.0f;
            this.f5773q0 = false;
            this.f5774r0 = 0.0f;
            this.f5775s0 = 0.0f;
            this.f5776t0 = 0.0f;
            this.f5777u0 = 0.0f;
            this.f5778v0 = 1.0f;
            this.f5779w0 = 1.0f;
            this.f5780x0 = 0.0f;
            this.f5781y0 = 0.0f;
            this.f5782z0 = 0.0f;
            this.f5770A0 = 0.0f;
            this.f5771B0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17649d.f52116Q2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52123R2) {
                    this.f5772p0 = typedArrayObtainStyledAttributes.getFloat(index, this.f5772p0);
                } else if (index == AbstractC17649d.f52203c3) {
                    this.f5774r0 = typedArrayObtainStyledAttributes.getFloat(index, this.f5774r0);
                    this.f5773q0 = true;
                } else if (index == AbstractC17649d.f52179Z2) {
                    this.f5776t0 = typedArrayObtainStyledAttributes.getFloat(index, this.f5776t0);
                } else if (index == AbstractC17649d.f52187a3) {
                    this.f5777u0 = typedArrayObtainStyledAttributes.getFloat(index, this.f5777u0);
                } else if (index == AbstractC17649d.f52172Y2) {
                    this.f5775s0 = typedArrayObtainStyledAttributes.getFloat(index, this.f5775s0);
                } else if (index == AbstractC17649d.f52158W2) {
                    this.f5778v0 = typedArrayObtainStyledAttributes.getFloat(index, this.f5778v0);
                } else if (index == AbstractC17649d.f52165X2) {
                    this.f5779w0 = typedArrayObtainStyledAttributes.getFloat(index, this.f5779w0);
                } else if (index == AbstractC17649d.f52130S2) {
                    this.f5780x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f5780x0);
                } else if (index == AbstractC17649d.f52137T2) {
                    this.f5781y0 = typedArrayObtainStyledAttributes.getFloat(index, this.f5781y0);
                } else if (index == AbstractC17649d.f52144U2) {
                    this.f5782z0 = typedArrayObtainStyledAttributes.getFloat(index, this.f5782z0);
                } else if (index == AbstractC17649d.f52151V2) {
                    this.f5770A0 = typedArrayObtainStyledAttributes.getFloat(index, this.f5770A0);
                } else if (index == AbstractC17649d.f52195b3) {
                    this.f5771B0 = typedArrayObtainStyledAttributes.getFloat(index, this.f5771B0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
