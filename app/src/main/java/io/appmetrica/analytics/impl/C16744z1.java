package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.z1 */
/* loaded from: classes6.dex */
public final class C16744z1 extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ Intent f48918a;

    /* renamed from: b */
    public final /* synthetic */ C15586E1 f48919b;

    public C16744z1(C15586E1 c15586e1, Intent intent) {
        this.f48919b = c15586e1;
        this.f48918a = intent;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f48919b.f46041b.mo53766c(this.f48918a);
    }
}
