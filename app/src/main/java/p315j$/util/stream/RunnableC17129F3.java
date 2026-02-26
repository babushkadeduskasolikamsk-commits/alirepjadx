package p315j$.util.stream;

/* renamed from: j$.util.stream.F3 */
/* loaded from: classes2.dex */
public final class RunnableC17129F3 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Runnable f49940a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f49941b;

    public RunnableC17129F3(Runnable runnable, Runnable runnable2) {
        this.f49940a = runnable;
        this.f49941b = runnable2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f49940a.run();
            this.f49941b.run();
        } catch (Throwable th2) {
            try {
                this.f49941b.run();
            } catch (Throwable th3) {
                try {
                    th2.addSuppressed(th3);
                } catch (Throwable unused) {
                }
            }
            throw th2;
        }
    }
}
