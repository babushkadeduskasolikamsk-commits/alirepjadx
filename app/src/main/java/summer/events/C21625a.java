package summer.events;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: summer.events.a */
/* loaded from: classes6.dex */
public final class C21625a {

    /* renamed from: a */
    public final Function2 f63989a;

    /* renamed from: b */
    public final Object[] f63990b;

    /* renamed from: c */
    public final Function2 f63991c;

    public C21625a(Function2 performViewEvent, Object[] params, Function2 viewEventExecuted) {
        Intrinsics.checkNotNullParameter(performViewEvent, "performViewEvent");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewEventExecuted, "viewEventExecuted");
        this.f63989a = performViewEvent;
        this.f63990b = params;
        this.f63991c = viewEventExecuted;
    }

    /* renamed from: a */
    public final void m69344a(Object obj) {
        this.f63989a.invoke(obj, this.f63990b);
        this.f63991c.invoke(obj, this);
    }
}
