package summer.state;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;

/* renamed from: summer.state.c */
/* loaded from: classes6.dex */
public final class C21638c {

    /* renamed from: a */
    public final Function1 f64009a;

    /* renamed from: b */
    public final Function3 f64010b;

    public C21638c(Function1 function1, Function3 onViewPropertySet) {
        Intrinsics.checkNotNullParameter(onViewPropertySet, "onViewPropertySet");
        this.f64009a = function1;
        this.f64010b = onViewPropertySet;
    }

    /* renamed from: a */
    public final void m69368a(Object obj, Object obj2) {
        Function1 function1 = this.f64009a;
        KMutableProperty0 kMutableProperty0 = function1 != null ? (KMutableProperty0) function1.invoke(obj2) : null;
        if (kMutableProperty0 != null) {
            kMutableProperty0.set(obj);
        }
        this.f64010b.invoke(obj, obj2, kMutableProperty0);
    }
}
