package hk;

import com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;

/* renamed from: hk.i */
/* loaded from: classes4.dex */
public final class C15159i implements InterfaceC13997c {

    /* renamed from: a */
    public final C15154d f44848a;

    public C15159i(C15154d c15154d) {
        this.f44848a = c15154d;
    }

    /* renamed from: a */
    public static C15159i m52954a(C15154d c15154d) {
        return new C15159i(c15154d);
    }

    /* renamed from: c */
    public static ExecuteOnAuthSuccess m52955c(C15154d c15154d) {
        return (ExecuteOnAuthSuccess) AbstractC13999e.m49569e(c15154d.m52938e());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ExecuteOnAuthSuccess get() {
        return m52955c(this.f44848a);
    }
}
