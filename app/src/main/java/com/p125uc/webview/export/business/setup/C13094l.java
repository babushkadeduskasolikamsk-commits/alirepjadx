package com.p125uc.webview.export.business.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.business.C13082a;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.setup.BaseSetupTask;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.business.setup.l */
/* loaded from: classes5.dex */
final class C13094l implements ValueCallback<BaseSetupTask> {

    /* renamed from: a */
    final /* synthetic */ C13083a f38938a;

    public C13094l(C13083a c13083a) {
        this.f38938a = c13083a;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(BaseSetupTask baseSetupTask) {
        BaseSetupTask baseSetupTask2 = baseSetupTask;
        Log.m47241d(C13083a.f38905a, "mNewCoreDecompressAndODex " + baseSetupTask2.toString());
        C13083a.m46868a(this.f38938a, UCCore.LEGACY_EVENT_SETUP, baseSetupTask2);
        this.f38938a.f38911g.f38922d = String.valueOf(this.f38938a.f38911g.f38919a.getMilis());
        this.f38938a.f38911g.f38923e = String.valueOf(this.f38938a.f38911g.f38919a.getMilisCpu());
        this.f38938a.f38907c.m46862a(C13082a.d.f38898e);
    }
}
