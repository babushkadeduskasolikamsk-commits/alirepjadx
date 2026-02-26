package hk;

import com.aliexpress.aer.login.data.repositories.InterfaceC5677e;
import com.aliexpress.aer.login.domain.BindPhoneUseCase;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: hk.e */
/* loaded from: classes4.dex */
public final class C15155e implements InterfaceC13997c {

    /* renamed from: a */
    public final C15154d f44842a;

    /* renamed from: b */
    public final InterfaceC14000f f44843b;

    public C15155e(C15154d c15154d, InterfaceC14000f interfaceC14000f) {
        this.f44842a = c15154d;
        this.f44843b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C15155e m52942a(C15154d c15154d, InterfaceC14000f interfaceC14000f) {
        return new C15155e(c15154d, interfaceC14000f);
    }

    /* renamed from: c */
    public static BindPhoneUseCase m52943c(C15154d c15154d, InterfaceC5677e interfaceC5677e) {
        return (BindPhoneUseCase) AbstractC13999e.m49569e(c15154d.m52934a(interfaceC5677e));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BindPhoneUseCase get() {
        return m52943c(this.f44842a, (InterfaceC5677e) this.f44843b.get());
    }
}
