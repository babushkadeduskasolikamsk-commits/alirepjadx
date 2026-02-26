package pa0;

import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pa0.j */
/* loaded from: classes6.dex */
public final class C20124j implements InterfaceC20119e {

    /* renamed from: a */
    public final Function1 f59058a;

    public C20124j(Function1 string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.f59058a = string;
    }

    @Override // pa0.InterfaceC20119e
    /* renamed from: a */
    public void mo64516a(Object obj, Appendable builder, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.append((CharSequence) this.f59058a.invoke(obj));
    }
}
