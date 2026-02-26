package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.z */
/* loaded from: classes5.dex */
final class C13227z implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13216o f39365a;

    public C13227z(C13216o c13216o) {
        this.f39365a = c13216o;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        if (abstractC13213l instanceof C13164aq) {
            Log.m47241d("SdkSetupTask", "ShareCoreSdcardSetupTask.EVENT_DELAY_SEARCH_CORE_FILE callback");
            C13216o c13216o = this.f39365a;
            c13216o.f39333e = C13216o.m47138i(c13216o);
        }
    }
}
