package com.alibaba.felin.core.scrollviewplus;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* loaded from: classes4.dex */
public class TouchInterceptionFrameLayout extends FrameLayout {

    /* renamed from: com.alibaba.felin.core.scrollviewplus.TouchInterceptionFrameLayout$a */
    public interface InterfaceC4360a {
    }

    public TouchInterceptionFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void setScrollInterceptionListener(InterfaceC4360a interfaceC4360a) {
    }
}
