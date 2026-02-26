package p364kf;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p459of.InterfaceC19653i;
import p459of.InterfaceC19655k;

/* renamed from: kf.b */
/* loaded from: classes.dex */
public final class C17760b {

    /* renamed from: a */
    public static final C17760b f52747a = new C17760b();

    /* renamed from: b */
    public static final Set f52748b = new LinkedHashSet();

    /* renamed from: a */
    public final InterfaceC19655k m57883a(String key) {
        Object next;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator it = f52748b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InterfaceC19655k interfaceC19655k = (InterfaceC19655k) next;
            if ((interfaceC19655k instanceof InterfaceC19653i) && ((InterfaceC19653i) interfaceC19655k).mo15240a(key)) {
                break;
            }
        }
        return (InterfaceC19655k) next;
    }

    /* renamed from: b */
    public final void m57884b(InterfaceC19655k toggle) {
        Intrinsics.checkNotNullParameter(toggle, "toggle");
        f52748b.add(toggle);
    }
}
