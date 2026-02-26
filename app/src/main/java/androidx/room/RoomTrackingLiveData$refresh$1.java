package androidx.room;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "androidx.room.RoomTrackingLiveData", m58029f = "RoomTrackingLiveData.android.kt", m58030i = {0, 0}, m58031l = {82}, m58032m = "refresh", m58033n = {"this", "computed"}, m58034s = {"L$0", "I$0"})
/* loaded from: classes3.dex */
final class RoomTrackingLiveData$refresh$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC2674f0 this$0;

    public RoomTrackingLiveData$refresh$1(AbstractC2674f0 abstractC2674f0, Continuation<? super RoomTrackingLiveData$refresh$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC2674f0.m12882p(null, this);
    }
}
