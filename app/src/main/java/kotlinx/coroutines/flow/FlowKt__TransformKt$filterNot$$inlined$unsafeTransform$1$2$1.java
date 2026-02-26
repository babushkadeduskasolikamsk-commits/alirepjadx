package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p764y.C23082f;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 176)
@DebugMetadata(m58028c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2", m58029f = "Transform.kt", m58030i = {0, 0}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM, C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "emit", m58033n = {"value", "$this$filterNot_u24lambda_u241"}, m58034s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC18310i0 this$0;

    public FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2$1(AbstractC18310i0 abstractC18310i0, Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
