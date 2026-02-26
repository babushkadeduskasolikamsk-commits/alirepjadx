package com.alibaba.felin.core.horizon;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.Hashtable;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class SimpleHorizontalFlowLayout extends RelativeLayout {

    /* renamed from: a */
    public int f14733a;

    /* renamed from: b */
    public int f14734b;

    /* renamed from: c */
    public int f14735c;

    /* renamed from: d */
    public int f14736d;

    /* renamed from: e */
    public int f14737e;

    /* renamed from: f */
    public int f14738f;

    /* renamed from: g */
    public int f14739g;

    /* renamed from: h */
    public int f14740h;

    /* renamed from: i */
    public int f14741i;

    /* renamed from: j */
    public Hashtable f14742j;

    /* renamed from: com.alibaba.felin.core.horizon.SimpleHorizontalFlowLayout$b */
    public class C4297b {

        /* renamed from: a */
        public int f14743a;

        /* renamed from: b */
        public int f14744b;

        /* renamed from: c */
        public int f14745c;

        /* renamed from: d */
        public int f14746d;

        public C4297b() {
        }
    }

    public SimpleHorizontalFlowLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14733a = 5;
        this.f14734b = 8;
        this.f14739g = 5;
        this.f14740h = 8;
        this.f14741i = Integer.MAX_VALUE;
        this.f14742j = new Hashtable();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64477A4);
            this.f14739g = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64498D4, this.f14733a);
            this.f14740h = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64484B4, this.f14734b);
            this.f14741i = typedArrayObtainStyledAttributes.getInteger(AbstractC21819l.f64491C4, Integer.MAX_VALUE);
        }
    }

    /* renamed from: a */
    public int m18135a(int i11, int i12) {
        if (i11 <= 0) {
            return 0;
        }
        int i13 = i12 - 1;
        return m18135a(i11 - 1, i13) + getChildAt(i13).getMeasuredWidth() + this.f14740h;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            C4297b c4297b = (C4297b) this.f14742j.get(childAt);
            if (c4297b != null) {
                childAt.layout(c4297b.f14743a, c4297b.f14744b, c4297b.f14745c, c4297b.f14746d);
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        this.f14735c = 0;
        this.f14736d = 0;
        this.f14737e = 0;
        this.f14738f = 0;
        int childCount = getChildCount();
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            C4297b c4297b = new C4297b();
            View childAt = getChildAt(i15);
            int iM18135a = m18135a(i15 - i13, i15);
            this.f14735c = iM18135a;
            int measuredWidth = iM18135a + childAt.getMeasuredWidth();
            this.f14736d = measuredWidth;
            if (measuredWidth >= size) {
                i14++;
                if (i14 < this.f14741i) {
                    int iM18135a2 = m18135a(0, i15);
                    this.f14735c = iM18135a2;
                    this.f14736d = iM18135a2 + childAt.getMeasuredWidth();
                    if (i15 > 0) {
                        this.f14737e += getChildAt(i15 - 1).getMeasuredHeight() + this.f14739g;
                    } else {
                        this.f14737e = i12 / 2;
                    }
                }
                i13 = i15;
            }
            if (i14 < this.f14741i) {
                int measuredHeight = this.f14737e + childAt.getMeasuredHeight();
                this.f14738f = measuredHeight;
                c4297b.f14743a = this.f14735c;
                c4297b.f14744b = this.f14737e;
                c4297b.f14745c = this.f14736d;
                c4297b.f14746d = measuredHeight;
                this.f14742j.put(childAt, c4297b);
                childAt.setVisibility(0);
            } else {
                childAt.setVisibility(8);
            }
        }
        setMeasuredDimension(size, this.f14738f);
    }

    public void setMaxLines(int i11) {
        this.f14741i = i11;
    }
}
