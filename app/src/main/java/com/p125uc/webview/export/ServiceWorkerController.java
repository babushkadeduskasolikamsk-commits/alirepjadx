package com.p125uc.webview.export;

import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IServiceWorkerController;
import java.util.HashMap;

@Api
/* loaded from: classes5.dex */
public class ServiceWorkerController {

    /* renamed from: a */
    private static HashMap<Integer, ServiceWorkerController> f38795a;

    /* renamed from: b */
    private IServiceWorkerController f38796b;

    private ServiceWorkerController(IServiceWorkerController iServiceWorkerController) {
        this.f38796b = iServiceWorkerController;
    }

    /* renamed from: a */
    private static synchronized ServiceWorkerController m46852a(int i11) throws RuntimeException {
        ServiceWorkerController serviceWorkerController;
        try {
            if (f38795a == null) {
                f38795a = new HashMap<>();
            }
            serviceWorkerController = f38795a.get(Integer.valueOf(i11));
            if (serviceWorkerController == null) {
                serviceWorkerController = new ServiceWorkerController(SDKFactory.m46932c(i11));
                f38795a.put(Integer.valueOf(i11), serviceWorkerController);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return serviceWorkerController;
    }

    public static ServiceWorkerController getInstance() {
        return m46852a(SDKFactory.m46940e());
    }

    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("doesn't implement Cloneable");
    }

    public ServiceWorkerWebSettings getServiceWorkerWebSettings() {
        return this.f38796b.getServiceWorkerWebSettings();
    }

    public void setServiceWorkerClient(ServiceWorkerClient serviceWorkerClient) {
        this.f38796b.setServiceWorkerClient(serviceWorkerClient);
    }

    public static ServiceWorkerController getInstance(WebView webView) {
        return m46852a(webView.getCurrentViewCoreType());
    }
}
