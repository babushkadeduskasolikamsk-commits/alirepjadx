package com.taobao.process.interaction.api;

import android.app.Application;
import com.taobao.process.interaction.annotation.DefaultImpl;
import com.taobao.process.interaction.common.Proxiable;

@DefaultImpl("com.taobao.process.interaction.ipc.DefaultIpcInitiator")
/* loaded from: classes.dex */
public interface IpcInitiator extends Proxiable {
    Class getRemoteCallClass();

    void initIpc(Application application);
}
