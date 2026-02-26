package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.AbstractC2995m;
import androidx.work.C2924c;
import androidx.work.NetworkType;
import java.util.Iterator;
import java.util.List;
import p667v4.C22387u;

/* loaded from: classes3.dex */
public abstract class ConstraintProxy extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f10634a = AbstractC2995m.m14049i("ConstraintProxy");

    public static class BatteryChargingProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    public static class BatteryNotLowProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    public static class NetworkStateProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    public static class StorageNotLowProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    /* renamed from: a */
    public static void m13834a(Context context, List list) {
        Iterator it = list.iterator();
        boolean zM13760f = false;
        boolean zM13761g = false;
        boolean zM13763i = false;
        boolean z11 = false;
        while (it.hasNext()) {
            C2924c c2924c = ((C22387u) it.next()).f66487j;
            zM13760f |= c2924c.m13760f();
            zM13761g |= c2924c.m13761g();
            zM13763i |= c2924c.m13763i();
            z11 |= c2924c.m13758d() != NetworkType.NOT_REQUIRED;
            if (zM13760f && zM13761g && zM13763i && z11) {
                break;
            }
        }
        context.sendBroadcast(ConstraintProxyUpdateReceiver.m13835a(context, zM13760f, zM13761g, zM13763i, z11));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC2995m.m14047e().mo14050a(f10634a, "onReceive : " + intent);
        context.startService(C2938a.m13838a(context));
    }
}
