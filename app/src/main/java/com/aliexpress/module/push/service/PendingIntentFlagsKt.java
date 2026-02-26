package com.aliexpress.module.push.service;

import android.os.Build;
import androidx.annotation.RequiresApi;
import com.p125uc.webview.export.extension.UCExtension;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;

@Metadata(m57990d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0010\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¨\u0006\u0004"}, m57991d2 = {"withImmutability", "", Constants.KEY_FLAGS, "withMutability", "module-push-service_release"}, m57992k = 2, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PendingIntentFlagsKt {
    public static final int withImmutability(int i11) {
        return Build.VERSION.SDK_INT >= 23 ? i11 | 67108864 : i11;
    }

    @RequiresApi
    public static final int withMutability(int i11) {
        return Build.VERSION.SDK_INT >= 23 ? i11 | UCExtension.EXTEND_INPUT_TYPE_IDCARD : i11;
    }
}
