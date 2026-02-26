package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.setup.C13153af;
import com.p125uc.webview.export.internal.utility.C13264p;

/* renamed from: com.uc.webview.export.internal.setup.v */
/* loaded from: classes5.dex */
final class C13223v implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13216o f39361a;

    public C13223v(C13216o c13216o) {
        this.f39361a = c13216o;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        String str;
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        if (C13264p.m47420f()) {
            str = "ThickSetupTask_" + ((String) abstractC13213l2.getOption(UCCore.OPTION_SO_FILE_PATH));
        } else {
            str = "";
        }
        if (str == null) {
            str = (String) abstractC13213l2.getOption(UCCore.OPTION_DEX_FILE_PATH);
        }
        if (str == null) {
            str = (String) abstractC13213l2.getOption(UCCore.OPTION_UCM_ZIP_FILE);
        }
        if (str == null) {
            str = (String) abstractC13213l2.getOption(UCCore.OPTION_UCM_LIB_DIR);
        }
        if (str == null) {
            str = (String) abstractC13213l2.getOption(UCCore.OPTION_UCM_KRL_DIR);
        }
        if (str == null) {
            str = (String) abstractC13213l2.getOption(UCCore.OPTION_UCM_CFG_FILE);
        }
        abstractC13213l2.setException(new UCSetupException(4005, String.format("Multi crash detected in [%s].", str)));
        abstractC13213l2.onEvent(UCCore.EVENT_DIE, (ValueCallback) null);
        C13153af.m47017a(C13153af.a.INIT_MULTI_CRASHED, abstractC13213l2.getException());
    }
}
