package com.taobao.process.interaction.ipc;

import com.taobao.process.interaction.api.ServiceBeanManager;
import com.taobao.process.interaction.data.IPCParameter;
import com.taobao.process.interaction.data.IPCResult;

/* loaded from: classes5.dex */
public interface LocalCallRetryHandler {
    boolean retryLocalCall(IPCParameter iPCParameter, IPCResult iPCResult, ServiceBeanManager serviceBeanManager, int i11);
}
