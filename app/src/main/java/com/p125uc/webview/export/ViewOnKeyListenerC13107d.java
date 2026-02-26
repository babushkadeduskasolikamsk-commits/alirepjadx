package com.p125uc.webview.export;

import android.view.KeyEvent;
import android.view.View;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.utility.C13257i;

/* renamed from: com.uc.webview.export.d */
/* loaded from: classes5.dex */
final class ViewOnKeyListenerC13107d implements View.OnKeyListener {

    /* renamed from: a */
    final /* synthetic */ View.OnKeyListener f38956a;

    /* renamed from: b */
    final /* synthetic */ WebView f38957b;

    /* renamed from: c */
    private View.OnKeyListener f38958c;

    public ViewOnKeyListenerC13107d(WebView webView, View.OnKeyListener onKeyListener) {
        this.f38957b = webView;
        this.f38956a = onKeyListener;
        this.f38958c = onKeyListener;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (this.f38958c != null) {
            return C13257i.m47307a().m47310b(UCCore.ENABLE_WEBVIEW_LISTENER_STANDARDIZATION_OPTION) ? this.f38958c.onKey(this.f38957b, i11, keyEvent) : this.f38958c.onKey(view, i11, keyEvent);
        }
        return false;
    }
}
