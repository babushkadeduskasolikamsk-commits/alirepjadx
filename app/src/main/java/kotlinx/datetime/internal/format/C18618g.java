package kotlinx.datetime.internal.format;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.datetime.internal.format.g */
/* loaded from: classes6.dex */
public final class C18618g implements InterfaceC18648s {

    /* renamed from: a */
    public final Object f54083a;

    /* renamed from: b */
    public final Function1 f54084b;

    public C18618g(Object obj, Function1 getter) {
        Intrinsics.checkNotNullParameter(getter, "getter");
        this.f54083a = obj;
        this.f54084b = getter;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18648s
    public boolean test(Object obj) {
        return Intrinsics.areEqual(this.f54084b.invoke(obj), this.f54083a);
    }
}
