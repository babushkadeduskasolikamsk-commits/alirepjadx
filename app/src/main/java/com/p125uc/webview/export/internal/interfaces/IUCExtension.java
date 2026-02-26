package com.p125uc.webview.export.internal.interfaces;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.annotations.Interface;
import com.p125uc.webview.export.extension.UCClient;
import com.p125uc.webview.export.extension.UCExtension;
import com.p125uc.webview.export.extension.UCSettings;

@Interface
/* loaded from: classes5.dex */
public interface IUCExtension extends InvokeObject {
    void getCoreStatus(int i11, ValueCallback<Object> valueCallback);

    boolean getCurrentPageSnapshot(Rect rect, Rect rect2, Bitmap bitmap, boolean z11, int i11);

    UCSettings getUCSettings();

    void setClient(UCClient uCClient);

    void setInjectJSProvider(UCExtension.InjectJSProvider injectJSProvider, int i11);

    void setIsPreRender(boolean z11);

    void setSoftKeyboardListener(UCExtension.OnSoftKeyboardListener onSoftKeyboardListener);

    @Deprecated
    void setTextSelectionClient(UCExtension.TextSelectionClient textSelectionClient);
}
