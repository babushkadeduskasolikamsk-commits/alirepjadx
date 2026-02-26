package com.p125uc.webview.export.internal.update;

import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.update.UpdateService;
import com.p125uc.webview.export.internal.update.C13241b;
import java.io.File;

/* renamed from: com.uc.webview.export.internal.update.i */
/* loaded from: classes5.dex */
final class RunnableC13248i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UpdateService f39451a;

    /* renamed from: b */
    final /* synthetic */ C13241b.a f39452b;

    public RunnableC13248i(C13241b.a aVar, UpdateService updateService) {
        this.f39452b = aVar;
        this.f39451a = updateService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            File extractDir = this.f39451a.getExtractDir();
            if (extractDir != null) {
                UCCyclone.recursiveDelete(extractDir, true, null);
            }
        } catch (Throwable unused) {
        }
    }
}
