package o00;

import android.os.Process;

/* renamed from: o00.d */
/* loaded from: classes.dex */
public final class RunnableC19538d implements Runnable {

    /* renamed from: a */
    public final Runnable f57410a;

    public RunnableC19538d(Runnable runnable, int i11) {
        this.f57410a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(0);
        this.f57410a.run();
    }
}
