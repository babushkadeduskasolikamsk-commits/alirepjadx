package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.work.AbstractC2995m;
import androidx.work.C2996n;
import androidx.work.WorkManager;
import androidx.work.impl.workers.DiagnosticsWorker;

@RestrictTo
/* loaded from: classes3.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f10692a = AbstractC2995m.m14049i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        AbstractC2995m.m14047e().mo14050a(f10692a, "Requesting diagnostics");
        try {
            WorkManager.m13716h(context).m13719b(C2996n.m14059e(DiagnosticsWorker.class));
        } catch (IllegalStateException e11) {
            AbstractC2995m.m14047e().mo14053d(f10692a, "WorkManager is not initialized", e11);
        }
    }
}
