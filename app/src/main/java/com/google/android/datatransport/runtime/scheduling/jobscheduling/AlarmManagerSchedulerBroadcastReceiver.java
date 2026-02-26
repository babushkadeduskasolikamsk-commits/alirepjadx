package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import bz.AbstractC3485p;
import bz.C3490u;
import com.alibaba.analytics.core.model.Log;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import mz.AbstractC19259a;

/* loaded from: classes3.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    /* renamed from: a */
    public static /* synthetic */ void m33604a() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter(Log.FIELD_NAME_PRIORITY)).intValue();
        int i11 = intent.getExtras().getInt("attemptNumber");
        C3490u.m15452f(context);
        AbstractC3485p.a aVarMo15412d = AbstractC3485p.m15440a().mo15410b(queryParameter).mo15412d(AbstractC19259a.m61812b(iIntValue));
        if (queryParameter2 != null) {
            aVarMo15412d.mo15411c(Base64.decode(queryParameter2, 0));
        }
        C3490u.m15450c().m15454e().m55908m(aVarMo15412d.mo15409a(), i11, new Runnable() { // from class: iz.a
            @Override // java.lang.Runnable
            public final void run() {
                AlarmManagerSchedulerBroadcastReceiver.m33604a();
            }
        });
    }
}
