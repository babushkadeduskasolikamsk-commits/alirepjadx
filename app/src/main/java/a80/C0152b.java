package a80;

import com.yandex.pay.core.network.models.trust.ServiceToken;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;

/* renamed from: a80.b */
/* loaded from: classes4.dex */
public final class C0152b implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f324a;

    public C0152b(InterfaceC15348a interfaceC15348a) {
        this.f324a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C0152b m483a(InterfaceC15348a interfaceC15348a) {
        return new C0152b(interfaceC15348a);
    }

    /* renamed from: c */
    public static C0151a m484c(ServiceToken serviceToken) {
        return new C0151a(serviceToken);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0151a get() {
        return m484c((ServiceToken) this.f324a.get());
    }
}
