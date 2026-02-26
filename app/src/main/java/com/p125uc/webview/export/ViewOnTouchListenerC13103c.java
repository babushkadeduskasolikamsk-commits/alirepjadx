package com.p125uc.webview.export;

import android.view.MotionEvent;
import android.view.View;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.utility.C13257i;

/* renamed from: com.uc.webview.export.c */
/* loaded from: classes5.dex */
final class ViewOnTouchListenerC13103c implements View.OnTouchListener {

    /* renamed from: a */
    final /* synthetic */ View.OnTouchListener f38953a;

    /* renamed from: b */
    final /* synthetic */ WebView f38954b;

    /* renamed from: c */
    private View.OnTouchListener f38955c;

    public ViewOnTouchListenerC13103c(WebView webView, View.OnTouchListener onTouchListener) {
        this.f38954b = webView;
        this.f38953a = onTouchListener;
        this.f38955c = onTouchListener;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f38955c != null) {
            return C13257i.m47307a().m47310b(UCCore.ENABLE_WEBVIEW_LISTENER_STANDARDIZATION_OPTION) ? this.f38955c.onTouch(this.f38954b, motionEvent) : this.f38955c.onTouch(view, motionEvent);
        }
        return false;
    }
}
