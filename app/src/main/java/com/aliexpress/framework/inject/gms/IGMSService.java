package com.aliexpress.framework.inject.gms;

import android.app.Application;
import android.content.Context;
import er.InterfaceC14288a;
import er.InterfaceC14289b;
import p548r9.AbstractC20694c;

/* loaded from: classes4.dex */
public abstract class IGMSService extends AbstractC20694c {
    public abstract String getAdid(Context context);

    public abstract void getAdid(Context context, InterfaceC14288a interfaceC14288a);

    @Override // p548r9.AbstractC20694c
    public void init(Application application) {
    }

    public abstract void isLimitAdTrackingEnabled(Context context, InterfaceC14289b interfaceC14289b);

    public abstract boolean isLimitAdTrackingEnabled(Context context);
}
