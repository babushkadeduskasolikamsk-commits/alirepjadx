package com.p125uc.webview.export.business.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.business.C13082a;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.setup.BaseSetupTask;
import com.p125uc.webview.export.internal.utility.Log;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: com.uc.webview.export.business.setup.j */
/* loaded from: classes5.dex */
final class C13092j implements ValueCallback<BaseSetupTask> {

    /* renamed from: a */
    final /* synthetic */ C13083a f38936a;

    public C13092j(C13083a c13083a) {
        this.f38936a = c13083a;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(BaseSetupTask baseSetupTask) {
        BaseSetupTask baseSetupTask2 = baseSetupTask;
        Log.m47241d(C13083a.f38905a, "mExceptionCallback " + baseSetupTask2.getException().errCode() + StringUtils.PROCESS_POSTFIX_DELIMITER + baseSetupTask2.getException().getMessage());
        this.f38936a.f38907c.m46862a(C13082a.d.f38900g);
        baseSetupTask2.getException().errCode();
        C13083a.m46876b();
        C13083a.m46868a(this.f38936a, UCCore.EVENT_EXCEPTION, baseSetupTask2);
    }
}
