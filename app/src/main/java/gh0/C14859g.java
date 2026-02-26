package gh0;

import android.content.Context;
import dagger.internal.InterfaceC13997c;
import gh0.C14855c;

/* renamed from: gh0.g */
/* loaded from: classes6.dex */
public final class C14859g implements InterfaceC13997c {

    /* renamed from: a */
    public final C14865m f43940a;

    /* renamed from: b */
    public final C14866n f43941b;

    public C14859g(C14865m c14865m, C14866n c14866n) {
        this.f43940a = c14865m;
        this.f43941b = c14866n;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        return new C14858f((Context) this.f43940a.get(), (C14855c.a) this.f43941b.get());
    }
}
