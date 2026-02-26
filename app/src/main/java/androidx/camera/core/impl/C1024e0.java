package androidx.camera.core.impl;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.RetryPolicy;
import androidx.camera.core.impl.CameraValidator;

/* renamed from: androidx.camera.core.impl.e0 */
/* loaded from: classes3.dex */
public final class C1024e0 implements InterfaceC1054l2 {

    /* renamed from: d */
    public final RetryPolicy f3658d;

    /* renamed from: androidx.camera.core.impl.e0$a */
    public class a implements RetryPolicy {

        /* renamed from: d */
        public final /* synthetic */ long f3659d;

        public a(long j11) {
            this.f3659d = j11;
        }

        @Override // androidx.camera.core.RetryPolicy
        /* renamed from: a */
        public long mo3672a() {
            return this.f3659d;
        }

        @Override // androidx.camera.core.RetryPolicy
        /* renamed from: b */
        public RetryPolicy.C0946b mo3673b(RetryPolicy.ExecutionState executionState) {
            return executionState.getStatus() == 1 ? RetryPolicy.C0946b.f3377d : RetryPolicy.C0946b.f3378e;
        }
    }

    /* renamed from: androidx.camera.core.impl.e0$b */
    public static final class b implements InterfaceC1054l2 {

        /* renamed from: d */
        public final RetryPolicy f3661d;

        public b(long j11) {
            this.f3661d = new C1024e0(j11);
        }

        @Override // androidx.camera.core.RetryPolicy
        /* renamed from: a */
        public long mo3672a() {
            return this.f3661d.mo3672a();
        }

        @Override // androidx.camera.core.RetryPolicy
        /* renamed from: b */
        public RetryPolicy.C0946b mo3673b(RetryPolicy.ExecutionState executionState) {
            if (this.f3661d.mo3673b(executionState).m3680d()) {
                return RetryPolicy.C0946b.f3378e;
            }
            Throwable thMo3674a = executionState.mo3674a();
            if (thMo3674a instanceof CameraValidator.CameraIdListIncorrectException) {
                AbstractC0967c1.m3808c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((CameraValidator.CameraIdListIncorrectException) thMo3674a).getAvailableCameraCount() > 0) {
                    return RetryPolicy.C0946b.f3380g;
                }
            }
            return RetryPolicy.C0946b.f3377d;
        }

        @Override // androidx.camera.core.impl.InterfaceC1054l2
        /* renamed from: c */
        public RetryPolicy mo4070c(long j11) {
            return new b(j11);
        }
    }

    public C1024e0(long j11) {
        this.f3658d = new C1086t2(j11, new a(j11));
    }

    @Override // androidx.camera.core.RetryPolicy
    /* renamed from: a */
    public long mo3672a() {
        return this.f3658d.mo3672a();
    }

    @Override // androidx.camera.core.RetryPolicy
    /* renamed from: b */
    public RetryPolicy.C0946b mo3673b(RetryPolicy.ExecutionState executionState) {
        return this.f3658d.mo3673b(executionState);
    }

    @Override // androidx.camera.core.impl.InterfaceC1054l2
    /* renamed from: c */
    public RetryPolicy mo4070c(long j11) {
        return new C1024e0(j11);
    }
}
