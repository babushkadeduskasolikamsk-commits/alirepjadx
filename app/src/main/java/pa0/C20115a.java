package pa0;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pa0.a */
/* loaded from: classes6.dex */
public final class C20115a implements InterfaceC20119e {

    /* renamed from: a */
    public final List f59040a;

    public C20115a(List formatters) {
        Intrinsics.checkNotNullParameter(formatters, "formatters");
        this.f59040a = formatters;
    }

    @Override // pa0.InterfaceC20119e
    /* renamed from: a */
    public void mo64516a(Object obj, Appendable builder, boolean z11) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Iterator it = this.f59040a.iterator();
        while (it.hasNext()) {
            ((InterfaceC20119e) it.next()).mo64516a(obj, builder, z11);
        }
    }
}
