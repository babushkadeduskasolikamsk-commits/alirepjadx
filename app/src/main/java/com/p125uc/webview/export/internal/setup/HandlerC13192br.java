package com.p125uc.webview.export.internal.setup;

import android.os.Handler;
import android.os.Looper;
import com.p125uc.webview.export.extension.UCCore;

/* renamed from: com.uc.webview.export.internal.setup.br */
/* loaded from: classes5.dex */
final class HandlerC13192br extends Handler {

    /* renamed from: a */
    final /* synthetic */ UCAsyncTask f39287a;

    /* renamed from: b */
    private UCAsyncTask f39288b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC13192br(UCAsyncTask uCAsyncTask, Looper looper) {
        super(looper);
        this.f39287a = uCAsyncTask;
        this.f39288b = null;
    }

    /* renamed from: a */
    private static void m47076a(UCAsyncTask uCAsyncTask) {
        if (uCAsyncTask == null) {
            return;
        }
        synchronized (uCAsyncTask.f39068d) {
            uCAsyncTask.mPercent = (int) ((UCAsyncTask.m46988e(uCAsyncTask) * 100.0f) / UCAsyncTask.m46989f(uCAsyncTask));
        }
        uCAsyncTask.callback(UCCore.EVENT_PROGRESS);
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0152, code lost:
    
        r6 = r0;
     */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dispatchMessage(android.os.Message r9) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.setup.HandlerC13192br.dispatchMessage(android.os.Message):void");
    }
}
