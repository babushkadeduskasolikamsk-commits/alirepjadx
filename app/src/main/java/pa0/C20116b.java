package pa0;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pa0.b */
/* loaded from: classes6.dex */
public final class C20116b implements InterfaceC20119e {

    /* renamed from: a */
    public final List f59041a;

    public C20116b(List formatters) {
        Intrinsics.checkNotNullParameter(formatters, "formatters");
        this.f59041a = formatters;
    }

    @Override // pa0.InterfaceC20119e
    /* renamed from: a */
    public void mo64516a(Object obj, Appendable builder, boolean z11) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        for (Pair pair : this.f59041a) {
            Function1 function1 = (Function1) pair.component1();
            InterfaceC20119e interfaceC20119e = (InterfaceC20119e) pair.component2();
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                interfaceC20119e.mo64516a(obj, builder, z11);
                return;
            }
        }
    }
}
