package androidx.room;

import java.util.concurrent.RejectedExecutionException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18458p2;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.InterfaceC18448n0;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class RoomDatabaseKt__RoomDatabase_androidKt {
    /* renamed from: b */
    public static final CoroutineContext m12676b(RoomDatabase roomDatabase, ContinuationInterceptor continuationInterceptor) {
        C2680i0 c2680i0 = new C2680i0(continuationInterceptor);
        return continuationInterceptor.plus(c2680i0).plus(AbstractC18458p2.m59197a(roomDatabase.m12615H(), Integer.valueOf(System.identityHashCode(c2680i0))));
    }

    /* renamed from: c */
    public static final Object m12677c(final RoomDatabase roomDatabase, final CoroutineContext coroutineContext, final Function2 function2, Continuation continuation) {
        final C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        try {
            roomDatabase.m12617J().execute(new Runnable() { // from class: androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1

                @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
                @DebugMetadata(m58028c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1", m58029f = "RoomDatabase.android.kt", m58030i = {}, m58031l = {2048}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
                /* renamed from: androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
                    final /* synthetic */ InterfaceC18443m $continuation;
                    final /* synthetic */ RoomDatabase $this_startTransactionCoroutine;
                    final /* synthetic */ Function2<InterfaceC18448n0, Continuation<Object>, Object> $transactionBlock;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public AnonymousClass1(RoomDatabase roomDatabase, InterfaceC18443m interfaceC18443m, Function2<? super InterfaceC18448n0, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$this_startTransactionCoroutine = roomDatabase;
                        this.$continuation = interfaceC18443m;
                        this.$transactionBlock = function2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_startTransactionCoroutine, this.$continuation, this.$transactionBlock, continuation);
                        anonymousClass1.L$0 = obj;
                        return anonymousClass1;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Continuation continuation;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i11 = this.label;
                        if (i11 == 0) {
                            ResultKt.throwOnFailure(obj);
                            CoroutineContext.Element element = ((InterfaceC18448n0) this.L$0).getCoroutineContext().get(ContinuationInterceptor.INSTANCE);
                            Intrinsics.checkNotNull(element);
                            CoroutineContext coroutineContextM12676b = RoomDatabaseKt__RoomDatabase_androidKt.m12676b(this.$this_startTransactionCoroutine, (ContinuationInterceptor) element);
                            InterfaceC18443m interfaceC18443m = this.$continuation;
                            Result.Companion companion = Result.INSTANCE;
                            Function2<InterfaceC18448n0, Continuation<Object>, Object> function2 = this.$transactionBlock;
                            this.L$0 = interfaceC18443m;
                            this.label = 1;
                            obj = AbstractC18380h.m58946g(coroutineContextM12676b, function2, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            continuation = interfaceC18443m;
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            continuation = (Continuation) this.L$0;
                            ResultKt.throwOnFailure(obj);
                        }
                        continuation.resumeWith(Result.m74317constructorimpl(obj));
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        AbstractC18380h.m58944e(coroutineContext.minusKey(ContinuationInterceptor.INSTANCE), new AnonymousClass1(roomDatabase, c18451o, function2, null));
                    } catch (Throwable th2) {
                        c18451o.mo59133q(th2);
                    }
                }
            });
        } catch (RejectedExecutionException e11) {
            c18451o.mo59133q(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e11));
        }
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* renamed from: d */
    public static final Object m12678d(RoomDatabase roomDatabase, Function1 function1, Continuation continuation) {
        C2636x2e53b6b3 c2636x2e53b6b3 = new C2636x2e53b6b3(function1, null);
        C2680i0 c2680i0 = (C2680i0) continuation.get$context().get(C2680i0.f9806c);
        ContinuationInterceptor continuationInterceptorM12901d = c2680i0 != null ? c2680i0.m12901d() : null;
        return continuationInterceptorM12901d != null ? AbstractC18380h.m58946g(continuationInterceptorM12901d, c2636x2e53b6b3, continuation) : m12677c(roomDatabase, continuation.get$context(), c2636x2e53b6b3, continuation);
    }
}
