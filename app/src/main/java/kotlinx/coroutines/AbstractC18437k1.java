package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* renamed from: kotlinx.coroutines.k1 */
/* loaded from: classes6.dex */
public abstract class AbstractC18437k1 {
    /* renamed from: a */
    public static final CancellationException m59124a(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }
}
