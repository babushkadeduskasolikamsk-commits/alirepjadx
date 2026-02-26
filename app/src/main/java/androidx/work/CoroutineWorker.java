package androidx.work;

import android.content.Context;
import androidx.work.AbstractC2994l;
import androidx.work.impl.utils.futures.C2986a;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.InterfaceC18526z;
import kotlinx.coroutines.JobKt__JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0010\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010&\u001a\u00020 8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010\u0013\u001a\u0004\b#\u0010$\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, m57991d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/l;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/google/common/util/concurrent/o;", "Landroidx/work/l$a;", "startWork", "()Lcom/google/common/util/concurrent/o;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/f;", "g", "getForegroundInfoAsync", "", "onStopped", "()V", "Lkotlinx/coroutines/z;", "a", "Lkotlinx/coroutines/z;", "getJob$work_runtime_ktx_release", "()Lkotlinx/coroutines/z;", "job", "Landroidx/work/impl/utils/futures/a;", "b", "Landroidx/work/impl/utils/futures/a;", "i", "()Landroidx/work/impl/utils/futures/a;", "future", "Lkotlinx/coroutines/i0;", "c", "Lkotlinx/coroutines/i0;", "e", "()Lkotlinx/coroutines/i0;", "getCoroutineContext$annotations", "coroutineContext", "work-runtime-ktx_release"}, m57992k = 1, m57993mv = {1, 7, 1}, m57995xi = 48)
/* loaded from: classes.dex */
public abstract class CoroutineWorker extends AbstractC2994l {

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC18526z job;

    /* renamed from: b, reason: from kotlin metadata */
    public final C2986a future;

    /* renamed from: c, reason: from kotlin metadata */
    public final AbstractC18385i0 coroutineContext;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 7, 1})
    @DebugMetadata(m58028c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", m58029f = "CoroutineWorker.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.work.CoroutineWorker$getForegroundInfoAsync$1 */
    /* loaded from: classes3.dex */
    public static final class C29161 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ JobListenableFuture $jobFuture;
        Object L$0;
        int label;
        final /* synthetic */ CoroutineWorker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29161(JobListenableFuture jobListenableFuture, CoroutineWorker coroutineWorker, Continuation<? super C29161> continuation) {
            super(2, continuation);
            this.$jobFuture = jobListenableFuture;
            this.this$0 = coroutineWorker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C29161(this.$jobFuture, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            JobListenableFuture jobListenableFuture;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                JobListenableFuture jobListenableFuture2 = this.$jobFuture;
                CoroutineWorker coroutineWorker = this.this$0;
                this.L$0 = jobListenableFuture2;
                this.label = 1;
                Object objM13710g = coroutineWorker.m13710g(this);
                if (objM13710g == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jobListenableFuture = jobListenableFuture2;
                obj = objM13710g;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jobListenableFuture = (JobListenableFuture) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            jobListenableFuture.m13713c(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
            return ((C29161) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 7, 1})
    @DebugMetadata(m58028c = "androidx.work.CoroutineWorker$startWork$1", m58029f = "CoroutineWorker.kt", m58030i = {}, m58031l = {68}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.work.CoroutineWorker$startWork$1 */
    public static final class C29171 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        public C29171(Continuation<? super C29171> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CoroutineWorker.this.new C29171(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            try {
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineWorker coroutineWorker = CoroutineWorker.this;
                    this.label = 1;
                    obj = coroutineWorker.mo13708d(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CoroutineWorker.this.getFuture().mo14003p((AbstractC2994l.a) obj);
            } catch (Throwable th2) {
                CoroutineWorker.this.getFuture().mo14004q(th2);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
            return ((C29171) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.job = JobKt__JobKt.m58199b(null, 1, null);
        C2986a c2986aM14013t = C2986a.m14013t();
        Intrinsics.checkNotNullExpressionValue(c2986aM14013t, "create()");
        this.future = c2986aM14013t;
        c2986aM14013t.mo5612b(new Runnable() { // from class: androidx.work.d
            @Override // java.lang.Runnable
            public final void run() {
                CoroutineWorker.m13706c(this.f10612a);
            }
        }, getTaskExecutor().mo72563b());
        this.coroutineContext = C18527z0.m59436a();
    }

    /* renamed from: c */
    public static final void m13706c(CoroutineWorker this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.future.isCancelled()) {
            InterfaceC18512v1.a.m59396a(this$0.job, null, 1, null);
        }
    }

    /* renamed from: h */
    public static /* synthetic */ Object m13707h(CoroutineWorker coroutineWorker, Continuation continuation) {
        throw new IllegalStateException("Not implemented");
    }

    /* renamed from: d */
    public abstract Object mo13708d(Continuation continuation);

    /* renamed from: e, reason: from getter */
    public AbstractC18385i0 getCoroutineContext() {
        return this.coroutineContext;
    }

    /* renamed from: g */
    public Object m13710g(Continuation continuation) {
        return m13707h(this, continuation);
    }

    @Override // androidx.work.AbstractC2994l
    public final InterfaceFutureC11769o getForegroundInfoAsync() {
        InterfaceC18526z interfaceC18526zM58199b = JobKt__JobKt.m58199b(null, 1, null);
        InterfaceC18448n0 interfaceC18448n0M59180a = AbstractC18452o0.m59180a(getCoroutineContext().plus(interfaceC18526zM58199b));
        JobListenableFuture jobListenableFuture = new JobListenableFuture(interfaceC18526zM58199b, null, 2, null);
        AbstractC18431j.m59116d(interfaceC18448n0M59180a, null, null, new C29161(jobListenableFuture, this, null), 3, null);
        return jobListenableFuture;
    }

    /* renamed from: i, reason: from getter */
    public final C2986a getFuture() {
        return this.future;
    }

    @Override // androidx.work.AbstractC2994l
    public final void onStopped() {
        super.onStopped();
        this.future.cancel(false);
    }

    @Override // androidx.work.AbstractC2994l
    public final InterfaceFutureC11769o startWork() {
        AbstractC18431j.m59116d(AbstractC18452o0.m59180a(getCoroutineContext().plus(this.job)), null, null, new C29171(null), 3, null);
        return this.future;
    }
}
