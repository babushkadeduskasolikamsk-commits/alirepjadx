package androidx.room.coroutines;

import androidx.room.Transactor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m57991d2 = {"R", "Lkotlinx/coroutines/n0;", "<anonymous>"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$4", m58029f = "ConnectionPoolImpl.kt", m58030i = {}, m58031l = {143}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class ConnectionPoolImpl$useConnection$4 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<Object>, Object> {
    final /* synthetic */ Function2<Transactor, Continuation<Object>, Object> $block;
    final /* synthetic */ Ref.ObjectRef<PooledConnectionImpl> $connection;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ConnectionPoolImpl$useConnection$4(Function2<? super Transactor, ? super Continuation<Object>, ? extends Object> function2, Ref.ObjectRef<PooledConnectionImpl> objectRef, Continuation<? super ConnectionPoolImpl$useConnection$4> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$connection = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConnectionPoolImpl$useConnection$4(this.$block, this.$connection, continuation);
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
        Function2<Transactor, Continuation<Object>, Object> function2 = this.$block;
        PooledConnectionImpl pooledConnectionImpl = this.$connection.element;
        this.label = 1;
        Object objInvoke = function2.invoke(pooledConnectionImpl, this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<Object> continuation) {
        return ((ConnectionPoolImpl$useConnection$4) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
