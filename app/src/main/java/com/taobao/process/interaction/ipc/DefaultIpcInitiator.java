package com.taobao.process.interaction.ipc;

import android.app.Application;
import android.content.Intent;
import com.taobao.process.interaction.BaseEntry;
import com.taobao.process.interaction.api.IpcInitiator;
import com.taobao.process.interaction.api.PRRemoteCallerProxy;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.ipc.uniform.IRemoteCaller;
import com.taobao.process.interaction.lifecycle.InsideLifeCycleCallback;
import com.taobao.process.interaction.service.RemoteCallService;
import com.taobao.process.interaction.service.RemoteStubService;
import com.taobao.process.interaction.service.ServerSideRemoteCaller;
import com.taobao.process.interaction.utils.ProcessUtils;

/* loaded from: classes.dex */
public class DefaultIpcInitiator implements IpcInitiator {
    private static final String TAG = "DefaultIpcInitiator";

    @Override // com.taobao.process.interaction.api.IpcInitiator
    public Class getRemoteCallClass() {
        return RemoteCallService.class;
    }

    @Override // com.taobao.process.interaction.api.IpcInitiator
    public void initIpc(Application application) {
        if (ProcessUtils.isMainProcess()) {
            application.startService(new Intent(application, (Class<?>) RemoteCallService.class));
            ((PRRemoteCallerProxy) PRProxy.get(PRRemoteCallerProxy.class)).registerServiceBean(IRemoteCaller.class, new ServerSideRemoteCaller(BaseEntry.getExtensionManager()));
            application.registerActivityLifecycleCallbacks(new InsideLifeCycleCallback(true));
            return;
        }
        int lpid = ProcessUtils.getLpid();
        Class cls = lpid != 1 ? lpid != 2 ? lpid != 3 ? lpid != 4 ? lpid != 5 ? null : RemoteStubService.RemoteStubService5.class : RemoteStubService.RemoteStubService4.class : RemoteStubService.RemoteStubService3.class : RemoteStubService.RemoteStubService2.class : RemoteStubService.RemoteStubService1.class;
        if (cls == null) {
            return;
        }
        application.startService(new Intent(application, (Class<?>) cls));
        RemoteCallClient.prepare();
        application.registerActivityLifecycleCallbacks(new InsideLifeCycleCallback(false));
    }
}
