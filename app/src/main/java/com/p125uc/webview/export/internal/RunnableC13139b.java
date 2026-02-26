package com.p125uc.webview.export.internal;

import android.content.Context;
import java.io.IOException;

/* renamed from: com.uc.webview.export.internal.b */
/* loaded from: classes5.dex */
final class RunnableC13139b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f39051a;

    public RunnableC13139b(Context context) {
        this.f39051a = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        SDKFactory.m46945f(this.f39051a);
    }
}
