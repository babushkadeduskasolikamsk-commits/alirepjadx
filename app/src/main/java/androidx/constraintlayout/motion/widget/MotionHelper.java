package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import p352k2.AbstractC17649d;

/* loaded from: classes3.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.InterfaceC1435i {

    /* renamed from: j */
    public boolean f4895j;

    /* renamed from: k */
    public boolean f4896k;

    /* renamed from: l */
    public float f4897l;

    /* renamed from: m */
    public View[] f4898m;

    public MotionHelper(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f4895j = false;
        this.f4896k = false;
        mo5641n(attributeSet);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC1435i
    /* renamed from: a */
    public void mo5650a(MotionLayout motionLayout, int i11, int i12, float f11) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC1435i
    /* renamed from: b */
    public void mo5651b(MotionLayout motionLayout, int i11) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC1435i
    /* renamed from: c */
    public void mo5652c(MotionLayout motionLayout, int i11, int i12) {
    }

    public float getProgress() {
        return this.f4897l;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo5641n(AttributeSet attributeSet) {
        super.mo5641n(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC17649d.f52221e5);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52237g5) {
                    this.f4895j = typedArrayObtainStyledAttributes.getBoolean(index, this.f4895j);
                } else if (index == AbstractC17649d.f52229f5) {
                    this.f4896k = typedArrayObtainStyledAttributes.getBoolean(index, this.f4896k);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f11) {
        this.f4897l = f11;
        int i11 = 0;
        if (this.f5661b > 0) {
            this.f4898m = m6389m((ConstraintLayout) getParent());
            while (i11 < this.f5661b) {
                m5655z(this.f4898m[i11], f11);
                i11++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i11 < childCount) {
            View childAt = viewGroup.getChildAt(i11);
            if (!(childAt instanceof MotionHelper)) {
                m5655z(childAt, f11);
            }
            i11++;
        }
    }

    /* renamed from: x */
    public boolean m5653x() {
        return this.f4896k;
    }

    /* renamed from: y */
    public boolean m5654y() {
        return this.f4895j;
    }

    /* renamed from: z */
    public void m5655z(View view, float f11) {
    }
}
