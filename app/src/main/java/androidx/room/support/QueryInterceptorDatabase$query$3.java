package androidx.room.support;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p050c4.InterfaceC3597g;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "androidx.room.support.QueryInterceptorDatabase$query$3", m58029f = "QueryInterceptorDatabase.android.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
final class QueryInterceptorDatabase$query$3 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC3597g $query;
    final /* synthetic */ AbstractC2730p $queryInterceptorProgram;
    int label;
    final /* synthetic */ AbstractC2729o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueryInterceptorDatabase$query$3(AbstractC2729o abstractC2729o, InterfaceC3597g interfaceC3597g, AbstractC2730p abstractC2730p, Continuation<? super QueryInterceptorDatabase$query$3> continuation) {
        super(2, continuation);
        this.this$0 = abstractC2729o;
        this.$query = interfaceC3597g;
        this.$queryInterceptorProgram = abstractC2730p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QueryInterceptorDatabase$query$3(this.this$0, this.$query, this.$queryInterceptorProgram, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AbstractC2729o.m12989a(this.this$0);
        this.$query.mo12683b();
        this.$queryInterceptorProgram.m12990a();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((QueryInterceptorDatabase$query$3) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
