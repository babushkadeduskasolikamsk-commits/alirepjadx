package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.AbstractC2995m;
import androidx.work.impl.C2949e0;

/* loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f10640a = AbstractC2995m.m14049i("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC2995m.m14047e().mo14050a(f10640a, "Received intent " + intent);
        if (Build.VERSION.SDK_INT < 23) {
            context.startService(C2938a.m13841e(context));
            return;
        }
        try {
            C2949e0.m13893p(context).m13912z(goAsync());
        } catch (IllegalStateException e11) {
            AbstractC2995m.m14047e().mo14053d(f10640a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e11);
        }
    }
}
