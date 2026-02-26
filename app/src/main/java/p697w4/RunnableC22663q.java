package p697w4;

import androidx.work.WorkerParameters;
import androidx.work.impl.C2949e0;
import androidx.work.impl.C2987v;

/* renamed from: w4.q */
/* loaded from: classes.dex */
public class RunnableC22663q implements Runnable {

    /* renamed from: a */
    public C2949e0 f67362a;

    /* renamed from: b */
    public C2987v f67363b;

    /* renamed from: c */
    public WorkerParameters.C2921a f67364c;

    public RunnableC22663q(C2949e0 c2949e0, C2987v c2987v, WorkerParameters.C2921a c2921a) {
        this.f67362a = c2949e0;
        this.f67363b = c2987v;
        this.f67364c = c2921a;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        this.f67362a.m13904r().m13968o(this.f67363b, this.f67364c);
    }
}
