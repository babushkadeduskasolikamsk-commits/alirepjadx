package n00;

import android.os.SystemClock;

/* renamed from: n00.i */
/* loaded from: classes.dex */
public class C19275i implements InterfaceC19272f {

    /* renamed from: a */
    public static final C19275i f56483a = new C19275i();

    /* renamed from: b */
    public static InterfaceC19272f m61918b() {
        return f56483a;
    }

    @Override // n00.InterfaceC19272f
    /* renamed from: a */
    public final long mo61914a() {
        return System.nanoTime();
    }

    @Override // n00.InterfaceC19272f
    public final long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // n00.InterfaceC19272f
    public final long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }
}
