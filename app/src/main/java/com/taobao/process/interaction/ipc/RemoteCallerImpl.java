package com.taobao.process.interaction.ipc;

import android.util.Log;
import com.taobao.process.interaction.api.PRRemoteCallerProxy;
import com.taobao.process.interaction.api.ServiceBeanManager;
import com.taobao.process.interaction.ipc.uniform.UniformIpcUtils;
import com.taobao.process.interaction.utils.log.PLogger;

/* loaded from: classes.dex */
public class RemoteCallerImpl implements PRRemoteCallerProxy {
    private static final String TAG = "RemoteCallerImpl";

    @Override // com.taobao.process.interaction.api.PRRemoteCallerProxy
    public <T> T getRemoteCaller(Class<T> cls) {
        return (T) RemoteCallClient.getIpcProxy(cls);
    }

    @Override // com.taobao.process.interaction.api.PRRemoteCallerProxy
    public <T> void registerServiceBean(Class<T> cls, T t11) {
        try {
            PLogger.m46642d(TAG, "RemoteCallerImpl registerServiceBean interfaceClassName " + cls + " object " + t11);
            ServiceBeanManager serviceBeanManager = UniformIpcUtils.getServiceBeanManager();
            if (serviceBeanManager != null) {
                serviceBeanManager.register(cls.getName(), t11);
            }
        } catch (Exception e11) {
            PLogger.m46643e(TAG, Log.getStackTraceString(e11));
        }
    }
}
