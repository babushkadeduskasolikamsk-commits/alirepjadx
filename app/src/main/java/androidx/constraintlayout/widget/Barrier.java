package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.solver.widgets.C1463a;
import androidx.constraintlayout.solver.widgets.C1481d;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintLayout;
import p319j2.C17384b;
import p352k2.AbstractC17649d;

/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: j */
    public int f5649j;

    /* renamed from: k */
    public int f5650k;

    /* renamed from: l */
    public C1463a f5651l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public int getMargin() {
        return this.f5651l.m6149j1();
    }

    public int getType() {
        return this.f5649j;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo5641n(AttributeSet attributeSet) {
        super.mo5641n(attributeSet);
        this.f5651l = new C1463a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC17649d.f52185a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52313q1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC17649d.f52305p1) {
                    this.f5651l.m6152m1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == AbstractC17649d.f52321r1) {
                    this.f5651l.m6154o1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f5663d = this.f5651l;
        m6394w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    public void mo5642o(C1496a.a aVar, C17384b c17384b, ConstraintLayout.C1493b c1493b, SparseArray sparseArray) {
        super.mo5642o(aVar, c17384b, c1493b, sparseArray);
        if (c17384b instanceof C1463a) {
            C1463a c1463a = (C1463a) c17384b;
            m6369y(c1463a, aVar.f5797d.f5830b0, ((C1481d) c17384b.m6063L()).m6238C1());
            c1463a.m6152m1(aVar.f5797d.f5846j0);
            c1463a.m6154o1(aVar.f5797d.f5832c0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: q */
    public void mo5643q(ConstraintWidget constraintWidget, boolean z11) {
        m6369y(constraintWidget, this.f5649j, z11);
    }

    public void setAllowsGoneWidget(boolean z11) {
        this.f5651l.m6152m1(z11);
    }

    public void setDpMargin(int i11) {
        this.f5651l.m6154o1((int) ((i11 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i11) {
        this.f5651l.m6154o1(i11);
    }

    public void setType(int i11) {
        this.f5649j = i11;
    }

    /* renamed from: x */
    public boolean m6368x() {
        return this.f5651l.m6147h1();
    }

    /* renamed from: y */
    public final void m6369y(ConstraintWidget constraintWidget, int i11, boolean z11) {
        this.f5650k = i11;
        if (z11) {
            int i12 = this.f5649j;
            if (i12 == 5) {
                this.f5650k = 1;
            } else if (i12 == 6) {
                this.f5650k = 0;
            }
        } else {
            int i13 = this.f5649j;
            if (i13 == 5) {
                this.f5650k = 0;
            } else if (i13 == 6) {
                this.f5650k = 1;
            }
        }
        if (constraintWidget instanceof C1463a) {
            ((C1463a) constraintWidget).m6153n1(this.f5650k);
        }
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        super.setVisibility(8);
    }
}
