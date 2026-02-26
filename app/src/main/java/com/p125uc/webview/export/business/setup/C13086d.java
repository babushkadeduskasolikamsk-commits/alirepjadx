package com.p125uc.webview.export.business.setup;

import com.p125uc.webview.export.extension.UCCore;
import java.util.HashMap;

/* renamed from: com.uc.webview.export.business.setup.d */
/* loaded from: classes5.dex */
final class C13086d extends HashMap<String, Object> {

    /* renamed from: a */
    final /* synthetic */ C13083a f38929a;

    public C13086d(C13083a c13083a) {
        this.f38929a = c13083a;
        put(UCCore.OPTION_BUSINESS_INIT_TYPE, UCCore.BUSINESS_INIT_BY_NEW_CORE_DEX_DIR);
        put(UCCore.OPTION_UCM_ZIP_FILE, null);
        put(UCCore.OPTION_NOT_USE_7Z_CORE, Boolean.TRUE);
        put(UCCore.OPTION_DEX_FILE_PATH, c13083a.m46887f());
    }
}
