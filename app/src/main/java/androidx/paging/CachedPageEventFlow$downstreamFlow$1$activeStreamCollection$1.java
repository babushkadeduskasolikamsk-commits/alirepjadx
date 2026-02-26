package androidx.paging;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"", "T", "Lkotlinx/coroutines/n0;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
@DebugMetadata(m58028c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1", m58029f = "CachedPageEventFlow.kt", m58030i = {}, m58031l = {292}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC18512v1 $historyCollection;
    final /* synthetic */ Ref.IntRef $lastReceivedHistoryIndex;
    final /* synthetic */ TemporaryDownstream $snapshot;
    final /* synthetic */ InterfaceC2372k1 $this_simpleChannelFlow;
    int label;
    final /* synthetic */ CachedPageEventFlow$downstreamFlow$1 this$0;

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\n\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@¢\u0006\u0004\b\b\u0010\t"}, m57991d2 = {"", "T", "Lkotlinx/coroutines/flow/e;", "Lkotlin/collections/IndexedValue;", "Landroidx/paging/PageEvent;", "", "throwable", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1$1", m58029f = "CachedPageEventFlow.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1$1 */
    public static final class C22721 extends SuspendLambda implements Function3<InterfaceC18297e, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C22721(Continuation continuation) {
            super(3, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull InterfaceC18297e create, @NotNull Throwable throwable, @NotNull Continuation<? super Unit> continuation) {
            Intrinsics.checkNotNullParameter(create, "$this$create");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            C22721 c22721 = new C22721(continuation);
            c22721.L$0 = throwable;
            return c22721;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC18297e interfaceC18297e, Throwable th2, Continuation<? super Unit> continuation) {
            return ((C22721) create(interfaceC18297e, th2, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Throwable th2 = (Throwable) this.L$0;
            if (th2 instanceof ClosedSendChannelException) {
                return Unit.INSTANCE;
            }
            throw th2;
        }
    }

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\n\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u008a@¢\u0006\u0004\b\b\u0010\t"}, m57991d2 = {"", "T", "Lkotlinx/coroutines/flow/e;", "Lkotlin/collections/IndexedValue;", "Landroidx/paging/PageEvent;", "", "it", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1$2", m58029f = "CachedPageEventFlow.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1$2 */
    public static final class C22732 extends SuspendLambda implements Function3<InterfaceC18297e, Throwable, Continuation<? super Unit>, Object> {
        int label;

        public C22732(Continuation continuation) {
            super(3, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull InterfaceC18297e create, @Nullable Throwable th2, @NotNull Continuation<? super Unit> continuation) {
            Intrinsics.checkNotNullParameter(create, "$this$create");
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            return CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1.this.new C22732(continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC18297e interfaceC18297e, Throwable th2, Continuation<? super Unit> continuation) {
            return ((C22732) create(interfaceC18297e, th2, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1.this.$snapshot.m11160a();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1(CachedPageEventFlow$downstreamFlow$1 cachedPageEventFlow$downstreamFlow$1, InterfaceC2372k1 interfaceC2372k1, TemporaryDownstream temporaryDownstream, InterfaceC18512v1 interfaceC18512v1, Ref.IntRef intRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = cachedPageEventFlow$downstreamFlow$1;
        this.$this_simpleChannelFlow = interfaceC2372k1;
        this.$snapshot = temporaryDownstream;
        this.$historyCollection = interfaceC18512v1;
        this.$lastReceivedHistoryIndex = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1(this.this$0, this.$this_simpleChannelFlow, this.$snapshot, this.$historyCollection, this.$lastReceivedHistoryIndex, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18294d interfaceC18294dM58797U = AbstractC18300f.m58797U(AbstractC18300f.m58821j(this.this$0.this$0.f8291c.m11268i(), new C22721(null)), new C22732(null));
            C2271xbb9d3 c2271xbb9d3 = new C2271xbb9d3(this);
            this.label = 1;
            if (interfaceC18294dM58797U.mo7947a(c2271xbb9d3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
