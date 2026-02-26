package kotlinx.coroutines;

import java.util.concurrent.Future;

/* renamed from: kotlinx.coroutines.a1 */
/* loaded from: classes6.dex */
public final class C18188a1 implements InterfaceC18193b1 {

    /* renamed from: a */
    public final Future f53309a;

    public C18188a1(Future future) {
        this.f53309a = future;
    }

    @Override // kotlinx.coroutines.InterfaceC18193b1
    /* renamed from: a */
    public void mo8036a() {
        this.f53309a.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.f53309a + ']';
    }
}
