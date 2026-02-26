package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.coroutines.internal.l0 */
/* loaded from: classes3.dex */
public final class C18412l0 implements CoroutineContext.Key {

    /* renamed from: a */
    public final ThreadLocal f53627a;

    public C18412l0(ThreadLocal threadLocal) {
        this.f53627a = threadLocal;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C18412l0) && Intrinsics.areEqual(this.f53627a, ((C18412l0) obj).f53627a);
    }

    public int hashCode() {
        return this.f53627a.hashCode();
    }

    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f53627a + ')';
    }
}
