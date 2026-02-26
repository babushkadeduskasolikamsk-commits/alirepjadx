package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: kotlinx.coroutines.internal.d */
/* loaded from: classes6.dex */
public abstract class AbstractC18395d {
    /* renamed from: a */
    public static final Object m58996a(AtomicReference atomicReference) {
        return atomicReference.get();
    }

    /* renamed from: b */
    public static final void m58997b(AtomicReference atomicReference, Object obj) {
        atomicReference.set(obj);
    }
}
