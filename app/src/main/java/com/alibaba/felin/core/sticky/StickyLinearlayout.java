package com.alibaba.felin.core.sticky;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;

/* loaded from: classes4.dex */
public class StickyLinearlayout extends LinearLayout {

    /* renamed from: a */
    public int f15140a;

    /* renamed from: b */
    public View f15141b;

    /* renamed from: c */
    public int f15142c;

    public StickyLinearlayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15140a = -1;
        this.f15142c = 0;
        setChildrenDrawingOrderEnabled(true);
    }

    /* renamed from: a */
    public void m18325a(View view, int i11) {
        this.f15142c = i11;
        if (view != null) {
            this.f15140a = indexOfChild(view);
            this.f15141b = view;
        } else {
            this.f15140a = -1;
            this.f15141b = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i11, int i12) {
        int i13 = this.f15140a;
        return i13 == -1 ? i12 : i12 == i11 + (-1) ? i13 : i12 >= i13 ? i12 + 1 : i12;
    }
}
