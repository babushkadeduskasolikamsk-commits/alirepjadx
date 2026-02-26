package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.internal.AppMetricaService;

/* renamed from: io.appmetrica.analytics.impl.Fj */
/* loaded from: classes6.dex */
public abstract class AbstractC15629Fj {

    /* renamed from: a */
    public static final SafePackageManager f46117a = new SafePackageManager();

    /* renamed from: a */
    public static Intent m53810a(Context context) {
        Bundle bundle;
        Intent intentAddFlags = new Intent(context, (Class<?>) AppMetricaService.class).setAction("io.appmetrica.analytics.IAppMetricaService").setData(new Uri.Builder().scheme("appmetrica").authority(context.getPackageName()).build()).addFlags(32);
        try {
            bundle = f46117a.getApplicationInfo(context, context.getPackageName(), 128).metaData;
            if (bundle == null) {
                bundle = new Bundle();
            }
        } catch (Throwable unused) {
            bundle = new Bundle();
        }
        Intent intentPutExtras = intentAddFlags.putExtras(bundle);
        intentPutExtras.setData(intentPutExtras.getData().buildUpon().path("client").appendQueryParameter(IpcMessageConstants.EXTRA_PID, String.valueOf(Process.myPid())).appendQueryParameter("psid", C16035We.f47022c).build());
        ScreenInfo screenInfoM55583a = C16736yi.m55582a(context).m55583a();
        intentPutExtras.putExtra("screen_size", screenInfoM55583a == null ? null : AbstractC16055Xa.m54429a(screenInfoM55583a));
        return intentPutExtras.setPackage(context.getApplicationContext().getPackageName());
    }
}
