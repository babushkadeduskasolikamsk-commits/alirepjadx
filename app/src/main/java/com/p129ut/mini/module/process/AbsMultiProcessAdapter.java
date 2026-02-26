package com.p129ut.mini.module.process;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import com.p129ut.mini.UTTracker;

/* loaded from: classes.dex */
public abstract class AbsMultiProcessAdapter {
    public abstract Class<? extends UTTracker> getSubProcessUTTrackerClass();

    public abstract Class<? extends WVApiPlugin> getSubProcessWVApiPluginClass();

    public abstract void initProxy();

    public abstract boolean isUiSubProcess();

    public abstract void registerActivityLifecycleCallbacks();
}
