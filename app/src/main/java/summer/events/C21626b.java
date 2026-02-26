package summer.events;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: summer.events.b */
/* loaded from: classes6.dex */
public final class C21626b {

    /* renamed from: a */
    public final Function2 f63992a;

    /* renamed from: b */
    public final Function1 f63993b;

    public C21626b(Function2 performViewEvent, Function1 createInvokeProxyAdapter) {
        Intrinsics.checkNotNullParameter(performViewEvent, "performViewEvent");
        Intrinsics.checkNotNullParameter(createInvokeProxyAdapter, "createInvokeProxyAdapter");
        this.f63992a = performViewEvent;
        this.f63993b = createInvokeProxyAdapter;
    }

    /* renamed from: a */
    public final Function1 m69345a() {
        return this.f63993b;
    }

    /* renamed from: b */
    public final Function2 m69346b() {
        return this.f63992a;
    }
}
