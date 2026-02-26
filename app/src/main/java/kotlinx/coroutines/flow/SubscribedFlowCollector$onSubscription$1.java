package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "kotlinx.coroutines.flow.SubscribedFlowCollector", m58029f = "Share.kt", m58030i = {0, 0}, m58031l = {422, 426}, m58032m = "onSubscription", m58033n = {"this", "safeCollector"}, m58034s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
final class SubscribedFlowCollector$onSubscription$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC18343k1 this$0;

    public SubscribedFlowCollector$onSubscription$1(AbstractC18343k1 abstractC18343k1, Continuation<? super SubscribedFlowCollector$onSubscription$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
