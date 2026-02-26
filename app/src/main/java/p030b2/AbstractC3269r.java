package p030b2;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: b2.r */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3269r {
    /* renamed from: a */
    public static /* synthetic */ boolean m14909a(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }
}
