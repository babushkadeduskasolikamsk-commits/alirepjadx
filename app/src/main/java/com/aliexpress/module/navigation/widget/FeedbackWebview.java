package com.aliexpress.module.navigation.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.alibaba.aliexpress.masonry.webview.CustomWebView;
import java.util.Map;

/* loaded from: classes4.dex */
public class FeedbackWebview extends CustomWebView {

    /* renamed from: a */
    public boolean f24790a;

    public FeedbackWebview(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24790a = false;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        super.loadUrl(str);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f24790a;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f24790a) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (motionEvent.getAction() == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setInterceptTouchEvent(boolean z11) {
        this.f24790a = z11;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map map) {
        super.loadUrl(str, map);
    }
}
