package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.AbstractC2995m;
import androidx.work.impl.C2949e0;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import p697w4.AbstractC22659m;

/* loaded from: classes3.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f10635a = AbstractC2995m.m14049i("ConstrntProxyUpdtRecvr");

    /* renamed from: androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$a */
    public class RunnableC2937a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Intent f10636a;

        /* renamed from: b */
        public final /* synthetic */ Context f10637b;

        /* renamed from: c */
        public final /* synthetic */ BroadcastReceiver.PendingResult f10638c;

        public RunnableC2937a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f10636a = intent;
            this.f10637b = context;
            this.f10638c = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.f10636a.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.f10636a.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.f10636a.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.f10636a.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                AbstractC2995m.m14047e().mo14050a(ConstraintProxyUpdateReceiver.f10635a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                AbstractC22659m.m72196a(this.f10637b, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                AbstractC22659m.m72196a(this.f10637b, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                AbstractC22659m.m72196a(this.f10637b, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                AbstractC22659m.m72196a(this.f10637b, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f10638c.finish();
            }
        }
    }

    /* renamed from: a */
    public static Intent m13835a(Context context, boolean z11, boolean z12, boolean z13, boolean z14) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z11).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z12).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z13).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z14);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            C2949e0.m13893p(context).m13908v().mo72564c(new RunnableC2937a(intent, context, goAsync()));
            return;
        }
        AbstractC2995m.m14047e().mo14050a(f10635a, "Ignoring unknown action " + action);
    }
}
