package io.appmetrica.analytics.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.BiConsumer;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* renamed from: io.appmetrica.analytics.impl.H2 */
/* loaded from: classes6.dex */
public final class C15662H2 extends BroadcastReceiver {

    /* renamed from: a */
    public final BiConsumer f46181a;

    /* renamed from: b */
    public final ICommonExecutor f46182b;

    public C15662H2(C16221e3 c16221e3, ICommonExecutor iCommonExecutor) {
        this.f46181a = c16221e3;
        this.f46182b = iCommonExecutor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f46182b.execute(new RunnableC15637G2(this, context, intent));
    }
}
