package com.taobao.process.interaction.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.process.interaction.utils.ProcessUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class MainProcessLifeManager implements MultiProcessLifeCycleCallback {
    private static final String TAG = "MainProcessLifeManager";
    private static volatile MainProcessLifeManager sInstance;
    private static boolean sIsMainProcess;
    private Handler mHandler;
    private List<MultiProcessLifeCycleCallback> mList = new ArrayList();
    private Map<Integer, List<Integer>> mMap = new ConcurrentHashMap();

    public MainProcessLifeManager() {
        sIsMainProcess = ProcessUtils.isMainProcess();
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    public static MainProcessLifeManager getInstance() {
        if (sInstance == null) {
            synchronized (MainProcessLifeManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new MainProcessLifeManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityCreated(int i11, int i12, Activity activity, Bundle bundle) {
        if (sIsMainProcess) {
            Log.e(TAG, "onActivityCreated:" + i11 + AVFSCacheConstants.COMMA_SEP + i12);
            Iterator<MultiProcessLifeCycleCallback> it = this.mList.iterator();
            while (it.hasNext()) {
                it.next().onActivityCreated(i11, i12, activity, bundle);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityDestroyed(int i11, int i12, Activity activity) {
        if (sIsMainProcess) {
            Iterator<MultiProcessLifeCycleCallback> it = this.mList.iterator();
            while (it.hasNext()) {
                it.next().onActivityDestroyed(i11, i12, activity);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityPaused(int i11, int i12, Activity activity) {
        if (sIsMainProcess) {
            Iterator<MultiProcessLifeCycleCallback> it = this.mList.iterator();
            while (it.hasNext()) {
                it.next().onActivityPaused(i11, i12, activity);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityResumed(int i11, int i12, Activity activity) {
        if (sIsMainProcess) {
            Iterator<MultiProcessLifeCycleCallback> it = this.mList.iterator();
            while (it.hasNext()) {
                it.next().onActivityResumed(i11, i12, activity);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivitySaveInstanceState(int i11, int i12, Activity activity, Bundle bundle) {
        if (sIsMainProcess) {
            Iterator<MultiProcessLifeCycleCallback> it = this.mList.iterator();
            while (it.hasNext()) {
                it.next().onActivitySaveInstanceState(i11, i12, activity, bundle);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityStarted(int i11, int i12, Activity activity) {
        if (sIsMainProcess) {
            if (i11 != Process.myPid()) {
                if (!this.mMap.containsKey(Integer.valueOf(i11))) {
                    this.mMap.put(Integer.valueOf(i11), new ArrayList());
                }
                this.mMap.get(Integer.valueOf(i11)).add(Integer.valueOf(i12));
            }
            Iterator<MultiProcessLifeCycleCallback> it = this.mList.iterator();
            while (it.hasNext()) {
                it.next().onActivityStarted(i11, i12, activity);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityStopped(int i11, int i12, Activity activity) {
        if (sIsMainProcess) {
            if (i11 != Process.myPid()) {
                if (!this.mMap.containsKey(Integer.valueOf(i11))) {
                    this.mMap.put(Integer.valueOf(i11), new ArrayList());
                }
                Iterator<Integer> it = this.mMap.get(Integer.valueOf(i11)).iterator();
                while (it.hasNext()) {
                    if (it.next().intValue() == i12) {
                        it.remove();
                    }
                }
            }
            Iterator<MultiProcessLifeCycleCallback> it2 = this.mList.iterator();
            while (it2.hasNext()) {
                it2.next().onActivityStopped(i11, i12, activity);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onProcessDestroyed(int i11) {
        if (sIsMainProcess) {
            if (i11 != Process.myPid() && this.mMap.containsKey(Integer.valueOf(i11)) && this.mMap.get(Integer.valueOf(i11)).size() > 0) {
                Iterator<Integer> it = this.mMap.get(Integer.valueOf(i11)).iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    Log.e(TAG, "onProcessDestroyed fallback event:" + i11 + AVFSCacheConstants.COMMA_SEP + iIntValue);
                    onActivityStopped(i11, iIntValue, null);
                }
            }
            Iterator<MultiProcessLifeCycleCallback> it2 = this.mList.iterator();
            while (it2.hasNext()) {
                it2.next().onProcessDestroyed(i11);
            }
        }
    }

    public void registerActivityLifecycleCallbacks(MultiProcessLifeCycleCallback multiProcessLifeCycleCallback) {
        if (!sIsMainProcess || this.mList.contains(multiProcessLifeCycleCallback)) {
            return;
        }
        this.mList.add(multiProcessLifeCycleCallback);
    }

    public void unregisterActivityLifecycleCallbacks(MultiProcessLifeCycleCallback multiProcessLifeCycleCallback) {
        if (sIsMainProcess) {
            this.mList.remove(multiProcessLifeCycleCallback);
        }
    }
}
