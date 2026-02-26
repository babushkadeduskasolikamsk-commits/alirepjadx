package com.alibaba.felin.core.refresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* loaded from: classes4.dex */
public class PagerOptimizeSwipeRefreshLayout extends SwipeRefreshLayout {

    /* renamed from: R */
    public float f14991R;

    /* renamed from: S */
    public float f14992S;

    public PagerOptimizeSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14991R = 0.0f;
        this.f14992S = 0.0f;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f14991R = motionEvent.getX();
            this.f14992S = motionEvent.getY();
        } else if (motionEvent.getAction() == 2 && Math.abs(motionEvent.getX() - this.f14991R) - Math.abs(motionEvent.getY() - this.f14992S) > 0.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}
