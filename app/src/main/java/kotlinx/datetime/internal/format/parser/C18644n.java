package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.datetime.internal.format.parser.n */
/* loaded from: classes6.dex */
public final class C18644n implements InterfaceC18641k {

    /* renamed from: a */
    public final Function1 f54131a;

    public C18644n(Function1 operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.f54131a = operation;
    }

    @Override // kotlinx.datetime.internal.format.parser.InterfaceC18641k
    /* renamed from: a */
    public Object mo59872a(Object obj, CharSequence input, int i11) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.f54131a.invoke(obj);
        return AbstractC18639i.f54119a.m59909b(i11);
    }
}
