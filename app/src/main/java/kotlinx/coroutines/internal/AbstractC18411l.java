package kotlinx.coroutines.internal;

import kotlinx.coroutines.AbstractC18385i0;

/* renamed from: kotlinx.coroutines.internal.l */
/* loaded from: classes3.dex */
public abstract class AbstractC18411l {
    /* renamed from: a */
    public static final void m59054a(int i11) {
        if (i11 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i11).toString());
    }

    /* renamed from: b */
    public static final AbstractC18385i0 m59055b(AbstractC18385i0 abstractC18385i0, String str) {
        return str != null ? new C18425u(abstractC18385i0, str) : abstractC18385i0;
    }
}
