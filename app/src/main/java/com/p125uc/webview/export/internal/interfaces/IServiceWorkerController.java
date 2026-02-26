package com.p125uc.webview.export.internal.interfaces;

import com.p125uc.webview.export.ServiceWorkerClient;
import com.p125uc.webview.export.ServiceWorkerWebSettings;
import com.p125uc.webview.export.annotations.Interface;

@Interface
/* loaded from: classes5.dex */
public interface IServiceWorkerController {
    ServiceWorkerWebSettings getServiceWorkerWebSettings();

    void setServiceWorkerClient(ServiceWorkerClient serviceWorkerClient);
}
