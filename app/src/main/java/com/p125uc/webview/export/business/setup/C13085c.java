package com.p125uc.webview.export.business.setup;

import com.p125uc.webview.export.extension.UCCore;
import java.util.HashMap;

/* renamed from: com.uc.webview.export.business.setup.c */
/* loaded from: classes5.dex */
final class C13085c extends HashMap<String, Object> {

    /* renamed from: a */
    final /* synthetic */ C13083a f38928a;

    public C13085c(C13083a c13083a) {
        this.f38928a = c13083a;
        put(UCCore.OPTION_BUSINESS_INIT_TYPE, UCCore.BUSINESS_INIT_BY_NEW_CORE_ZIP_FILE);
        put(UCCore.OPTION_ZIP_FILE_TYPE, c13083a.getOption(UCCore.OPTION_NEW_UCM_ZIP_TYPE));
        put(UCCore.OPTION_DEX_FILE_PATH, null);
        put(UCCore.OPTION_UCM_ZIP_FILE, c13083a.mOptions.get(UCCore.OPTION_NEW_UCM_ZIP_FILE));
    }
}
