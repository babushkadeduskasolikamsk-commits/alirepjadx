package summer.events;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aP\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u0007\u0012\u0004\u0012\u00028\b\u0012\u0004\u0012\u00028\t\u0012\u0004\u0012\u00028\n\u0012\u0004\u0012\u00028\u000b\u0012\u0004\u0012\u00020\u00020\u00012\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00028\f\u0012\u0002\b\u00030\u0004H\n¢\u0006\u0002\b\u0005"}, m57991d2 = {"<anonymous>", "Lkotlin/Function12;", "", "proxy", "Lsummer/events/EventProxy;", "invoke"}, m57992k = 3, m57993mv = {1, 7, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
final class EventPerformerFactory$perform$26 extends Lambda implements Function1<EventProxy, Function12<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, ? extends Unit>> {
    public static final EventPerformerFactory$perform$26 INSTANCE = new EventPerformerFactory$perform$26();

    public EventPerformerFactory$perform$26() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Function12<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Unit> invoke(@NotNull final EventProxy proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        return new Function12<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Unit>() { // from class: summer.events.EventPerformerFactory$perform$26.1
            {
                super(12);
            }

            @Override // kotlin.jvm.functions.Function12
            public /* bridge */ /* synthetic */ Unit invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
                invoke2(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
                proxy.m69341b(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12);
            }
        };
    }
}
