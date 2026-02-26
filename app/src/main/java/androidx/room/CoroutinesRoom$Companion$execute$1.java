package androidx.room;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "androidx.room.CoroutinesRoom$Companion", m58029f = "CoroutinesRoom.android.kt", m58030i = {0}, m58031l = {48, 49}, m58032m = "execute", m58033n = {"callable"}, m58034s = {"L$0"})
/* loaded from: classes3.dex */
final class CoroutinesRoom$Companion$execute$1<R> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC2647c this$0;

    public CoroutinesRoom$Companion$execute$1(AbstractC2647c abstractC2647c, Continuation<? super CoroutinesRoom$Companion$execute$1> continuation) {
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
