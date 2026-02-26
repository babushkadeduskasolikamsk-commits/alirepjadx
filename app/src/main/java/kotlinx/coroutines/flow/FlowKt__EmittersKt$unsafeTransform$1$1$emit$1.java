package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 176)
@DebugMetadata(m58028c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$unsafeTransform$1$1", m58029f = "Emitters.kt", m58030i = {}, m58031l = {49}, m58032m = "emit", m58033n = {}, m58034s = {})
/* loaded from: classes6.dex */
public final class FlowKt__EmittersKt$unsafeTransform$1$1$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC18368w this$0;

    public FlowKt__EmittersKt$unsafeTransform$1$1$emit$1(AbstractC18368w abstractC18368w, Continuation<? super FlowKt__EmittersKt$unsafeTransform$1$1$emit$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
