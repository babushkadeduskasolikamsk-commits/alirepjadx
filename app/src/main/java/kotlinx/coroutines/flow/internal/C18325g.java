package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.C18429y;

/* renamed from: kotlinx.coroutines.flow.internal.g */
/* loaded from: classes6.dex */
public final class C18325g extends C18429y {
    public C18325g(CoroutineContext coroutineContext, Continuation continuation) {
        super(coroutineContext, continuation);
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: Z */
    public boolean mo58255Z(Throwable th2) {
        if (th2 instanceof ChildCancelledException) {
            return true;
        }
        return m58245U(th2);
    }
}
