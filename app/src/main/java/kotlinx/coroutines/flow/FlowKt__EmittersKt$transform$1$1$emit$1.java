package kotlinx.coroutines.flow;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 176)
@DebugMetadata(m58028c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1", m58029f = "Emitters.kt", m58030i = {}, m58031l = {C16177c9.f47436M}, m58032m = "emit", m58033n = {}, m58034s = {})
/* loaded from: classes6.dex */
public final class FlowKt__EmittersKt$transform$1$1$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlowKt__EmittersKt$transform$1.C182471 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__EmittersKt$transform$1$1$emit$1(FlowKt__EmittersKt$transform$1.C182471 c182471, Continuation<? super FlowKt__EmittersKt$transform$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c182471;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
