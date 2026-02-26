package androidx.view;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 8, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "androidx.lifecycle.CoroutineLiveData", m58029f = "CoroutineLiveData.kt", m58030i = {0, 0, 1}, m58031l = {228, 229}, m58032m = "emitSource$lifecycle_livedata_ktx_release", m58033n = {"this", "source", "this"}, m58034s = {"L$0", "L$1", "L$0"})
/* loaded from: classes3.dex */
final class CoroutineLiveData$emitSource$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC2146f this$0;

    public CoroutineLiveData$emitSource$1(AbstractC2146f abstractC2146f, Continuation<? super CoroutineLiveData$emitSource$1> continuation) {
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
