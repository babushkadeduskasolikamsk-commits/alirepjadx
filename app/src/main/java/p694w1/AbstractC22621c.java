package p694w1;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: w1.c */
/* loaded from: classes3.dex */
public abstract class AbstractC22621c {
    /* renamed from: a */
    public static String m72025a(long j11) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long hours = timeUnit.toHours(j11);
        TimeUnit timeUnit2 = TimeUnit.HOURS;
        long minutes = timeUnit.toMinutes(j11 - timeUnit2.toMillis(hours));
        long millis = j11 - timeUnit2.toMillis(hours);
        TimeUnit timeUnit3 = TimeUnit.MINUTES;
        long seconds = timeUnit.toSeconds(millis - timeUnit3.toMillis(minutes));
        return String.format(Locale.US, "%02d:%02d:%02d.%03d", Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds), Long.valueOf(((j11 - timeUnit2.toMillis(hours)) - timeUnit3.toMillis(minutes)) - TimeUnit.SECONDS.toMillis(seconds)));
    }

    /* renamed from: b */
    public static String m72026b(long j11) {
        return m72025a(j11);
    }

    /* renamed from: c */
    public static String m72027c(long j11) {
        return m72026b(TimeUnit.MICROSECONDS.toMillis(j11));
    }
}
