package com.taobao.process.interaction.lifecycle.ipc;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.taobao.process.interaction.api.MonitorService;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.lifecycle.InsideLifeCycleCallback;
import com.taobao.process.interaction.lifecycle.MainProcessLifeManager;
import com.taobao.process.interaction.utils.ProcessUtils;
import com.taobao.process.interaction.utils.log.PLogger;

/* loaded from: classes.dex */
public class IPCLifeCycleExtension implements IIPCLifeCycleProxy {
    private static final String TAG = "IPCLifeCycleExtension";
    long mLastTimeStamp = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public void checkTimeStamp(final Bundle bundle) {
        if (!ProcessUtils.isUiThread()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.process.interaction.lifecycle.ipc.IPCLifeCycleExtension.9
                @Override // java.lang.Runnable
                public void run() {
                    long j11 = bundle.getLong(InsideLifeCycleCallback.KEY_DISPATCH_TIME, 0L);
                    if (j11 > 0) {
                        IPCLifeCycleExtension iPCLifeCycleExtension = IPCLifeCycleExtension.this;
                        if (iPCLifeCycleExtension.mLastTimeStamp <= j11) {
                            iPCLifeCycleExtension.mLastTimeStamp = j11;
                        } else {
                            PLogger.m46642d(IPCLifeCycleExtension.TAG, "timeStamp error");
                            ((MonitorService) PRProxy.get(MonitorService.class)).monitorLifecycleErrorCount();
                        }
                    }
                }
            });
            return;
        }
        long j11 = bundle.getLong(InsideLifeCycleCallback.KEY_DISPATCH_TIME, 0L);
        if (j11 > 0) {
            if (this.mLastTimeStamp <= j11) {
                this.mLastTimeStamp = j11;
            } else {
                PLogger.m46642d(TAG, "timeStamp error");
                ((MonitorService) PRProxy.get(MonitorService.class)).monitorLifecycleErrorCount();
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.ipc.IIPCLifeCycleProxy
    public void onActivityCreated(final int i11, final int i12, final Activity activity, final Bundle bundle) {
        checkTimeStamp(bundle);
        final boolean zContainsKey = bundle.containsKey(InsideLifeCycleCallback.KEY_NULL_BUNDLE);
        if (!ProcessUtils.isUiThread()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.process.interaction.lifecycle.ipc.IPCLifeCycleExtension.8
                @Override // java.lang.Runnable
                public void run() {
                    MainProcessLifeManager.getInstance().onActivityCreated(i11, i12, activity, zContainsKey ? null : bundle);
                }
            });
            return;
        }
        MainProcessLifeManager mainProcessLifeManager = MainProcessLifeManager.getInstance();
        if (zContainsKey) {
            bundle = null;
        }
        mainProcessLifeManager.onActivityCreated(i11, i12, activity, bundle);
    }

    @Override // com.taobao.process.interaction.lifecycle.ipc.IIPCLifeCycleProxy
    public void onActivityDestroyed(final int i11, final int i12, final Activity activity, Bundle bundle) {
        checkTimeStamp(bundle);
        if (ProcessUtils.isUiThread()) {
            MainProcessLifeManager.getInstance().onActivityDestroyed(i11, i12, activity);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.process.interaction.lifecycle.ipc.IPCLifeCycleExtension.7
                @Override // java.lang.Runnable
                public void run() {
                    MainProcessLifeManager.getInstance().onActivityDestroyed(i11, i12, activity);
                }
            });
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.ipc.IIPCLifeCycleProxy
    public void onActivityPaused(final int i11, final int i12, final Activity activity, Bundle bundle) {
        checkTimeStamp(bundle);
        if (ProcessUtils.isUiThread()) {
            MainProcessLifeManager.getInstance().onActivityPaused(i11, i12, activity);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.process.interaction.lifecycle.ipc.IPCLifeCycleExtension.6
                @Override // java.lang.Runnable
                public void run() {
                    MainProcessLifeManager.getInstance().onActivityPaused(i11, i12, activity);
                }
            });
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.ipc.IIPCLifeCycleProxy
    public void onActivityResumed(final int i11, final int i12, final Activity activity, Bundle bundle) {
        checkTimeStamp(bundle);
        if (ProcessUtils.isUiThread()) {
            MainProcessLifeManager.getInstance().onActivityResumed(i11, i12, activity);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.process.interaction.lifecycle.ipc.IPCLifeCycleExtension.5
                @Override // java.lang.Runnable
                public void run() {
                    MainProcessLifeManager.getInstance().onActivityResumed(i11, i12, activity);
                }
            });
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.ipc.IIPCLifeCycleProxy
    public void onActivitySaveInstanceState(final int i11, final int i12, final Activity activity, final Bundle bundle) {
        checkTimeStamp(bundle);
        final boolean zContainsKey = bundle.containsKey(InsideLifeCycleCallback.KEY_NULL_BUNDLE);
        if (!ProcessUtils.isUiThread()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.process.interaction.lifecycle.ipc.IPCLifeCycleExtension.4
                @Override // java.lang.Runnable
                public void run() {
                    MainProcessLifeManager.getInstance().onActivitySaveInstanceState(i11, i12, activity, zContainsKey ? null : bundle);
                }
            });
            return;
        }
        MainProcessLifeManager mainProcessLifeManager = MainProcessLifeManager.getInstance();
        if (zContainsKey) {
            bundle = null;
        }
        mainProcessLifeManager.onActivitySaveInstanceState(i11, i12, activity, bundle);
    }

    @Override // com.taobao.process.interaction.lifecycle.ipc.IIPCLifeCycleProxy
    public void onActivityStarted(final int i11, final int i12, final Activity activity, final Bundle bundle) {
        checkTimeStamp(bundle);
        if (ProcessUtils.isUiThread()) {
            MainProcessLifeManager.getInstance().onActivityStarted(i11, i12, activity);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.process.interaction.lifecycle.ipc.IPCLifeCycleExtension.3
                @Override // java.lang.Runnable
                public void run() {
                    IPCLifeCycleExtension.this.checkTimeStamp(bundle);
                    MainProcessLifeManager.getInstance().onActivityStarted(i11, i12, activity);
                }
            });
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.ipc.IIPCLifeCycleProxy
    public void onActivityStopped(final int i11, final int i12, final Activity activity, final Bundle bundle) {
        checkTimeStamp(bundle);
        if (ProcessUtils.isUiThread()) {
            MainProcessLifeManager.getInstance().onActivityStopped(i11, i12, activity);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.process.interaction.lifecycle.ipc.IPCLifeCycleExtension.1
                @Override // java.lang.Runnable
                public void run() {
                    IPCLifeCycleExtension.this.checkTimeStamp(bundle);
                    MainProcessLifeManager.getInstance().onActivityStopped(i11, i12, activity);
                }
            });
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.ipc.IIPCLifeCycleProxy
    public void onProcessDestroyed(final int i11, final Bundle bundle) {
        if (ProcessUtils.isUiThread()) {
            MainProcessLifeManager.getInstance().onProcessDestroyed(i11);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.process.interaction.lifecycle.ipc.IPCLifeCycleExtension.2
                @Override // java.lang.Runnable
                public void run() {
                    IPCLifeCycleExtension.this.checkTimeStamp(bundle);
                    MainProcessLifeManager.getInstance().onProcessDestroyed(i11);
                }
            });
        }
    }
}
