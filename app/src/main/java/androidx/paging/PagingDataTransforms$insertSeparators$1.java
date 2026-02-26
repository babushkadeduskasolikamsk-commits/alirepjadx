package androidx.paging;

import java.util.concurrent.Executor;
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
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18453o1;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002\"\b\b\u0001\u0010\u0003*\u0002H\u00012\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00032\b\u0010\u0005\u001a\u0004\u0018\u0001H\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"<anonymous>", "R", "", "T", "before", "after", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m57992k = 3, m57993mv = {1, 4, 2})
@DebugMetadata(m58028c = "androidx.paging.PagingDataTransforms$insertSeparators$1", m58029f = "PagingDataTransforms.kt", m58030i = {}, m58031l = {261}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
final class PagingDataTransforms$insertSeparators$1 extends SuspendLambda implements Function3<Object, Object, Continuation<Object>, Object> {
    final /* synthetic */ Executor $executor;
    final /* synthetic */ Function2 $generator;
    private /* synthetic */ Object L$0;
    private /* synthetic */ Object L$1;
    int label;

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00028\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"", "R", "T", "Lkotlinx/coroutines/n0;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.PagingDataTransforms$insertSeparators$1$1", m58029f = "PagingDataTransforms.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.PagingDataTransforms$insertSeparators$1$1 */
    public static final class C23331 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<Object>, Object> {
        final /* synthetic */ Object $after;
        final /* synthetic */ Object $before;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23331(Object obj, Object obj2, Continuation continuation) {
            super(2, continuation);
            this.$before = obj;
            this.$after = obj2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return PagingDataTransforms$insertSeparators$1.this.new C23331(this.$before, this.$after, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<Object> continuation) {
            return ((C23331) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return PagingDataTransforms$insertSeparators$1.this.$generator.invoke(this.$before, this.$after);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagingDataTransforms$insertSeparators$1(Executor executor, Function2 function2, Continuation continuation) {
        super(3, continuation);
        this.$executor = executor;
        this.$generator = function2;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @Nullable Object obj2, @NotNull Continuation<Object> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        PagingDataTransforms$insertSeparators$1 pagingDataTransforms$insertSeparators$1 = new PagingDataTransforms$insertSeparators$1(this.$executor, this.$generator, continuation);
        pagingDataTransforms$insertSeparators$1.L$0 = obj;
        pagingDataTransforms$insertSeparators$1.L$1 = obj2;
        return pagingDataTransforms$insertSeparators$1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Continuation<Object> continuation) {
        return ((PagingDataTransforms$insertSeparators$1) create(obj, obj2, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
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
        Object obj2 = this.L$0;
        Object obj3 = this.L$1;
        AbstractC18385i0 abstractC18385i0M59190b = AbstractC18453o1.m59190b(this.$executor);
        C23331 c23331 = new C23331(obj2, obj3, null);
        this.L$0 = null;
        this.label = 1;
        Object objM58946g = AbstractC18380h.m58946g(abstractC18385i0M59190b, c23331, this);
        return objM58946g == coroutine_suspended ? coroutine_suspended : objM58946g;
    }
}
