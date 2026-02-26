package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.A1 */
/* loaded from: classes6.dex */
public final class C15486A1 extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ Intent f45855a;

    /* renamed from: b */
    public final /* synthetic */ C15586E1 f45856b;

    public C15486A1(C15586E1 c15586e1, Intent intent) {
        this.f45856b = c15586e1;
        this.f45855a = intent;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f45856b.f46041b.mo53765b(this.f45855a);
    }
}
