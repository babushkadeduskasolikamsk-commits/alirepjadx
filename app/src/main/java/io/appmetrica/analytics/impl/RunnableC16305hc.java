package io.appmetrica.analytics.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ServiceInfo;
import io.appmetrica.analytics.internal.AppMetricaService;

/* renamed from: io.appmetrica.analytics.impl.hc */
/* loaded from: classes6.dex */
public final class RunnableC16305hc implements Runnable {

    /* renamed from: a */
    public final Context f47823a;

    public RunnableC16305hc(Context context) {
        this.f47823a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f47823a;
        try {
            ServiceInfo[] serviceInfoArr = AbstractC16330ic.f47907a.getPackageInfo(context, context.getPackageName(), 516).services;
            if (serviceInfoArr != null) {
                for (ServiceInfo serviceInfo : serviceInfoArr) {
                    if (AppMetricaService.class.getName().equals(serviceInfo.name) && !serviceInfo.enabled) {
                        AbstractC16330ic.f47907a.setComponentEnabledSetting(context, new ComponentName(context, (Class<?>) AppMetricaService.class), 1, 1);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
