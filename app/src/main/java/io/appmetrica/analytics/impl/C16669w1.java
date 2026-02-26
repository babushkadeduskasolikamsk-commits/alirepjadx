package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.w1 */
/* loaded from: classes6.dex */
public final class C16669w1 extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ Intent f48804a;

    /* renamed from: b */
    public final /* synthetic */ int f48805b;

    /* renamed from: c */
    public final /* synthetic */ C15586E1 f48806c;

    public C16669w1(C15586E1 c15586e1, Intent intent, int i11) {
        this.f48806c = c15586e1;
        this.f48804a = intent;
        this.f48805b = i11;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f48806c.f46041b.mo53762a(this.f48804a, this.f48805b);
    }
}
