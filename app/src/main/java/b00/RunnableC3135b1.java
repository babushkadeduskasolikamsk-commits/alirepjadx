package b00;

import p315j$.util.Objects;

/* renamed from: b00.b1 */
/* loaded from: classes5.dex */
public final class RunnableC3135b1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C3140c1 f11370a;

    public RunnableC3135b1(C3140c1 c3140c1) {
        Objects.requireNonNull(c3140c1);
        this.f11370a = c3140c1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3144d1 c3144d1 = this.f11370a.f11381a;
        c3144d1.m14633K().mo34025e(c3144d1.m14633K().getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
