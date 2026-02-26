package pd0;

import android.content.Intent;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pd0.g */
/* loaded from: classes3.dex */
public final class C20158g implements InterfaceC20157f {

    /* renamed from: a */
    public final Set f59117a = new LinkedHashSet();

    @Override // pd0.InterfaceC20157f
    /* renamed from: S */
    public void mo29106S(InterfaceC20163l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f59117a.add(listener);
    }

    /* renamed from: a */
    public final void m64607a(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Iterator it = this.f59117a.iterator();
        while (it.hasNext()) {
            ((InterfaceC20163l) it.next()).mo21091a(intent);
        }
    }

    /* renamed from: b */
    public final void m64608b(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Iterator it = this.f59117a.iterator();
        while (it.hasNext()) {
            ((InterfaceC20163l) it.next()).mo21092b(intent);
        }
    }

    @Override // pd0.InterfaceC20157f
    /* renamed from: f0 */
    public void mo29114f0(InterfaceC20163l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f59117a.remove(listener);
    }
}
