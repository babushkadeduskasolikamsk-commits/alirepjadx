package kotlinx.coroutines;

import java.util.concurrent.Future;

/* renamed from: kotlinx.coroutines.k */
/* loaded from: classes6.dex */
public final class C18435k implements InterfaceC18439l {

    /* renamed from: a */
    public final Future f53659a;

    public C18435k(Future future) {
        this.f53659a = future;
    }

    @Override // kotlinx.coroutines.InterfaceC18439l
    /* renamed from: c */
    public void mo58328c(Throwable th2) {
        this.f53659a.cancel(false);
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f53659a + ']';
    }
}
