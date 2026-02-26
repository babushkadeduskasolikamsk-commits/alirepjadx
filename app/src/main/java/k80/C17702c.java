package k80;

import com.yandex.pay.base.api.MerchantData;
import com.yandex.pay.base.core.models.config.BaseConfig;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;

/* renamed from: k80.c */
/* loaded from: classes4.dex */
public final class C17702c implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f52549a;

    public C17702c(InterfaceC15348a interfaceC15348a) {
        this.f52549a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C17702c m57648a(InterfaceC15348a interfaceC15348a) {
        return new C17702c(interfaceC15348a);
    }

    /* renamed from: c */
    public static MerchantData m57649c(BaseConfig baseConfig) {
        return (MerchantData) AbstractC13999e.m49569e(InterfaceC17700a.f52545a.m57640b(baseConfig));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public MerchantData get() {
        return m57649c((BaseConfig) this.f52549a.get());
    }
}
