package k80;

import com.yandex.pay.base.core.models.config.BaseConfig;
import com.yandex.pay.core.network.models.environment.Environment;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;

/* renamed from: k80.b */
/* loaded from: classes4.dex */
public final class C17701b implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f52548a;

    public C17701b(InterfaceC15348a interfaceC15348a) {
        this.f52548a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C17701b m57645a(InterfaceC15348a interfaceC15348a) {
        return new C17701b(interfaceC15348a);
    }

    /* renamed from: c */
    public static Environment m57646c(BaseConfig baseConfig) {
        return (Environment) AbstractC13999e.m49569e(InterfaceC17700a.f52545a.m57639a(baseConfig));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Environment get() {
        return m57646c((BaseConfig) this.f52548a.get());
    }
}
