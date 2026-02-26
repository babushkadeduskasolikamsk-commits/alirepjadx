package com.p125uc.webview.export.business.setup;

import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.setup.BaseSetupTask;
import java.util.HashMap;

/* renamed from: com.uc.webview.export.business.setup.n */
/* loaded from: classes5.dex */
final class C13096n extends HashMap<String, Pair<ValueCallback<BaseSetupTask>, ValueCallback<BaseSetupTask>>> {

    /* renamed from: a */
    final /* synthetic */ C13083a f38940a;

    public C13096n(C13083a c13083a) {
        this.f38940a = c13083a;
        put(UCCore.EVENT_EXCEPTION, new Pair(null, c13083a.f38913i));
        put("die_delegate", new Pair(null, c13083a.f38914j));
        put(UCCore.EVENT_INIT_CORE_SUCCESS, new Pair(null, c13083a.f38912h));
        put(UCCore.LEGACY_EVENT_SETUP, new Pair(null, c13083a.f38915k));
        put(UCCore.EVENT_DELETE_FILE_FINISH, new Pair(null, c13083a.f38916l));
    }
}
