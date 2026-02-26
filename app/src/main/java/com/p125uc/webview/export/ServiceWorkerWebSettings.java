package com.p125uc.webview.export;

import com.p125uc.webview.export.annotations.Api;

@Api
/* loaded from: classes5.dex */
public abstract class ServiceWorkerWebSettings {
    public abstract boolean getAllowContentAccess();

    public abstract boolean getAllowFileAccess();

    public abstract boolean getBlockNetworkLoads();

    public abstract int getCacheMode();

    public abstract void setAllowContentAccess(boolean z11);

    public abstract void setAllowFileAccess(boolean z11);

    public abstract void setBlockNetworkLoads(boolean z11);

    public abstract void setCacheMode(int i11);
}
