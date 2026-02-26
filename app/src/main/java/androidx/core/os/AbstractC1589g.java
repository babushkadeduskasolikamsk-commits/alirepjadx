package androidx.core.os;

import android.os.Handler;
import androidx.core.util.AbstractC1614i;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: androidx.core.os.g */
/* loaded from: classes3.dex */
public abstract class AbstractC1589g {

    /* renamed from: androidx.core.os.g$a */
    public static class a implements Executor {

        /* renamed from: a */
        public final Handler f6224a;

        public a(Handler handler) {
            this.f6224a = (Handler) AbstractC1614i.m7168g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f6224a.post((Runnable) AbstractC1614i.m7168g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f6224a + " is shutting down");
        }
    }

    /* renamed from: a */
    public static Executor m7077a(Handler handler) {
        return new a(handler);
    }
}
