package b00;

import com.google.android.gms.common.ConnectionResult;
import p315j$.util.Objects;

/* renamed from: b00.w1 */
/* loaded from: classes5.dex */
public final class RunnableC3220w1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ BinderC3232z1 f11607a;

    public RunnableC3220w1(BinderC3232z1 binderC3232z1) {
        Objects.requireNonNull(binderC3232z1);
        this.f11607a = binderC3232z1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11607a.m14893F2().mo14709d(new ConnectionResult(4));
    }
}
