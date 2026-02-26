package com.p125uc.webview.export.business.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.setup.BaseSetupTask;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.business.setup.k */
/* loaded from: classes5.dex */
final class C13093k implements ValueCallback<BaseSetupTask> {

    /* renamed from: a */
    final /* synthetic */ C13083a f38937a;

    public C13093k(C13083a c13083a) {
        this.f38937a = c13083a;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(BaseSetupTask baseSetupTask) {
        BaseSetupTask baseSetupTask2 = baseSetupTask;
        Log.m47241d(C13083a.f38905a, "mDieDelegateCallback " + baseSetupTask2.toString() + " init type: " + baseSetupTask2.getInitType());
        C13083a.m46889g(this.f38937a);
        C13083a.m46867a(this.f38937a, baseSetupTask2.getInitType());
        if (C13264p.m47424h()) {
            IWaStat.WaStat.saveData(true);
            IWaStat.WaStat.upload();
        }
        Log.m47241d(C13083a.f38905a, "options: " + this.f38937a.mOptions);
    }
}
