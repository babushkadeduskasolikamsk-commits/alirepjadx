package com.p125uc.webview.export;

import android.view.View;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.utility.C13257i;

/* renamed from: com.uc.webview.export.b */
/* loaded from: classes5.dex */
final class ViewOnLongClickListenerC13081b implements View.OnLongClickListener {

    /* renamed from: a */
    final /* synthetic */ View.OnLongClickListener f38846a;

    /* renamed from: b */
    final /* synthetic */ WebView f38847b;

    /* renamed from: c */
    private View.OnLongClickListener f38848c;

    public ViewOnLongClickListenerC13081b(WebView webView, View.OnLongClickListener onLongClickListener) {
        this.f38847b = webView;
        this.f38846a = onLongClickListener;
        this.f38848c = onLongClickListener;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (this.f38848c != null) {
            return C13257i.m47307a().m47310b(UCCore.ENABLE_WEBVIEW_LISTENER_STANDARDIZATION_OPTION) ? this.f38848c.onLongClick(this.f38847b) : this.f38848c.onLongClick(view);
        }
        return false;
    }
}
