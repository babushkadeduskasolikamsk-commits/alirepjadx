package b00;

import com.google.android.gms.signin.internal.zak;
import p315j$.util.Objects;

/* renamed from: b00.x1 */
/* loaded from: classes5.dex */
public final class RunnableC3224x1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zak f11613a;

    /* renamed from: b */
    public final /* synthetic */ BinderC3232z1 f11614b;

    public RunnableC3224x1(BinderC3232z1 binderC3232z1, zak zakVar) {
        this.f11613a = zakVar;
        Objects.requireNonNull(binderC3232z1);
        this.f11614b = binderC3232z1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11614b.m14892E2(this.f11613a);
    }
}
