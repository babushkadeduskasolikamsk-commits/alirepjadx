package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", m58029f = "Limit.kt", m58030i = {}, m58031l = {59, 61}, m58032m = "emit", m58033n = {}, m58034s = {})
/* loaded from: classes6.dex */
final class FlowKt__LimitKt$take$2$1$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC18374z this$0;

    public FlowKt__LimitKt$take$2$1$emit$1(AbstractC18374z abstractC18374z, Continuation<? super FlowKt__LimitKt$take$2$1$emit$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
