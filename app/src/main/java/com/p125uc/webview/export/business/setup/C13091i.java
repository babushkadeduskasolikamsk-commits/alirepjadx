package com.p125uc.webview.export.business.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.business.C13082a;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.setup.BaseSetupTask;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.business.setup.i */
/* loaded from: classes5.dex */
final class C13091i implements ValueCallback<BaseSetupTask> {

    /* renamed from: a */
    final /* synthetic */ C13083a f38935a;

    public C13091i(C13083a c13083a) {
        this.f38935a = c13083a;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(BaseSetupTask baseSetupTask) {
        BaseSetupTask baseSetupTask2 = baseSetupTask;
        Log.m47241d(C13083a.f38905a, "mSuccessCallback " + baseSetupTask2.toString() + " init type: " + baseSetupTask2.getInitType());
        this.f38935a.f38911g.f38924f = String.valueOf(this.f38935a.f38911g.f38919a.getMilis());
        this.f38935a.f38911g.f38925g = String.valueOf(this.f38935a.f38911g.f38919a.getMilisCpu());
        if (SDKFactory.m46940e() == 2) {
            this.f38935a.f38907c.m46862a(C13082a.d.f38902i);
        } else {
            this.f38935a.f38907c.m46862a(C13082a.d.f38901h);
            C13083a.m46868a(this.f38935a, UCCore.EVENT_INIT_CORE_SUCCESS, baseSetupTask2);
        }
    }
}
