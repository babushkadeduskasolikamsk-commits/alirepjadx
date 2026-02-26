package summer.events;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00028\u00002\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"<anonymous>", "", "view", "ps", "", "", "invoke", "(Ljava/lang/Object;[Ljava/lang/Object;)V"}, m57992k = 3, m57993mv = {1, 7, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
final class EventPerformerFactory$perform$25 extends Lambda implements Function2<Object, Object[], Unit> {
    final /* synthetic */ C21630f $this_perform;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventPerformerFactory$perform$25(C21630f c21630f) {
        super(2);
        this.$this_perform = c21630f;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Object obj, Object[] objArr) {
        invoke2(obj, objArr);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Object obj, @NotNull Object[] ps2) {
        Intrinsics.checkNotNullParameter(ps2, "ps");
        ((Function12) this.$this_perform.m69358a().invoke(obj)).invoke(ps2[0], ps2[1], ps2[2], ps2[3], ps2[4], ps2[5], ps2[6], ps2[7], ps2[8], ps2[9], ps2[10], ps2[11]);
    }
}
