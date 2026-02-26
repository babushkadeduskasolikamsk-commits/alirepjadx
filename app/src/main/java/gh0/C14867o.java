package gh0;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import java.util.concurrent.RejectedExecutionHandler;

/* renamed from: gh0.o */
/* loaded from: classes6.dex */
public final class C14867o implements InterfaceC13997c {

    /* renamed from: a */
    public final C14855c f43964a;

    public C14867o(C14855c c14855c) {
        this.f43964a = c14855c;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        return (RejectedExecutionHandler) AbstractC13999e.m49569e(this.f43964a.m52112l());
    }
}
