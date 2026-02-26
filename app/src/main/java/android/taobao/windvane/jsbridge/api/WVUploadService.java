package android.taobao.windvane.jsbridge.api;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.api.WVCamera;
import p317j0.InterfaceC17370c;

/* loaded from: classes.dex */
public abstract class WVUploadService {
    protected Context mContext;
    protected InterfaceC17370c mWebView;

    public abstract void doUpload(WVCamera.UploadParams uploadParams, WVCallBackContext wVCallBackContext);

    public void initialize(Context context, InterfaceC17370c interfaceC17370c) {
        this.mContext = context;
        this.mWebView = interfaceC17370c;
    }
}
