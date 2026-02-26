package com.alibaba.felin.core.sticky;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import kotlin.KotlinVersion;

/* loaded from: classes4.dex */
public class StickyTapToStopFlingLinearLayout extends LinearLayout {

    /* renamed from: a */
    public boolean f15172a;

    public StickyTapToStopFlingLinearLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15172a = false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & KotlinVersion.MAX_COMPONENT_VALUE) != 0 || !this.f15172a) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.f15172a = false;
        return true;
    }
}
