package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.B1 */
/* loaded from: classes6.dex */
public final class C15511B1 extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ int f45901a;

    /* renamed from: b */
    public final /* synthetic */ Bundle f45902b;

    /* renamed from: c */
    public final /* synthetic */ C15586E1 f45903c;

    public C15511B1(C15586E1 c15586e1, int i11, Bundle bundle) {
        this.f45903c = c15586e1;
        this.f45901a = i11;
        this.f45902b = bundle;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f45903c.f46041b.reportData(this.f45901a, this.f45902b);
    }
}
