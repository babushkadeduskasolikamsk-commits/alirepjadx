package com.p125uc.webview.export.internal.p127uc.p128wa;

import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.uc.wa.d */
/* loaded from: classes5.dex */
public final class RunnableC13237d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C13234a f39425a;

    public RunnableC13237d(C13234a c13234a) {
        this.f39425a = c13234a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C13234a.m47196c(this.f39425a);
        } catch (Throwable th2) {
            Log.m47246i("SDKWaStat", "update", th2);
        }
    }
}
