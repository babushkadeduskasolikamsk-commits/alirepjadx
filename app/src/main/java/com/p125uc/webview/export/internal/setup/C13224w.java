package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.CDParamKeys;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.w */
/* loaded from: classes5.dex */
final class C13224w implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13216o f39362a;

    public C13224w(C13216o c13216o) {
        this.f39362a = c13216o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        Log.m47241d("SdkSetupTask", "mShareCoreCB " + abstractC13213l2);
        try {
            C13199by c13199by = (C13199by) abstractC13213l2;
            if (CDParamKeys.CD_VALUE_LOAD_POLICY_SHARE_CORE.equals(UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_LOAD_POLICY))) {
                ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) this.f39362a.m47133e().setParent(UCSetupTask.getRoot())).setup(UCCore.OPTION_LOCAL_DIR, (Object) c13199by.f39300b)).setup(UCCore.OPTION_DEC_FILE, (Object) c13199by.f39301c)).onEvent(UCCore.LEGACY_EVENT_SWITCH, this.f39362a.f39347s)).onEvent("success", (ValueCallback) new C13226y(this))).onEvent(UCCore.EVENT_EXCEPTION, (ValueCallback) new C13225x(this))).onEvent(UCCore.EVENT_DELAY_SEARCH_CORE_FILE, (ValueCallback) null)).start();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
