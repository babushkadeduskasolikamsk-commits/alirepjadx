package com.p125uc.webview.export;

import android.os.Handler;
import com.p125uc.webview.export.annotations.Api;

@Api
/* loaded from: classes5.dex */
public abstract class WebMessagePort {

    @Api
    public static abstract class WebMessageCallback {
        public void onMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
        }
    }

    public abstract void close();

    public abstract void postMessage(WebMessage webMessage);

    public abstract void setWebMessageCallback(WebMessageCallback webMessageCallback);

    public abstract void setWebMessageCallback(WebMessageCallback webMessageCallback, Handler handler);
}
