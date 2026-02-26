package com.p125uc.webview.export.internal.p127uc;

import com.p125uc.webview.export.internal.AbstractC13114a;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.interfaces.IWebView;
import com.p125uc.webview.export.internal.interfaces.UCMobileWebKit;
import com.p125uc.webview.export.internal.utility.Log;
import java.util.Iterator;

/* renamed from: com.uc.webview.export.internal.uc.c */
/* loaded from: classes5.dex */
final class RunnableC13231c implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        UCMobileWebKit uCMobileWebKit;
        try {
            Iterator it = AbstractC13114a.f39006a.iterator();
            while (it.hasNext()) {
                if (((IWebView) it.next()).getView().getWindowVisibility() == 0) {
                    return;
                }
            }
            if (AbstractC13114a.f39009d == 1) {
                if (IWaStat.WaStat.getPrintLogEnable()) {
                    Log.m47241d("WebViewDetector", "WebViewDetector:onPause");
                }
                IWaStat.WaStat.saveData();
                if (!SDKFactory.f38982f && (uCMobileWebKit = SDKFactory.f38980d) != null) {
                    uCMobileWebKit.onPause();
                }
                C13230b.m47158c();
            }
        } catch (Throwable unused) {
        }
    }
}
