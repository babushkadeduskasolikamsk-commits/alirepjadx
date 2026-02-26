package k80;

import com.yandex.pay.C13777n;
import com.yandex.pay.base.core.models.config.BaseConfig;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import f70.C14451a;
import ia0.InterfaceC15348a;

/* renamed from: k80.f */
/* loaded from: classes4.dex */
public final class C17705f implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f52554a;

    /* renamed from: b */
    public final InterfaceC15348a f52555b;

    public C17705f(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        this.f52554a = interfaceC15348a;
        this.f52555b = interfaceC15348a2;
    }

    /* renamed from: a */
    public static C17705f m57657a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        return new C17705f(interfaceC15348a, interfaceC15348a2);
    }

    /* renamed from: c */
    public static C13777n m57658c(BaseConfig baseConfig, C14451a c14451a) {
        return (C13777n) AbstractC13999e.m49569e(InterfaceC17700a.f52545a.m57643g(baseConfig, c14451a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C13777n get() {
        return m57658c((BaseConfig) this.f52554a.get(), (C14451a) this.f52555b.get());
    }
}
