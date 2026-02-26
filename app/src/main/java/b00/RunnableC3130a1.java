package b00;

import p315j$.util.Objects;

/* renamed from: b00.a1 */
/* loaded from: classes5.dex */
public final class RunnableC3130a1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f11359a;

    /* renamed from: b */
    public final /* synthetic */ C3144d1 f11360b;

    public RunnableC3130a1(C3144d1 c3144d1, int i11) {
        this.f11359a = i11;
        Objects.requireNonNull(c3144d1);
        this.f11360b = c3144d1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11360b.m14629G(this.f11359a);
    }
}
