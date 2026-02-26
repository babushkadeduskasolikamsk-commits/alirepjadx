package com.taobao.process.interaction.api;

import android.content.Context;
import com.taobao.process.interaction.ipc.uniform.IIPCManager;

/* loaded from: classes.dex */
public interface IPCContextManager {
    IPCCallManager getIpcCallManager();

    LocalCallManager getLocalCallManager();

    ServiceBeanManager getServiceBeanManager();

    void init(Context context, IIPCManager iIPCManager);

    void resetIIPCManager();
}
