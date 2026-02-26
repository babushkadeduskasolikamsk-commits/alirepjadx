package com.p125uc.webview.export.internal.setup;

import android.os.HandlerThread;

/* renamed from: com.uc.webview.export.internal.setup.bs */
/* loaded from: classes5.dex */
final class HandlerThreadC13193bs extends HandlerThread {

    /* renamed from: a */
    final /* synthetic */ UCAsyncTask f39289a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerThreadC13193bs(UCAsyncTask uCAsyncTask, String str, int i11) {
        super(str, i11);
        this.f39289a = uCAsyncTask;
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        this.f39289a.m46979a(getLooper());
    }
}
