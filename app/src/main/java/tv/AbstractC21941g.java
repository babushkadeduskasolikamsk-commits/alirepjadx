package tv;

import android.os.SystemClock;

/* renamed from: tv.g */
/* loaded from: classes.dex */
public abstract class AbstractC21941g {

    /* renamed from: a */
    public static final double f65322a = 1.0d / Math.pow(10.0d, 6.0d);

    /* renamed from: a */
    public static double m70044a(long j11) {
        return (m70045b() - j11) * f65322a;
    }

    /* renamed from: b */
    public static long m70045b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
