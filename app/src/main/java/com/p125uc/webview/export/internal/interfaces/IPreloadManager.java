package com.p125uc.webview.export.internal.interfaces;

import android.content.Context;
import com.p125uc.webview.export.WebResourceResponse;
import com.p125uc.webview.export.annotations.Interface;

@Interface
/* loaded from: classes5.dex */
public interface IPreloadManager {
    public static final String SIR_COMMON_TYPE = "common";

    WebResourceResponse getPreloadResource(String str, String str2, String str3);

    void setContext(Context context);
}
