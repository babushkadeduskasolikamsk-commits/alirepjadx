package o00;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.common.HandlerC9125l;
import java.util.concurrent.Executor;

/* renamed from: o00.a */
/* loaded from: classes5.dex */
public class ExecutorC19535a implements Executor {

    /* renamed from: a */
    public final Handler f57404a;

    public ExecutorC19535a(Looper looper) {
        this.f57404a = new HandlerC9125l(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f57404a.post(runnable);
    }
}
