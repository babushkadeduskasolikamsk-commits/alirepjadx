package ja0;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: ja0.a */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC17479a {
    /* renamed from: a */
    public static /* synthetic */ boolean m57122a(AtomicReferenceArray atomicReferenceArray, int i11, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i11, obj, obj2)) {
            if (atomicReferenceArray.get(i11) != obj) {
                return false;
            }
        }
        return true;
    }
}
