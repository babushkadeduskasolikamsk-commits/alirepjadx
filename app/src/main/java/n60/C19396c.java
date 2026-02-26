package n60;

import android.content.Context;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;

/* renamed from: n60.c */
/* loaded from: classes4.dex */
public final class C19396c implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f56898a;

    public C19396c(InterfaceC15348a interfaceC15348a) {
        this.f56898a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C19396c m62154a(InterfaceC15348a interfaceC15348a) {
        return new C19396c(interfaceC15348a);
    }

    /* renamed from: c */
    public static C19395b m62155c(Context context) {
        return new C19395b(context);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C19395b get() {
        return m62155c((Context) this.f56898a.get());
    }
}
