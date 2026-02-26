package ma0;

import java.util.concurrent.TimeUnit;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.internal.AbstractC18396d0;
import kotlinx.coroutines.internal.AbstractC18400f0;

/* renamed from: ma0.i */
/* loaded from: classes3.dex */
public abstract class AbstractC19078i {

    /* renamed from: a */
    public static final String f55549a = AbstractC18396d0.m59002e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* renamed from: b */
    public static final long f55550b = AbstractC18400f0.m59015f("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* renamed from: c */
    public static final int f55551c = AbstractC18400f0.m59014e("kotlinx.coroutines.scheduler.core.pool.size", RangesKt.coerceAtLeast(AbstractC18396d0.m58998a(), 2), 1, 0, 8, null);

    /* renamed from: d */
    public static final int f55552d = AbstractC18400f0.m59014e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);

    /* renamed from: e */
    public static final long f55553e = TimeUnit.SECONDS.toNanos(AbstractC18400f0.m59015f("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));

    /* renamed from: f */
    public static AbstractC19075f f55554f = C19073d.f55540a;

    /* renamed from: b */
    public static final AbstractRunnableC19076g m61159b(Runnable runnable, long j11, boolean z11) {
        return new C19077h(runnable, j11, z11);
    }

    /* renamed from: c */
    public static final String m61160c(boolean z11) {
        return z11 ? "Blocking" : "Non-blocking";
    }
}
