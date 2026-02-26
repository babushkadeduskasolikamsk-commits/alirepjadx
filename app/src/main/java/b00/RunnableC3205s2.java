package b00;

import p315j$.util.Objects;

/* renamed from: b00.s2 */
/* loaded from: classes.dex */
public final class RunnableC3205s2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C3217v2 f11562a;

    public RunnableC3205s2(C3217v2 c3217v2) {
        Objects.requireNonNull(c3217v2);
        this.f11562a = c3217v2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3217v2 c3217v2 = this.f11562a;
        c3217v2.m14866y().lock();
        try {
            c3217v2.m14856o();
        } finally {
            this.f11562a.m14866y().unlock();
        }
    }
}
