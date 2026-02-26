package kotlinx.coroutines;

import kotlin.jvm.internal.LongCompanionObject;
import kotlinx.coroutines.internal.C18394c0;

/* renamed from: kotlinx.coroutines.j1 */
/* loaded from: classes3.dex */
public abstract class AbstractC18433j1 {

    /* renamed from: a */
    public static final C18394c0 f53656a = new C18394c0("REMOVED_TASK");

    /* renamed from: b */
    public static final C18394c0 f53657b = new C18394c0("CLOSED_EMPTY");

    /* renamed from: c */
    public static final long m59120c(long j11) {
        return j11 / 1000000;
    }

    /* renamed from: d */
    public static final long m59121d(long j11) {
        if (j11 <= 0) {
            return 0L;
        }
        return j11 >= 9223372036854L ? LongCompanionObject.MAX_VALUE : j11 * 1000000;
    }
}
