package com.aliexpress.app.init;

import android.content.Context;
import com.p117my.tracker.MyTracker;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTTracker;
import kotlin.jvm.internal.Intrinsics;
import p516qe.C20464a;

/* renamed from: com.aliexpress.app.init.s */
/* loaded from: classes.dex */
public final class C7729s extends Thread {

    /* renamed from: a */
    public final Context f23806a;

    public C7729s(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23806a = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IllegalAccessException, InstantiationException {
        String instanceId = MyTracker.getInstanceId(this.f23806a);
        String strM65449a = C20464a.f60187a.m65449a();
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        defaultTracker.setGlobalProperty("MyTrackerInstanceId", instanceId);
        defaultTracker.setGlobalProperty("AdjustID", strM65449a);
    }
}
