package ai;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ai.b */
/* loaded from: classes.dex */
public abstract class AbstractC0238b {
    /* renamed from: a */
    public static final C0237a m779a(int i11, long j11, Function0 action) throws InterruptedException {
        Intrinsics.checkNotNullParameter(action, "action");
        int i12 = 0;
        Throwable th2 = null;
        while (i12 < i11) {
            try {
                return new C0237a(action.invoke(), null, 2, null);
            } catch (Throwable th3) {
                th2 = th3;
                i12++;
                Thread.sleep(j11);
            }
        }
        return new C0237a(null, th2, 1, null);
    }

    /* renamed from: b */
    public static /* synthetic */ C0237a m780b(int i11, long j11, Function0 function0, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 1;
        }
        if ((i12 & 2) != 0) {
            j11 = 100;
        }
        return m779a(i11, j11, function0);
    }
}
