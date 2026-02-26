package p615t4;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import androidx.work.AbstractC2995m;
import androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker;
import kotlin.jvm.internal.Intrinsics;
import p543r4.C20652b;
import p732x4.InterfaceC22905c;

/* renamed from: t4.k */
/* loaded from: classes3.dex */
public final class C21749k extends BroadcastReceiverConstraintTracker {

    /* renamed from: g */
    public final ConnectivityManager f64173g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21749k(Context context, InterfaceC22905c taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Object systemService = m69575d().getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f64173g = (ConnectivityManager) systemService;
    }

    @Override // androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker
    /* renamed from: j */
    public IntentFilter mo13887j() {
        return new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    }

    @Override // androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker
    /* renamed from: k */
    public void mo13888k(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            AbstractC2995m.m14047e().mo14050a(AbstractC21748j.f64172a, "Network broadcast received");
            m69577g(AbstractC21748j.m69583c(this.f64173g));
        }
    }

    @Override // p615t4.AbstractC21745g
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C20652b mo69565e() {
        return AbstractC21748j.m69583c(this.f64173g);
    }
}
