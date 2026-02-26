package com.taobao.process.interaction.lifecycle.ipc;

import android.app.Activity;
import android.os.Bundle;
import com.taobao.process.interaction.annotation.AutoGenerate;
import com.taobao.process.interaction.annotation.Remote;
import com.taobao.process.interaction.common.Proxiable;
import com.taobao.process.interaction.extension.Extension;

@Remote
@AutoGenerate
/* loaded from: classes.dex */
public interface IIPCLifeCycleProxy extends Extension, Proxiable {
    void onActivityCreated(int i11, int i12, Activity activity, Bundle bundle);

    void onActivityDestroyed(int i11, int i12, Activity activity, Bundle bundle);

    void onActivityPaused(int i11, int i12, Activity activity, Bundle bundle);

    void onActivityResumed(int i11, int i12, Activity activity, Bundle bundle);

    void onActivitySaveInstanceState(int i11, int i12, Activity activity, Bundle bundle);

    void onActivityStarted(int i11, int i12, Activity activity, Bundle bundle);

    void onActivityStopped(int i11, int i12, Activity activity, Bundle bundle);

    void onProcessDestroyed(int i11, Bundle bundle);
}
