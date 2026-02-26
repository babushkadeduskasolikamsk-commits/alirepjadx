package s20;

import android.util.Log;
import java.util.Set;

/* renamed from: s20.s */
/* loaded from: classes5.dex */
public final class RunnableC21403s implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Set f63376a;

    /* renamed from: b */
    public final /* synthetic */ C21385a f63377b;

    public RunnableC21403s(C21385a c21385a, Set set) {
        this.f63377b = c21385a;
        this.f63376a = set;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f63377b.m68676i(this.f63376a);
        } catch (Exception e11) {
            Log.e("SplitCompat", "Failed to remove from splitcompat storage split that is already installed", e11);
        }
    }
}
