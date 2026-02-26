package i10;

import android.os.Handler;
import android.os.Looper;
import b10.HandlerC3240a;
import java.util.concurrent.Executor;

/* renamed from: i10.j0 */
/* loaded from: classes.dex */
public final class ExecutorC15271j0 implements Executor {

    /* renamed from: a */
    public final Handler f45187a = new HandlerC3240a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f45187a.post(runnable);
    }
}
