package k80;

import com.yandex.pay.core.network.models.environment.Environment;
import com.yandex.pay.core.network.models.trust.ServiceToken;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;

/* renamed from: k80.e */
/* loaded from: classes4.dex */
public final class C17704e implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f52553a;

    public C17704e(InterfaceC15348a interfaceC15348a) {
        this.f52553a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C17704e m57654a(InterfaceC15348a interfaceC15348a) {
        return new C17704e(interfaceC15348a);
    }

    /* renamed from: c */
    public static ServiceToken m57655c(Environment environment) {
        return (ServiceToken) AbstractC13999e.m49569e(InterfaceC17700a.f52545a.m57642f(environment));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ServiceToken get() {
        return m57655c((Environment) this.f52553a.get());
    }
}
