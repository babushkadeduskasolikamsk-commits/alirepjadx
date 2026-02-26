package zh0;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* renamed from: zh0.a */
/* loaded from: classes6.dex */
public final class C23417a {

    /* renamed from: a */
    public static final C23417a f69798a = new C23417a();

    /* renamed from: b */
    public static final long f69799b = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());

    /* renamed from: c */
    public static final long f69800c = SystemClock.elapsedRealtimeNanos();

    /* renamed from: a */
    public static final long m74129a() {
        return (f69799b + SystemClock.elapsedRealtimeNanos()) - f69800c;
    }
}
