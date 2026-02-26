package androidx.camera.core.impl;

import androidx.camera.core.RetryPolicy;
import androidx.core.util.AbstractC1614i;

/* renamed from: androidx.camera.core.impl.t2 */
/* loaded from: classes3.dex */
public final class C1086t2 implements RetryPolicy {

    /* renamed from: d */
    public final long f3826d;

    /* renamed from: e */
    public final RetryPolicy f3827e;

    public C1086t2(long j11, RetryPolicy retryPolicy) {
        AbstractC1614i.m7163b(j11 >= 0, "Timeout must be non-negative.");
        this.f3826d = j11;
        this.f3827e = retryPolicy;
    }

    @Override // androidx.camera.core.RetryPolicy
    /* renamed from: a */
    public long mo3672a() {
        return this.f3826d;
    }

    @Override // androidx.camera.core.RetryPolicy
    /* renamed from: b */
    public RetryPolicy.C0946b mo3673b(RetryPolicy.ExecutionState executionState) {
        RetryPolicy.C0946b c0946bMo3673b = this.f3827e.mo3673b(executionState);
        return (mo3672a() <= 0 || executionState.mo3675b() < mo3672a() - c0946bMo3673b.m3678b()) ? c0946bMo3673b : RetryPolicy.C0946b.f3377d;
    }
}
