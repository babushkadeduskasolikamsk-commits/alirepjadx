package com.aliexpress.module.traffic.src;

import androidx.view.InterfaceC2176u;
import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import com.aliexpress.module.traffic.service.constants.TrafficConstants;
import dk.C14059a;

/* loaded from: classes.dex */
public class TrafficLifecycleObserver implements InterfaceC2176u {
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onMoveToBackground() {
        C14059a.m49704b().m49715l(TrafficConstants.KEY_SOURCE_APP);
    }
}
