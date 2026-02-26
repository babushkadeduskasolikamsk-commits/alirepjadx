package com.p125uc.webview.export.internal.interfaces;

import com.p125uc.webview.export.annotations.Reflection;

@Reflection
/* loaded from: classes5.dex */
public interface INetworkDelegate {
    IResponseData onReceiveResponse(IResponseData iResponseData);

    IRequestData onSendRequest(IRequestData iRequestData);
}
