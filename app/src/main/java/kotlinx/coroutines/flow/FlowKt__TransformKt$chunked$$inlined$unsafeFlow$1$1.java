package kotlinx.coroutines.flow;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$$inlined$unsafeFlow$1", m58029f = "Transform.kt", m58030i = {0, 0}, m58031l = {110, 120}, m58032m = "collect", m58033n = {"$this$chunked_u24lambda_u2413", IWaStat.KEY_VERIFY_RESULT}, m58034s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class FlowKt__TransformKt$chunked$$inlined$unsafeFlow$1$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC18289b0 this$0;

    public FlowKt__TransformKt$chunked$$inlined$unsafeFlow$1$1(AbstractC18289b0 abstractC18289b0, Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
