package kotlinx.datetime.internal.format;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.datetime.internal.format.d */
/* loaded from: classes6.dex */
public final class C18615d {

    /* renamed from: a */
    public final List f54079a = new ArrayList();

    /* renamed from: a */
    public final void m59862a(InterfaceC18625n format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (format instanceof InterfaceC18647r) {
            this.f54079a.add(format);
        } else if (format instanceof C18619h) {
            Iterator it = ((C18619h) format).m59865c().iterator();
            while (it.hasNext()) {
                this.f54079a.add((InterfaceC18647r) it.next());
            }
        }
    }

    /* renamed from: b */
    public final C18619h m59863b() {
        return new C18619h(this.f54079a);
    }
}
