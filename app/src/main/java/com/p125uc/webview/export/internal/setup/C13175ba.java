package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.webkit.CookieSyncManager;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.ba */
/* loaded from: classes5.dex */
public final class C13175ba extends AbstractC13213l {
    public C13175ba() {
        Log.m47246i("SystemSetupTask", "<init>", new Throwable());
    }

    @Override // com.p125uc.webview.export.internal.setup.UCAsyncTask, java.lang.Runnable
    public final void run() {
        Log.m47245i("SystemSetupTask", "run");
        try {
            CookieSyncManager.createInstance((Context) getOption(UCCore.OPTION_CONTEXT));
        } catch (RuntimeException unused) {
        }
        callback(UCCore.LEGACY_EVENT_SETUP);
        callback("load");
        SDKFactory.m46944f(2);
        setLoadedUCM(new UCMRunningInfo(getContext(), null, null, null, false, false, null, 2, false, 0));
        callback(UCCore.LEGACY_EVENT_INIT);
        callback(UCCore.LEGACY_EVENT_SWITCH);
        IWaStat.WaStat.stat(IWaStat.KEY_SYSTEM_SETUP_PV);
    }
}
