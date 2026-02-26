package t20;

import java.util.concurrent.atomic.AtomicReference;
import p030b2.AbstractC3269r;

/* renamed from: t20.k0 */
/* loaded from: classes.dex */
public abstract class AbstractC21699k0 {

    /* renamed from: a */
    public static final AtomicReference f64090a = new AtomicReference(null);

    /* renamed from: a */
    public static InterfaceC21697j0 m69497a() {
        return (InterfaceC21697j0) f64090a.get();
    }

    /* renamed from: b */
    public static void m69498b(InterfaceC21697j0 interfaceC21697j0) {
        AtomicReference atomicReference = f64090a;
        while (!AbstractC3269r.m14909a(atomicReference, null, interfaceC21697j0) && atomicReference.get() == null) {
        }
    }
}
