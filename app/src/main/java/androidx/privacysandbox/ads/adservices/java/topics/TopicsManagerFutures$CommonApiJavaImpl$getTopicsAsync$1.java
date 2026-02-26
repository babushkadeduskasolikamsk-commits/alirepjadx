package androidx.privacysandbox.ads.adservices.java.topics;

import androidx.privacysandbox.ads.adservices.java.topics.AbstractC2502a;
import androidx.privacysandbox.ads.adservices.topics.AbstractC2512b;
import androidx.privacysandbox.ads.adservices.topics.AbstractC2520j;
import androidx.privacysandbox.ads.adservices.topics.C2515e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Landroidx/privacysandbox/ads/adservices/topics/e;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Landroidx/privacysandbox/ads/adservices/topics/e;"}, m57992k = 3, m57993mv = {1, 8, 0})
@DebugMetadata(m58028c = "androidx.privacysandbox.ads.adservices.java.topics.TopicsManagerFutures$CommonApiJavaImpl$getTopicsAsync$1", m58029f = "TopicsManagerFutures.kt", m58030i = {}, m58031l = {55}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
final class TopicsManagerFutures$CommonApiJavaImpl$getTopicsAsync$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super C2515e>, Object> {
    final /* synthetic */ AbstractC2512b $request;
    int label;
    final /* synthetic */ AbstractC2502a.a this$0;

    public TopicsManagerFutures$CommonApiJavaImpl$getTopicsAsync$1(AbstractC2502a.a aVar, AbstractC2512b abstractC2512b, Continuation<? super TopicsManagerFutures$CommonApiJavaImpl$getTopicsAsync$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TopicsManagerFutures$CommonApiJavaImpl$getTopicsAsync$1(null, null, continuation);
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
        AbstractC2520j abstractC2520jM11528a = AbstractC2502a.a.m11528a(null);
        this.label = 1;
        Object objMo11549a = abstractC2520jM11528a.mo11549a(null, this);
        return objMo11549a == coroutine_suspended ? coroutine_suspended : objMo11549a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super C2515e> continuation) {
        return ((TopicsManagerFutures$CommonApiJavaImpl$getTopicsAsync$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
