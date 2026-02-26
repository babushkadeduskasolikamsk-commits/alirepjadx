package p697w4;

import androidx.work.AbstractC2995m;
import androidx.work.impl.C2949e0;
import androidx.work.impl.C2987v;

/* renamed from: w4.r */
/* loaded from: classes.dex */
public class RunnableC22664r implements Runnable {

    /* renamed from: d */
    public static final String f67365d = AbstractC2995m.m14049i("StopWorkRunnable");

    /* renamed from: a */
    public final C2949e0 f67366a;

    /* renamed from: b */
    public final C2987v f67367b;

    /* renamed from: c */
    public final boolean f67368c;

    public RunnableC22664r(C2949e0 c2949e0, C2987v c2987v, boolean z11) {
        this.f67366a = c2949e0;
        this.f67367b = c2987v;
        this.f67368c = z11;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM13971r = this.f67368c ? this.f67366a.m13904r().m13971r(this.f67367b) : this.f67366a.m13904r().m13972s(this.f67367b);
        AbstractC2995m.m14047e().mo14050a(f67365d, "StopWorkRunnable for " + this.f67367b.m14014a().m71324b() + "; Processor.stopWork = " + zM13971r);
    }
}
