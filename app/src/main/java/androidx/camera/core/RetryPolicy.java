package androidx.camera.core;

import androidx.annotation.RestrictTo;
import androidx.camera.core.RetryPolicy;
import androidx.camera.core.impl.C1024e0;
import androidx.camera.core.impl.C1086t2;
import androidx.camera.core.impl.InterfaceC1054l2;
import androidx.core.util.AbstractC1614i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public interface RetryPolicy {

    /* renamed from: a */
    public static final RetryPolicy f3372a = new RetryPolicy() { // from class: androidx.camera.core.m1
        @Override // androidx.camera.core.RetryPolicy
        /* renamed from: a */
        public /* synthetic */ long mo3672a() {
            return AbstractC1155n1.m4613a(this);
        }

        @Override // androidx.camera.core.RetryPolicy
        /* renamed from: b */
        public final RetryPolicy.C0946b mo3673b(RetryPolicy.ExecutionState executionState) {
            return RetryPolicy.C0946b.f3377d;
        }
    };

    /* renamed from: b */
    public static final RetryPolicy f3373b = new C1024e0.b(AbstractC1155n1.m4614b());

    /* renamed from: c */
    public static final RetryPolicy f3374c = new C1024e0(AbstractC1155n1.m4614b());

    public interface ExecutionState {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface Status {
        }

        /* renamed from: a */
        Throwable mo3674a();

        /* renamed from: b */
        long mo3675b();

        int getStatus();
    }

    /* renamed from: androidx.camera.core.RetryPolicy$a */
    public static final class C0945a {

        /* renamed from: a */
        public final RetryPolicy f3375a;

        /* renamed from: b */
        public long f3376b;

        public C0945a(RetryPolicy retryPolicy) {
            this.f3375a = retryPolicy;
            this.f3376b = retryPolicy.mo3672a();
        }

        /* renamed from: a */
        public RetryPolicy m3676a() {
            RetryPolicy retryPolicy = this.f3375a;
            return retryPolicy instanceof InterfaceC1054l2 ? ((InterfaceC1054l2) retryPolicy).mo4070c(this.f3376b) : new C1086t2(this.f3376b, retryPolicy);
        }
    }

    /* renamed from: androidx.camera.core.RetryPolicy$b */
    public static final class C0946b {

        /* renamed from: d */
        public static final C0946b f3377d = new C0946b(false, 0);

        /* renamed from: e */
        public static final C0946b f3378e = new C0946b(true);

        /* renamed from: f */
        public static final C0946b f3379f = new C0946b(true, 100);

        /* renamed from: g */
        public static C0946b f3380g = new C0946b(false, 0, true);

        /* renamed from: a */
        public final long f3381a;

        /* renamed from: b */
        public final boolean f3382b;

        /* renamed from: c */
        public final boolean f3383c;

        public C0946b(boolean z11) {
            this(z11, m3677a());
        }

        /* renamed from: a */
        public static long m3677a() {
            return 500L;
        }

        /* renamed from: b */
        public long m3678b() {
            return this.f3381a;
        }

        /* renamed from: c */
        public boolean m3679c() {
            return this.f3383c;
        }

        /* renamed from: d */
        public boolean m3680d() {
            return this.f3382b;
        }

        public C0946b(boolean z11, long j11) {
            this(z11, j11, false);
        }

        public C0946b(boolean z11, long j11, boolean z12) {
            this.f3382b = z11;
            this.f3381a = j11;
            if (z12) {
                AbstractC1614i.m7163b(!z11, "shouldRetry must be false when completeWithoutFailure is set to true");
            }
            this.f3383c = z12;
        }
    }

    /* renamed from: a */
    long mo3672a();

    /* renamed from: b */
    C0946b mo3673b(ExecutionState executionState);
}
