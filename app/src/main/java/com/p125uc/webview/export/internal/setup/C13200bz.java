package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.bz */
/* loaded from: classes5.dex */
final class C13200bz implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13199by f39304a;

    public C13200bz(C13199by c13199by) {
        this.f39304a = c13199by;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        Log.m47241d(C13199by.f39298d, "setup callback.");
        if (C13264p.m47391a(UCSetupTask.getTotalLoadedUCM())) {
            return;
        }
        abstractC13213l2.stop();
    }
}
