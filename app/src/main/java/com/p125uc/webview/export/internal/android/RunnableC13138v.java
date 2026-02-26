package com.p125uc.webview.export.internal.android;

import com.p125uc.webview.export.internal.AbstractC13114a;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.interfaces.IWebView;
import com.p125uc.webview.export.internal.utility.Log;
import java.util.Iterator;

/* renamed from: com.uc.webview.export.internal.android.v */
/* loaded from: classes5.dex */
final class RunnableC13138v implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C13137u f39050a;

    public RunnableC13138v(C13137u c13137u) {
        this.f39050a = c13137u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = AbstractC13114a.f39006a.iterator();
        while (it.hasNext()) {
            if (((IWebView) it.next()).getView().getWindowVisibility() == 0) {
                return;
            }
        }
        if (AbstractC13114a.f39009d == 1) {
            if (IWaStat.WaStat.getPrintLogEnable()) {
                Log.m47241d("SDKWaStat", "WebViewDetector:onPause");
            }
            IWaStat.WaStat.saveData();
            C13137u.m46969c();
        }
    }
}
