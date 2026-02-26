package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "kotlinx.coroutines.flow.FlowKt__ShareKt", m58029f = "Share.kt", m58030i = {}, m58031l = {326}, m58032m = "stateIn", m58033n = {}, m58034s = {})
/* loaded from: classes6.dex */
public final class FlowKt__ShareKt$stateIn$1<T> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    public FlowKt__ShareKt$stateIn$1(Continuation<? super FlowKt__ShareKt$stateIn$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC18300f.m58810d0(null, null, this);
    }
}
