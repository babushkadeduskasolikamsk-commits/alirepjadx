package s20;

import android.util.Log;

/* renamed from: s20.r */
/* loaded from: classes.dex */
public final class RunnableC21402r implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C21385a f63375a;

    public RunnableC21402r(C21385a c21385a) {
        this.f63375a = c21385a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f63375a.f63347a.m68700k();
        } catch (Exception e11) {
            Log.e("SplitCompat", "Failed to cleanup splitcompat storage", e11);
        }
    }
}
