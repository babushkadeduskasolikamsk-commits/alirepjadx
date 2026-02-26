package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.y1 */
/* loaded from: classes6.dex */
public final class C16719y1 extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ Intent f48881a;

    /* renamed from: b */
    public final /* synthetic */ C15586E1 f48882b;

    public C16719y1(C15586E1 c15586e1, Intent intent) {
        this.f48882b = c15586e1;
        this.f48881a = intent;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f48882b.f46041b.mo53761a(this.f48881a);
    }
}
