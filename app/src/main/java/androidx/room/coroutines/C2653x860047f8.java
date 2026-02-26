package androidx.room.coroutines;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18522y;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18514w;

@Metadata(m57990d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m57991d2 = {"T", "Lkotlinx/coroutines/n0;", "<anonymous>"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1", m58029f = "RunBlockingUninterruptible.android.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* renamed from: androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1 */
/* loaded from: classes3.dex */
public final class C2653x860047f8 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<Object>, Object> {
    final /* synthetic */ Function2<InterfaceC18448n0, Continuation<Object>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
    @DebugMetadata(m58028c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1", m58029f = "RunBlockingUninterruptible.android.kt", m58030i = {}, m58031l = {52}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    @SourceDebugExtension({"SMAP\nRunBlockingUninterruptible.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunBlockingUninterruptible.android.kt\nandroidx/room/coroutines/RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
    /* renamed from: androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<InterfaceC18448n0, Continuation<Object>, Object> $block;
        final /* synthetic */ InterfaceC18514w $deferred;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(InterfaceC18514w interfaceC18514w, Function2<? super InterfaceC18448n0, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$deferred = interfaceC18514w;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$deferred, this.$block, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC18514w interfaceC18514w;
            Object objM74317constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
                InterfaceC18514w interfaceC18514w2 = this.$deferred;
                Function2<InterfaceC18448n0, Continuation<Object>, Object> function2 = this.$block;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    this.L$0 = interfaceC18514w2;
                    this.label = 1;
                    obj = function2.invoke(interfaceC18448n0, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    interfaceC18514w = interfaceC18514w2;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC18514w = interfaceC18514w2;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th));
                    AbstractC18522y.m59430c(interfaceC18514w, objM74317constructorimpl);
                    return Unit.INSTANCE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC18514w = (InterfaceC18514w) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion22 = Result.INSTANCE;
                    objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th));
                    AbstractC18522y.m59430c(interfaceC18514w, objM74317constructorimpl);
                    return Unit.INSTANCE;
                }
            }
            objM74317constructorimpl = Result.m74317constructorimpl(obj);
            AbstractC18522y.m59430c(interfaceC18514w, objM74317constructorimpl);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(m57990d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m57991d2 = {"T", "Lkotlinx/coroutines/n0;", "<anonymous>"}, m57992k = 3, m57993mv = {2, 0, 0})
    @DebugMetadata(m58028c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$2", m58029f = "RunBlockingUninterruptible.android.kt", m58030i = {}, m58031l = {58}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<Object>, Object> {
        final /* synthetic */ InterfaceC18514w $deferred;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InterfaceC18514w interfaceC18514w, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$deferred = interfaceC18514w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$deferred, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            InterfaceC18514w interfaceC18514w = this.$deferred;
            this.label = 1;
            Object objMo59218k = interfaceC18514w.mo59218k(this);
            return objMo59218k == coroutine_suspended ? coroutine_suspended : objMo59218k;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<Object> continuation) {
            return ((AnonymousClass2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2653x860047f8(Function2<? super InterfaceC18448n0, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super C2653x860047f8> continuation) {
        super(2, continuation);
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2653x860047f8 c2653x860047f8 = new C2653x860047f8(this.$block, continuation);
        c2653x860047f8.L$0 = obj;
        return c2653x860047f8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineContext.Element element = ((InterfaceC18448n0) this.L$0).getCoroutineContext().get(ContinuationInterceptor.INSTANCE);
        Intrinsics.checkNotNull(element);
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) element;
        InterfaceC18514w interfaceC18514wM59429b = AbstractC18522y.m59429b(null, 1, null);
        AbstractC18380h.m58942c(C18457p1.f53675a, continuationInterceptor, CoroutineStart.UNDISPATCHED, new AnonymousClass1(interfaceC18514wM59429b, this.$block, null));
        while (!interfaceC18514wM59429b.mo58265h()) {
            try {
                return AbstractC18380h.m58944e(continuationInterceptor, new AnonymousClass2(interfaceC18514wM59429b, null));
            } catch (InterruptedException unused) {
            }
        }
        return interfaceC18514wM59429b.mo59217g();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<Object> continuation) {
        return ((C2653x860047f8) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
