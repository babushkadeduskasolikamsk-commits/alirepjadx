package kotlinx.coroutines.flow.internal;

/* renamed from: kotlinx.coroutines.flow.internal.h */
/* loaded from: classes3.dex */
public abstract class AbstractC18326h {
    /* renamed from: a */
    public static final void m58873a(AbortFlowException abortFlowException, Object obj) {
        if (abortFlowException.owner != obj) {
            throw abortFlowException;
        }
    }
}
