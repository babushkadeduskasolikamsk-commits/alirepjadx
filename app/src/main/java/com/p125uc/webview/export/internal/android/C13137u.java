package com.p125uc.webview.export.internal.android;

import com.p125uc.webview.export.internal.AbstractC13114a;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.interfaces.IWebView;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.android.u */
/* loaded from: classes5.dex */
public final class C13137u extends AbstractC13114a {

    /* renamed from: f */
    Runnable f39049f = new RunnableC13138v(this);

    /* renamed from: c */
    public static /* synthetic */ int m46969c() {
        AbstractC13114a.f39009d = 0;
        return 0;
    }

    @Override // com.p125uc.webview.export.internal.AbstractC13114a
    /* renamed from: a */
    public final void mo46964a(IWebView iWebView, int i11) {
        if (i11 == 0) {
            if (AbstractC13114a.f39009d != 1) {
                AbstractC13114a.f39009d = 1;
            }
        } else if (AbstractC13114a.f39009d == 1) {
            AbstractC13114a.f39010e.removeCallbacks(this.f39049f);
            AbstractC13114a.f39010e.post(this.f39049f);
        }
    }

    @Override // com.p125uc.webview.export.internal.AbstractC13114a
    /* renamed from: b */
    public final void mo46965b(IWebView iWebView) {
        AbstractC13114a.f39006a.remove(iWebView);
        if (AbstractC13114a.f39006a.isEmpty()) {
            if (IWaStat.WaStat.getPrintLogEnable()) {
                Log.m47241d("SDKWaStat", "WebViewDetector:destroy");
            }
            IWaStat.WaStat.saveData(true);
        }
    }
}
