package com.p125uc.webview.export.business.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.business.C13082a;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.setup.BaseSetupTask;
import com.p125uc.webview.export.internal.utility.Log;
import java.io.IOException;

/* renamed from: com.uc.webview.export.business.setup.m */
/* loaded from: classes5.dex */
final class C13095m implements ValueCallback<BaseSetupTask> {

    /* renamed from: a */
    final /* synthetic */ C13083a f38939a;

    public C13095m(C13083a c13083a) {
        this.f38939a = c13083a;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(BaseSetupTask baseSetupTask) throws IOException {
        BaseSetupTask baseSetupTask2 = baseSetupTask;
        Log.m47241d(C13083a.f38905a, "mDeleteFileFinish " + baseSetupTask2.toString());
        C13083a.m46868a(this.f38939a, UCCore.EVENT_DELETE_FILE_FINISH, baseSetupTask2);
        this.f38939a.f38907c.m46862a(C13082a.d.f38904k);
        if (UCCore.BUSINESS_INIT_BY_NEW_CORE_ZIP_FILE.equals(baseSetupTask2.getInitType())) {
            C13098p.m46907a((String) this.f38939a.getOption(UCCore.OPTION_BUSINESS_DECOMPRESS_ROOT_PATH), (String) this.f38939a.getOption(UCCore.OPTION_NEW_UCM_ZIP_FILE));
        } else if (UCCore.BUSINESS_INIT_BY_OLD_CORE_DEX_DIR.equals(baseSetupTask2.getInitType())) {
            C13083a.m46893i(this.f38939a);
        }
    }
}
