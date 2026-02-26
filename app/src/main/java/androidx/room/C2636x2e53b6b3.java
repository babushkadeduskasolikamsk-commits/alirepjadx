package androidx.room;

import com.p125uc.webview.export.cyclone.ErrorCode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m57991d2 = {"R", "Lkotlinx/coroutines/n0;", "<anonymous>"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1", m58029f = "RoomDatabase.android.kt", m58030i = {0}, m58031l = {ErrorCode.UCSERVICE_IMPL_UNSEVENZIP_IMPL_NOT_FOUND}, m58032m = "invokeSuspend", m58033n = {"transactionElement"}, m58034s = {"L$0"})
/* renamed from: androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 */
/* loaded from: classes3.dex */
public final class C2636x2e53b6b3 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<Object>, Object> {
    final /* synthetic */ Function1<Continuation<Object>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2636x2e53b6b3(Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super C2636x2e53b6b3> continuation) {
        super(2, continuation);
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2636x2e53b6b3 c2636x2e53b6b3 = new C2636x2e53b6b3(this.$block, continuation);
        c2636x2e53b6b3.L$0 = obj;
        return c2636x2e53b6b3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        C2680i0 c2680i0;
        Throwable th2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2680i0 = (C2680i0) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                c2680i0.m12902e();
                return obj;
            } catch (Throwable th3) {
                th2 = th3;
                c2680i0.m12902e();
                throw th2;
            }
        }
        ResultKt.throwOnFailure(obj);
        CoroutineContext.Element element = ((InterfaceC18448n0) this.L$0).getCoroutineContext().get(C2680i0.f9806c);
        Intrinsics.checkNotNull(element);
        C2680i0 c2680i02 = (C2680i0) element;
        c2680i02.m12900c();
        try {
            Function1<Continuation<Object>, Object> function1 = this.$block;
            this.L$0 = c2680i02;
            this.label = 1;
            Object objInvoke = function1.invoke(this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            c2680i0 = c2680i02;
            obj = objInvoke;
            c2680i0.m12902e();
            return obj;
        } catch (Throwable th4) {
            c2680i0 = c2680i02;
            th2 = th4;
            c2680i0.m12902e();
            throw th2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<Object> continuation) {
        return ((C2636x2e53b6b3) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
