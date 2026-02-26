package com.p125uc.webview.export.internal.update;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWaStat;

/* renamed from: com.uc.webview.export.internal.update.g */
/* loaded from: classes5.dex */
final class C13246g implements ValueCallback<Object[]> {
    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(Object[] objArr) {
        Object[] objArr2 = objArr;
        if (((Integer) objArr2[0]).intValue() != 8) {
            return;
        }
        SDKFactory.f38992p.put(IWaStat.VIDEO_ERROR_CODE_VERIFY, (Integer) objArr2[1]);
    }
}
