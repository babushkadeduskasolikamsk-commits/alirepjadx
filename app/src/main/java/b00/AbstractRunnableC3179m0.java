package b00;

import java.util.concurrent.locks.Lock;
import p315j$.util.Objects;

/* renamed from: b00.m0 */
/* loaded from: classes5.dex */
public abstract class AbstractRunnableC3179m0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C3183n0 f11469a;

    public /* synthetic */ AbstractRunnableC3179m0(C3183n0 c3183n0, byte[] bArr) {
        Objects.requireNonNull(c3183n0);
        this.f11469a = c3183n0;
    }

    /* renamed from: a */
    public abstract void mo14719a();

    @Override // java.lang.Runnable
    public final void run() {
        Lock lockM14772B;
        C3183n0 c3183n0 = this.f11469a;
        c3183n0.m14772B().lock();
        try {
            try {
            } catch (RuntimeException e11) {
                this.f11469a.m14771A().m14873l(e11);
            }
            if (Thread.interrupted()) {
                lockM14772B = c3183n0.m14772B();
                lockM14772B.unlock();
            } else {
                mo14719a();
                lockM14772B = this.f11469a.m14772B();
                lockM14772B.unlock();
            }
        } catch (Throwable th2) {
            this.f11469a.m14772B().unlock();
            throw th2;
        }
    }
}
