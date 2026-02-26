package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import io.appmetrica.analytics.internal.AppMetricaService;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Ij */
/* loaded from: classes6.dex */
public final class C15704Ij implements ServiceWakeLock {

    /* renamed from: a */
    public final Context f46260a;

    /* renamed from: b */
    public final C15679Hj f46261b;

    /* renamed from: c */
    public final HashMap f46262c = new HashMap();

    public C15704Ij(@NotNull Context context, @NotNull C15679Hj c15679Hj) {
        this.f46260a = context;
        this.f46261b = c15679Hj;
    }

    @NotNull
    /* renamed from: a */
    public final String m53906a(@NotNull String str) {
        return "io.appmetrica.analytics.ACTION_SERVICE_WAKELOCK." + str;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock
    public final synchronized boolean acquireWakeLock(@NotNull String str) {
        try {
            if (this.f46262c.get(str) == null) {
                HashMap map = this.f46262c;
                C15679Hj c15679Hj = this.f46261b;
                Context context = this.f46260a;
                String strM53906a = m53906a(str);
                c15679Hj.f46221a.getClass();
                Intent intent = new Intent(context, (Class<?>) AppMetricaService.class);
                intent.setAction(strM53906a);
                ServiceConnectionC15654Gj serviceConnectionC15654Gj = new ServiceConnectionC15654Gj();
                try {
                    context.bindService(intent, serviceConnectionC15654Gj, 1);
                } catch (Throwable unused) {
                    serviceConnectionC15654Gj = null;
                }
                map.put(str, serviceConnectionC15654Gj);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f46262c.get(str) != null;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock
    public final synchronized void releaseWakeLock(@NotNull String str) {
        ServiceConnection serviceConnection = (ServiceConnection) this.f46262c.get(str);
        if (serviceConnection != null) {
            C15679Hj c15679Hj = this.f46261b;
            m53906a(str);
            Context context = this.f46260a;
            c15679Hj.getClass();
            try {
                context.unbindService(serviceConnection);
            } catch (Throwable unused) {
            }
        }
    }
}
