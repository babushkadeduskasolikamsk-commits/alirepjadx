package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.C1 */
/* loaded from: classes6.dex */
public final class C15536C1 extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ Bundle f45949a;

    /* renamed from: b */
    public final /* synthetic */ C15586E1 f45950b;

    public C15536C1(C15586E1 c15586e1, Bundle bundle) {
        this.f45950b = c15586e1;
        this.f45949a = bundle;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f45950b.f46041b.resumeUserSession(this.f45949a);
    }
}
