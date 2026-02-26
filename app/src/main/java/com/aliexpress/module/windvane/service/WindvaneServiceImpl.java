package com.aliexpress.module.windvane.service;

import android.app.Application;
import com.aliexpress.module.windvane.plugin.mtop.AeMtopWvPlugin;

/* loaded from: classes.dex */
public class WindvaneServiceImpl extends IWindvaneService {
    @Override // p548r9.AbstractC20694c
    public void init(Application application) {
    }

    @Override // com.aliexpress.module.windvane.service.IWindvaneService
    public void registerAeMtopWvPlugin() {
        AeMtopWvPlugin.register();
    }
}
