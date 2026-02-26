package summer.events;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import summer.InterfaceC21634i;

/* loaded from: classes6.dex */
public final class EventProxy {

    /* renamed from: a */
    public final Function2 f63985a;

    /* renamed from: b */
    public final Object f63986b;

    /* renamed from: c */
    public final InterfaceC21634i f63987c;

    /* renamed from: d */
    public final InterfaceC21629e f63988d;

    public EventProxy(Function2 performViewEvent, Object obj, InterfaceC21634i viewStateProvider, InterfaceC21628d interfaceC21628d, InterfaceC21629e strategy) {
        Intrinsics.checkNotNullParameter(performViewEvent, "performViewEvent");
        Intrinsics.checkNotNullParameter(viewStateProvider, "viewStateProvider");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.f63985a = performViewEvent;
        this.f63986b = obj;
        this.f63987c = viewStateProvider;
        this.f63988d = strategy;
    }

    /* renamed from: a */
    public static final /* synthetic */ InterfaceC21628d m69340a(EventProxy eventProxy) {
        eventProxy.getClass();
        return null;
    }

    /* renamed from: b */
    public final void m69341b(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f63988d.mo57246a(new C21625a(this.f63985a, params, new Function2<Object, C21625a, Unit>() { // from class: summer.events.EventProxy$invoke$performance$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object obj, C21625a c21625a) {
                invoke2(obj, c21625a);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object obj, @NotNull C21625a execution) {
                Intrinsics.checkNotNullParameter(execution, "execution");
                EventProxy.m69340a(this.this$0);
            }
        }), this.f63986b, this.f63987c);
    }

    /* renamed from: c */
    public final void m69342c() {
        this.f63988d.mo57247b(this.f63986b, this.f63987c);
    }

    /* renamed from: d */
    public final void m69343d() {
        this.f63988d.mo57248c(this.f63986b, this.f63987c);
    }
}
