package com.p125uc.webview.export.internal.setup;

import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.SDKFactory;
import java.util.HashMap;

/* renamed from: com.uc.webview.export.internal.setup.n */
/* loaded from: classes5.dex */
public final class C13215n extends UCSubSetupTask<C13215n, C13215n> implements ValueCallback<Pair<String, HashMap<String, String>>> {
    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(Pair<String, HashMap<String, String>> pair) {
        callbackStat(pair);
    }

    @Override // com.p125uc.webview.export.internal.setup.UCAsyncTask, java.lang.Runnable
    public final void run() {
        SDKFactory.f38978b = this;
    }
}
