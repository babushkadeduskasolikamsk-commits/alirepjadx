package kotlinx.datetime.internal.format;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.datetime.internal.format.i */
/* loaded from: classes6.dex */
public final class C18620i implements InterfaceC18648s {

    /* renamed from: a */
    public final List f54086a;

    public C18620i(List predicates) {
        Intrinsics.checkNotNullParameter(predicates, "predicates");
        this.f54086a = predicates;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18648s
    public boolean test(Object obj) {
        List list = this.f54086a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((InterfaceC18648s) it.next()).test(obj)) {
                return false;
            }
        }
        return true;
    }
}
