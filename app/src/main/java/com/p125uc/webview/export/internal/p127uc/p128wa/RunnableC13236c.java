package com.p125uc.webview.export.internal.p127uc.p128wa;

import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.uc.wa.c */
/* loaded from: classes5.dex */
public final class RunnableC13236c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C13234a f39424a;

    public RunnableC13236c(C13234a c13234a) {
        this.f39424a = c13234a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C13234a c13234a = this.f39424a;
            C13234a.m47192b(c13234a.m47177a(c13234a.f39412k.getSharedPreferences("UC_WA_STAT", 0)));
        } catch (Throwable th2) {
            Log.m47246i("SDKWaStat", "generateUUID", th2);
        }
    }
}
