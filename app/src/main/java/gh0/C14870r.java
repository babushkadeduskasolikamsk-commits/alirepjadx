package gh0;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import java.lang.Thread;

/* renamed from: gh0.r */
/* loaded from: classes6.dex */
public final class C14870r implements InterfaceC13997c {

    /* renamed from: a */
    public final C14855c f43967a;

    public C14870r(C14855c c14855c) {
        this.f43967a = c14855c;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        return (Thread.UncaughtExceptionHandler) AbstractC13999e.m49569e(this.f43967a.m52115o());
    }
}
