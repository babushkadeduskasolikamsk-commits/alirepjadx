package androidx.work;

import androidx.work.impl.utils.futures.C2986a;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18512v1;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public final class JobListenableFuture implements InterfaceFutureC11769o {

    /* renamed from: a */
    public final InterfaceC18512v1 f10543a;

    /* renamed from: b */
    public final C2986a f10544b;

    public JobListenableFuture(InterfaceC18512v1 job, C2986a underlying) {
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(underlying, "underlying");
        this.f10543a = job;
        this.f10544b = underlying;
        job.mo58278s(new Function1<Throwable, Unit>() { // from class: androidx.work.JobListenableFuture.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) {
                if (th2 == null) {
                    if (!JobListenableFuture.this.f10544b.isDone()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                } else {
                    if (th2 instanceof CancellationException) {
                        JobListenableFuture.this.f10544b.cancel(true);
                        return;
                    }
                    C2986a c2986a = JobListenableFuture.this.f10544b;
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        th2 = cause;
                    }
                    c2986a.mo14004q(th2);
                }
            }
        });
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC11769o
    /* renamed from: b */
    public void mo5612b(Runnable runnable, Executor executor) {
        this.f10544b.mo5612b(runnable, executor);
    }

    /* renamed from: c */
    public final void m13713c(Object obj) {
        this.f10544b.mo14003p(obj);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        return this.f10544b.cancel(z11);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f10544b.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f10544b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f10544b.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j11, TimeUnit timeUnit) {
        return this.f10544b.get(j11, timeUnit);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ JobListenableFuture(InterfaceC18512v1 interfaceC18512v1, C2986a c2986a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 2) != 0) {
            c2986a = C2986a.m14013t();
            Intrinsics.checkNotNullExpressionValue(c2986a, "create()");
        }
        this(interfaceC18512v1, c2986a);
    }
}
