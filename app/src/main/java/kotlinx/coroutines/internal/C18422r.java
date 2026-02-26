package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.AbstractC18199c2;

/* renamed from: kotlinx.coroutines.internal.r */
/* loaded from: classes3.dex */
public final class C18422r {

    /* renamed from: a */
    public static final C18422r f53645a;

    /* renamed from: b */
    public static final AbstractC18199c2 f53646b;

    static {
        C18422r c18422r = new C18422r();
        f53645a = c18422r;
        AbstractC18396d0.m59003f("kotlinx.coroutines.fast.service.loader", true);
        f53646b = c18422r.m59096a();
    }

    /* renamed from: a */
    public final AbstractC18199c2 m59096a() {
        Object next;
        AbstractC18199c2 abstractC18199c2M59101e;
        try {
            List list = SequencesKt.toList(SequencesKt.asSequence(ServiceLoader.load(InterfaceC18421q.class, InterfaceC18421q.class.getClassLoader()).iterator()));
            Iterator it = list.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iMo57671c = ((InterfaceC18421q) next).mo57671c();
                    do {
                        Object next2 = it.next();
                        int iMo57671c2 = ((InterfaceC18421q) next2).mo57671c();
                        if (iMo57671c < iMo57671c2) {
                            next = next2;
                            iMo57671c = iMo57671c2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            InterfaceC18421q interfaceC18421q = (InterfaceC18421q) next;
            if (interfaceC18421q != null && (abstractC18199c2M59101e = AbstractC18423s.m59101e(interfaceC18421q, list)) != null) {
                return abstractC18199c2M59101e;
            }
            AbstractC18423s.m59098b(null, null, 3, null);
            return null;
        } catch (Throwable th2) {
            AbstractC18423s.m59098b(th2, null, 2, null);
            return null;
        }
    }
}
