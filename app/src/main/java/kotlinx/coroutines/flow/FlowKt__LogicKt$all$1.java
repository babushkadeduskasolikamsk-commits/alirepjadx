package kotlinx.coroutines.flow;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "kotlinx.coroutines.flow.FlowKt__LogicKt", m58029f = "Logic.kt", m58030i = {0, 0}, m58031l = {SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA}, m58032m = "all", m58033n = {"foundCounterExample", "collector$iv"}, m58034s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class FlowKt__LogicKt$all$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public FlowKt__LogicKt$all$1(Continuation<? super FlowKt__LogicKt$all$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC18300f.m58803a(null, null, this);
    }
}
