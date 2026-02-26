package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.D1 */
/* loaded from: classes6.dex */
public final class C15561D1 extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ Bundle f45980a;

    /* renamed from: b */
    public final /* synthetic */ C15586E1 f45981b;

    public C15561D1(C15586E1 c15586e1, Bundle bundle) {
        this.f45981b = c15586e1;
        this.f45980a = bundle;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f45981b.f46041b.pauseUserSession(this.f45980a);
    }
}
