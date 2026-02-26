package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.solver.widgets.AbstractC1485h;
import androidx.constraintlayout.solver.widgets.C1482e;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import p319j2.C17384b;
import p352k2.AbstractC17649d;

/* loaded from: classes3.dex */
public class Flow extends VirtualLayout {

    /* renamed from: l */
    public C1482e f4876l;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo5641n(AttributeSet attributeSet) {
        super.mo5641n(attributeSet);
        this.f4876l = new C1482e();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC17649d.f52185a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52193b1) {
                    this.f4876l.m6307o2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC17649d.f52201c1) {
                    this.f4876l.m6350u1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC17649d.f52281m1) {
                    this.f4876l.m6355z1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC17649d.f52289n1) {
                    this.f4876l.m6352w1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC17649d.f52209d1) {
                    this.f4876l.m6353x1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC17649d.f52217e1) {
                    this.f4876l.m6335A1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC17649d.f52225f1) {
                    this.f4876l.m6354y1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC17649d.f52233g1) {
                    this.f4876l.m6351v1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC17649d.f52087M1) {
                    this.f4876l.m6312t2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC17649d.f52007C1) {
                    this.f4876l.m6300i2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC17649d.f52079L1) {
                    this.f4876l.m6311s2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC17649d.f52361w1) {
                    this.f4876l.m6294c2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC17649d.f52023E1) {
                    this.f4876l.m6302k2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC17649d.f52377y1) {
                    this.f4876l.m6296e2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC17649d.f52039G1) {
                    this.f4876l.m6304m2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC17649d.f51991A1) {
                    this.f4876l.m6298g2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC17649d.f52353v1) {
                    this.f4876l.m6293b2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC17649d.f52015D1) {
                    this.f4876l.m6301j2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC17649d.f52369x1) {
                    this.f4876l.m6295d2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC17649d.f52031F1) {
                    this.f4876l.m6303l2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC17649d.f52063J1) {
                    this.f4876l.m6309q2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC17649d.f52385z1) {
                    this.f4876l.m6297f2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == AbstractC17649d.f52055I1) {
                    this.f4876l.m6308p2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == AbstractC17649d.f51999B1) {
                    this.f4876l.m6299h2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC17649d.f52071K1) {
                    this.f4876l.m6310r2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC17649d.f52047H1) {
                    this.f4876l.m6305n2(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f5663d = this.f4876l;
        m6394w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    public void mo5642o(C1496a.a aVar, C17384b c17384b, ConstraintLayout.C1493b c1493b, SparseArray sparseArray) {
        super.mo5642o(aVar, c17384b, c1493b, sparseArray);
        if (c17384b instanceof C1482e) {
            C1482e c1482e = (C1482e) c17384b;
            int i11 = c1493b.f5711S;
            if (i11 != -1) {
                c1482e.m6307o2(i11);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onMeasure(int i11, int i12) {
        mo5644x(this.f4876l, i11, i12);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: q */
    public void mo5643q(ConstraintWidget constraintWidget, boolean z11) {
        this.f4876l.m6337g1(z11);
    }

    public void setFirstHorizontalBias(float f11) {
        this.f4876l.m6293b2(f11);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i11) {
        this.f4876l.m6294c2(i11);
        requestLayout();
    }

    public void setFirstVerticalBias(float f11) {
        this.f4876l.m6295d2(f11);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i11) {
        this.f4876l.m6296e2(i11);
        requestLayout();
    }

    public void setHorizontalAlign(int i11) {
        this.f4876l.m6297f2(i11);
        requestLayout();
    }

    public void setHorizontalBias(float f11) {
        this.f4876l.m6298g2(f11);
        requestLayout();
    }

    public void setHorizontalGap(int i11) {
        this.f4876l.m6299h2(i11);
        requestLayout();
    }

    public void setHorizontalStyle(int i11) {
        this.f4876l.m6300i2(i11);
        requestLayout();
    }

    public void setMaxElementsWrap(int i11) {
        this.f4876l.m6305n2(i11);
        requestLayout();
    }

    public void setOrientation(int i11) {
        this.f4876l.m6307o2(i11);
        requestLayout();
    }

    public void setPadding(int i11) {
        this.f4876l.m6350u1(i11);
        requestLayout();
    }

    public void setPaddingBottom(int i11) {
        this.f4876l.m6351v1(i11);
        requestLayout();
    }

    public void setPaddingLeft(int i11) {
        this.f4876l.m6353x1(i11);
        requestLayout();
    }

    public void setPaddingRight(int i11) {
        this.f4876l.m6354y1(i11);
        requestLayout();
    }

    public void setPaddingTop(int i11) {
        this.f4876l.m6335A1(i11);
        requestLayout();
    }

    public void setVerticalAlign(int i11) {
        this.f4876l.m6308p2(i11);
        requestLayout();
    }

    public void setVerticalBias(float f11) {
        this.f4876l.m6309q2(f11);
        requestLayout();
    }

    public void setVerticalGap(int i11) {
        this.f4876l.m6310r2(i11);
        requestLayout();
    }

    public void setVerticalStyle(int i11) {
        this.f4876l.m6311s2(i11);
        requestLayout();
    }

    public void setWrapMode(int i11) {
        this.f4876l.m6312t2(i11);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* renamed from: x */
    public void mo5644x(AbstractC1485h abstractC1485h, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (abstractC1485h == null) {
            setMeasuredDimension(0, 0);
        } else {
            abstractC1485h.mo6306o1(mode, size, mode2, size2);
            setMeasuredDimension(abstractC1485h.m6340j1(), abstractC1485h.m6339i1());
        }
    }

    public Flow(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
