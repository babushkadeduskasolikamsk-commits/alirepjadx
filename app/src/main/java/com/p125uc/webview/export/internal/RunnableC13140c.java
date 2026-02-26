package com.p125uc.webview.export.internal;

import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.setup.UCSetupException;

/* renamed from: com.uc.webview.export.internal.c */
/* loaded from: classes5.dex */
final class RunnableC13140c implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                Runnable runnable = (Runnable) SDKFactory.HandlerC13113b.f39003a.poll();
                if (runnable == null) {
                    return;
                } else {
                    runnable.run();
                }
            } catch (Exception e11) {
                SDKFactory.HandlerC13113b.f39003a.clear();
                UCSetupException unused = SDKFactory.HandlerC13113b.f39004b = new UCSetupException(4008, e11);
                return;
            }
        }
    }
}
