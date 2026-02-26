package com.p125uc.webview.export.internal.setup;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.setup.C13153af;

/* renamed from: com.uc.webview.export.internal.setup.p */
/* loaded from: classes5.dex */
final class C13217p implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13216o f39350a;

    public C13217p(C13216o c13216o) {
        this.f39350a = c13216o;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        if (abstractC13213l2.getLoadedUCM() == null) {
            this.f39350a.setException(new UCSetupException(WVApiPlugin.REQUEST_TAKE_PHOTO, String.format("Task [%s] report success but no loaded UCM.", abstractC13213l2.getClass().getName())));
            return;
        }
        UCMRunningInfo loadedUCM = abstractC13213l2.getLoadedUCM();
        C13216o.m47124a(this.f39350a, loadedUCM);
        try {
            new UCAsyncTask(new RunnableC13218q(this, abstractC13213l2, loadedUCM)).setParent(UCSetupTask.getRoot()).start();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        C13153af.m47017a(C13153af.a.INIT_FINISHED, new Object[0]);
    }
}
