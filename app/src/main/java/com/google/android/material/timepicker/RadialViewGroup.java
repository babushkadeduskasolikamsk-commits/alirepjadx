package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import g20.C14702k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k10.AbstractC17639g;
import k10.AbstractC17641i;
import k10.AbstractC17645m;

/* loaded from: classes5.dex */
class RadialViewGroup extends ConstraintLayout {

    /* renamed from: x */
    public final Runnable f34715x;

    /* renamed from: y */
    public int f34716y;

    /* renamed from: z */
    public MaterialShapeDrawable f34717z;

    public RadialViewGroup(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(AbstractC17641i.f51143q, this);
        ViewCompat.m7206F0(this, m40345B());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51673e8, i11, 0);
        this.f34716y = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51687f8, 0);
        this.f34715x = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f34737a.mo40320G();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: F */
    public static boolean m40343F(View view) {
        return "skip".equals(view.getTag());
    }

    /* renamed from: A */
    public final void m40344A(List list, C1496a c1496a, int i11) {
        Iterator it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            c1496a.m6449n(((View) it.next()).getId(), AbstractC17639g.f51069c, i11, size);
            size += 360.0f / list.size();
        }
    }

    /* renamed from: B */
    public final Drawable m40345B() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.f34717z = materialShapeDrawable;
        materialShapeDrawable.setCornerSize(new C14702k(0.5f));
        this.f34717z.setFillColor(ColorStateList.valueOf(-1));
        return this.f34717z;
    }

    /* renamed from: C */
    public int m40346C(int i11) {
        return i11 == 2 ? Math.round(this.f34716y * 0.66f) : this.f34716y;
    }

    /* renamed from: D */
    public int m40347D() {
        return this.f34716y;
    }

    /* renamed from: E */
    public void mo40319E(int i11) {
        this.f34716y = i11;
        mo40320G();
    }

    /* renamed from: G */
    public void mo40320G() {
        C1496a c1496a = new C1496a();
        c1496a.m6445j(this);
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getId() != AbstractC17639g.f51069c && !m40343F(childAt)) {
                int i12 = (Integer) childAt.getTag(AbstractC17639g.f51089m);
                if (i12 == null) {
                    i12 = 1;
                }
                if (!map.containsKey(i12)) {
                    map.put(i12, new ArrayList());
                }
                ((List) map.get(i12)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            m40344A((List) entry.getValue(), c1496a, m40346C(((Integer) entry.getKey()).intValue()));
        }
        c1496a.m6439d(this);
    }

    /* renamed from: H */
    public final void m40348H() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f34715x);
            handler.post(this.f34715x);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i11, layoutParams);
        if (view.getId() == -1) {
            view.setId(ViewCompat.m7283p());
        }
        m40348H();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        mo40320G();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m40348H();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f34717z.setFillColor(ColorStateList.valueOf(i11));
    }
}
