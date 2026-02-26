package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.x1 */
/* loaded from: classes6.dex */
public final class C16694x1 extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ Intent f48842a;

    /* renamed from: b */
    public final /* synthetic */ int f48843b;

    /* renamed from: c */
    public final /* synthetic */ int f48844c;

    /* renamed from: d */
    public final /* synthetic */ C15586E1 f48845d;

    public C16694x1(C15586E1 c15586e1, Intent intent, int i11, int i12) {
        this.f48845d = c15586e1;
        this.f48842a = intent;
        this.f48843b = i11;
        this.f48844c = i12;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f48845d.f46041b.mo53763a(this.f48842a, this.f48843b, this.f48844c);
    }
}
