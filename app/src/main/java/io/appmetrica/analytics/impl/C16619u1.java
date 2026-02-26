package io.appmetrica.analytics.impl;

import android.content.res.Configuration;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.u1 */
/* loaded from: classes6.dex */
public final class C16619u1 extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ Configuration f48677a;

    /* renamed from: b */
    public final /* synthetic */ C15586E1 f48678b;

    public C16619u1(C15586E1 c15586e1, Configuration configuration) {
        this.f48678b = c15586e1;
        this.f48677a = configuration;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f48678b.f46041b.onConfigurationChanged(this.f48677a);
    }
}
