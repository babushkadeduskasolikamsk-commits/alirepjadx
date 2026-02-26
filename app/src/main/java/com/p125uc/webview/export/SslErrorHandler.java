package com.p125uc.webview.export;

import android.os.Handler;
import com.p125uc.webview.export.annotations.Api;

@Api
/* loaded from: classes5.dex */
public class SslErrorHandler extends Handler {
    public android.webkit.SslErrorHandler mHandler = null;

    public void cancel() {
        this.mHandler.cancel();
    }

    public void proceed() {
        this.mHandler.proceed();
    }
}
