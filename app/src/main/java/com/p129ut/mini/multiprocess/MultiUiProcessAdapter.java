package com.p129ut.mini.multiprocess;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import com.p129ut.mini.UTTracker;
import com.p129ut.mini.module.process.AbsMultiProcessAdapter;
import com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy;
import com.p129ut.mini.multiprocess.tbadapter.UTSubProcessMethodExtension;
import com.p129ut.mini.multiprocess.tbadapter.UTSubProcessProxyImpl;
import com.taobao.process.interaction.BaseEntry;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.extension.registry.ExtensionMetaInfo;
import com.taobao.process.interaction.lifecycle.MainProcessLifeManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class MultiUiProcessAdapter extends AbsMultiProcessAdapter {
    @Override // com.p129ut.mini.module.process.AbsMultiProcessAdapter
    public Class<? extends UTTracker> getSubProcessUTTrackerClass() {
        return SubProcessUTTracker.class;
    }

    @Override // com.p129ut.mini.module.process.AbsMultiProcessAdapter
    public Class<? extends WVApiPlugin> getSubProcessWVApiPluginClass() {
        return SubProcessWVUserTrack.class;
    }

    @Override // com.p129ut.mini.module.process.AbsMultiProcessAdapter
    public void initProxy() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ExtensionMetaInfo("UserTracker", UTSubProcessMethodExtension.class.getName(), Collections.singletonList(IUTSubProcessProxy.UTSubProcessMethod.class.getName())));
        BaseEntry.registerExtension(arrayList);
        PRProxy.set(IUTSubProcessProxy.class, new UTSubProcessProxyImpl());
    }

    @Override // com.p129ut.mini.module.process.AbsMultiProcessAdapter
    public abstract boolean isUiSubProcess();

    @Override // com.p129ut.mini.module.process.AbsMultiProcessAdapter
    public void registerActivityLifecycleCallbacks() {
        MainProcessLifeManager.getInstance().registerActivityLifecycleCallbacks(new UTMultiProcessLifeCycleCallback());
    }
}
