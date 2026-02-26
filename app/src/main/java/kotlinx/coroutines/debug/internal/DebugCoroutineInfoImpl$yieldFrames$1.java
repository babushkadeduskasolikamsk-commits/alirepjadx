package kotlinx.coroutines.debug.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl", m58029f = "DebugCoroutineInfoImpl.kt", m58030i = {0, 0}, m58031l = {169}, m58032m = "yieldFrames", m58033n = {"$this$yieldFrames", "frame"}, m58034s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
final class DebugCoroutineInfoImpl$yieldFrames$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC18227a this$0;

    public DebugCoroutineInfoImpl$yieldFrames$1(AbstractC18227a abstractC18227a, Continuation<? super DebugCoroutineInfoImpl$yieldFrames$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC18227a.m58605a(null, null, null, this);
    }
}
