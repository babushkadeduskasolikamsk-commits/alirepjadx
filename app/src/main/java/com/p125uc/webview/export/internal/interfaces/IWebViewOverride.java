package com.p125uc.webview.export.internal.interfaces;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.p125uc.webview.export.annotations.Interface;

@Interface
/* loaded from: classes.dex */
public interface IWebViewOverride {
    void coreComputeScroll();

    void coreDestroy();

    boolean coreDispatchTouchEvent(MotionEvent motionEvent);

    void coreDraw(Canvas canvas);

    void coreOnConfigurationChanged(Configuration configuration);

    void coreOnInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent);

    void coreOnInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo);

    void coreOnScrollChanged(int i11, int i12, int i13, int i14);

    void coreOnVisibilityChanged(View view, int i11);

    boolean coreOverScrollBy(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11);

    boolean corePerformAccessibilityAction(int i11, Bundle bundle);

    void coreRequestLayout();

    void coreSetVisibility(int i11);
}
