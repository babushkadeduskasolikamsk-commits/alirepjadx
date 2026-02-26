package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.AbstractC2995m;
import kotlin.jvm.internal.Intrinsics;
import p615t4.AbstractC21743e;
import p615t4.AbstractC21745g;
import p732x4.InterfaceC22905c;

/* loaded from: classes.dex */
public abstract class BroadcastReceiverConstraintTracker extends AbstractC21745g {

    /* renamed from: f */
    public final BroadcastReceiver f10688f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BroadcastReceiverConstraintTracker(Context context, InterfaceC22905c taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        this.f10688f = new BroadcastReceiver() { // from class: androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                this.f10689a.mo13888k(intent);
            }
        };
    }

    @Override // p615t4.AbstractC21745g
    /* renamed from: h */
    public void mo13885h() {
        AbstractC2995m.m14047e().mo14050a(AbstractC21743e.f64160a, getClass().getSimpleName() + ": registering receiver");
        m69575d().registerReceiver(this.f10688f, mo13887j());
    }

    @Override // p615t4.AbstractC21745g
    /* renamed from: i */
    public void mo13886i() {
        AbstractC2995m.m14047e().mo14050a(AbstractC21743e.f64160a, getClass().getSimpleName() + ": unregistering receiver");
        m69575d().unregisterReceiver(this.f10688f);
    }

    /* renamed from: j */
    public abstract IntentFilter mo13887j();

    /* renamed from: k */
    public abstract void mo13888k(Intent intent);
}
