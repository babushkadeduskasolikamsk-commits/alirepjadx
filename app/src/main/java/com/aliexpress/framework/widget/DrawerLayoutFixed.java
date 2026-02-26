package com.aliexpress.framework.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.drawerlayout.widget.DrawerLayout;
import com.aliexpress.service.utils.AbstractC8190i;

/* loaded from: classes4.dex */
public class DrawerLayoutFixed extends DrawerLayout {
    public DrawerLayoutFixed(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("DrawerLayoutFixed", e11, new Object[0]);
            return false;
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("DrawerLayoutFixed", e11, new Object[0]);
            return false;
        }
    }

    public DrawerLayoutFixed(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
