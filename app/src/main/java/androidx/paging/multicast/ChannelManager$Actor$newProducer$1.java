package androidx.paging.multicast;

import androidx.paging.multicast.ChannelManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"T", "Landroidx/paging/multicast/ChannelManager$b;", "p1", "", "invoke", "(Landroidx/paging/multicast/ChannelManager$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
public final /* synthetic */ class ChannelManager$Actor$newProducer$1 extends FunctionReferenceImpl implements Function2<ChannelManager.AbstractC2380b, Continuation<? super Unit>, Object>, SuspendFunction {
    public ChannelManager$Actor$newProducer$1(ChannelManager.Actor actor) {
        super(2, actor, ChannelManager.Actor.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ChannelManager.AbstractC2380b abstractC2380b, @NotNull Continuation<? super Unit> continuation) {
        return ((ChannelManager.Actor) this.receiver).m11279g(abstractC2380b, continuation);
    }
}
