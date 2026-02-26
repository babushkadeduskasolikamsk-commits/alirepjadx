package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import p352k2.AbstractC17649d;

/* loaded from: classes3.dex */
public class Layer extends ConstraintHelper {

    /* renamed from: A */
    public boolean f4877A;

    /* renamed from: j */
    public float f4878j;

    /* renamed from: k */
    public float f4879k;

    /* renamed from: l */
    public float f4880l;

    /* renamed from: m */
    public ConstraintLayout f4881m;

    /* renamed from: n */
    public float f4882n;

    /* renamed from: o */
    public float f4883o;

    /* renamed from: p */
    public float f4884p;

    /* renamed from: q */
    public float f4885q;

    /* renamed from: r */
    public float f4886r;

    /* renamed from: s */
    public float f4887s;

    /* renamed from: t */
    public float f4888t;

    /* renamed from: u */
    public float f4889u;

    /* renamed from: v */
    public boolean f4890v;

    /* renamed from: w */
    public View[] f4891w;

    /* renamed from: x */
    public float f4892x;

    /* renamed from: y */
    public float f4893y;

    /* renamed from: z */
    public boolean f4894z;

    public Layer(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f4878j = Float.NaN;
        this.f4879k = Float.NaN;
        this.f4880l = Float.NaN;
        this.f4882n = 1.0f;
        this.f4883o = 1.0f;
        this.f4884p = Float.NaN;
        this.f4885q = Float.NaN;
        this.f4886r = Float.NaN;
        this.f4887s = Float.NaN;
        this.f4888t = Float.NaN;
        this.f4889u = Float.NaN;
        this.f4890v = true;
        this.f4891w = null;
        this.f4892x = 0.0f;
        this.f4893y = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo5641n(AttributeSet attributeSet) {
        super.mo5641n(attributeSet);
        this.f5664e = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC17649d.f52185a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52241h1) {
                    this.f4894z = true;
                } else if (index == AbstractC17649d.f52297o1) {
                    this.f4877A = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f4881m = (ConstraintLayout) getParent();
        if (this.f4894z || this.f4877A) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i11 = 0; i11 < this.f5661b; i11++) {
                View viewM6402l = this.f4881m.m6402l(this.f5660a[i11]);
                if (viewM6402l != null) {
                    if (this.f4894z) {
                        viewM6402l.setVisibility(visibility);
                    }
                    if (this.f4877A && elevation > 0.0f) {
                        viewM6402l.setTranslationZ(viewM6402l.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: r */
    public void mo5645r(ConstraintLayout constraintLayout) {
        m5648y();
        this.f4884p = Float.NaN;
        this.f4885q = Float.NaN;
        ConstraintWidget constraintWidgetM6414b = ((ConstraintLayout.C1493b) getLayoutParams()).m6414b();
        constraintWidgetM6414b.m6090Y0(0);
        constraintWidgetM6414b.m6145z0(0);
        m5647x();
        layout(((int) this.f4888t) - getPaddingLeft(), ((int) this.f4889u) - getPaddingTop(), ((int) this.f4886r) + getPaddingRight(), ((int) this.f4887s) + getPaddingBottom());
        m5649z();
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        m6384h();
    }

    @Override // android.view.View
    public void setPivotX(float f11) {
        this.f4878j = f11;
        m5649z();
    }

    @Override // android.view.View
    public void setPivotY(float f11) {
        this.f4879k = f11;
        m5649z();
    }

    @Override // android.view.View
    public void setRotation(float f11) {
        this.f4880l = f11;
        m5649z();
    }

    @Override // android.view.View
    public void setScaleX(float f11) {
        this.f4882n = f11;
        m5649z();
    }

    @Override // android.view.View
    public void setScaleY(float f11) {
        this.f4883o = f11;
        m5649z();
    }

    @Override // android.view.View
    public void setTranslationX(float f11) {
        this.f4892x = f11;
        m5649z();
    }

    @Override // android.view.View
    public void setTranslationY(float f11) {
        this.f4893y = f11;
        m5649z();
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        m6384h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: t */
    public void mo5646t(ConstraintLayout constraintLayout) {
        this.f4881m = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f4880l = rotation;
        } else {
            if (Float.isNaN(this.f4880l)) {
                return;
            }
            this.f4880l = rotation;
        }
    }

    /* renamed from: x */
    public void m5647x() {
        if (this.f4881m == null) {
            return;
        }
        if (this.f4890v || Float.isNaN(this.f4884p) || Float.isNaN(this.f4885q)) {
            if (!Float.isNaN(this.f4878j) && !Float.isNaN(this.f4879k)) {
                this.f4885q = this.f4879k;
                this.f4884p = this.f4878j;
                return;
            }
            View[] viewArrM6389m = m6389m(this.f4881m);
            int left = viewArrM6389m[0].getLeft();
            int top = viewArrM6389m[0].getTop();
            int right = viewArrM6389m[0].getRight();
            int bottom = viewArrM6389m[0].getBottom();
            for (int i11 = 0; i11 < this.f5661b; i11++) {
                View view = viewArrM6389m[i11];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.f4886r = right;
            this.f4887s = bottom;
            this.f4888t = left;
            this.f4889u = top;
            if (Float.isNaN(this.f4878j)) {
                this.f4884p = (left + right) / 2;
            } else {
                this.f4884p = this.f4878j;
            }
            if (Float.isNaN(this.f4879k)) {
                this.f4885q = (top + bottom) / 2;
            } else {
                this.f4885q = this.f4879k;
            }
        }
    }

    /* renamed from: y */
    public final void m5648y() {
        int i11;
        if (this.f4881m == null || (i11 = this.f5661b) == 0) {
            return;
        }
        View[] viewArr = this.f4891w;
        if (viewArr == null || viewArr.length != i11) {
            this.f4891w = new View[i11];
        }
        for (int i12 = 0; i12 < this.f5661b; i12++) {
            this.f4891w[i12] = this.f4881m.m6402l(this.f5660a[i12]);
        }
    }

    /* renamed from: z */
    public final void m5649z() {
        if (this.f4881m == null) {
            return;
        }
        if (this.f4891w == null) {
            m5648y();
        }
        m5647x();
        double radians = Float.isNaN(this.f4880l) ? 0.0d : Math.toRadians(this.f4880l);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f11 = this.f4882n;
        float f12 = f11 * fCos;
        float f13 = this.f4883o;
        float f14 = (-f13) * fSin;
        float f15 = f11 * fSin;
        float f16 = f13 * fCos;
        for (int i11 = 0; i11 < this.f5661b; i11++) {
            View view = this.f4891w[i11];
            int left = (view.getLeft() + view.getRight()) / 2;
            int top = (view.getTop() + view.getBottom()) / 2;
            float f17 = left - this.f4884p;
            float f18 = top - this.f4885q;
            float f19 = (((f12 * f17) + (f14 * f18)) - f17) + this.f4892x;
            float f21 = (((f17 * f15) + (f16 * f18)) - f18) + this.f4893y;
            view.setTranslationX(f19);
            view.setTranslationY(f21);
            view.setScaleY(this.f4883o);
            view.setScaleX(this.f4882n);
            if (!Float.isNaN(this.f4880l)) {
                view.setRotation(this.f4880l);
            }
        }
    }
}
