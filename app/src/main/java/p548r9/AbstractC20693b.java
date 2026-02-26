package p548r9;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;

/* renamed from: r9.b */
/* loaded from: classes4.dex */
public abstract class AbstractC20693b {
    /* renamed from: a */
    public static void m66196a(Context context, BroadcastReceiver broadcastReceiver, String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            context.registerReceiver(broadcastReceiver, new IntentFilter(str), 4);
        } else {
            context.registerReceiver(broadcastReceiver, new IntentFilter(str));
        }
    }

    /* renamed from: b */
    public static void m66197b(Context context, BroadcastReceiver broadcastReceiver) {
        context.unregisterReceiver(broadcastReceiver);
    }
}
