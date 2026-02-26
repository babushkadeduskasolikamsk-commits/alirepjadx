package h80;

import com.yandex.pay.base.api.MerchantData;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;

/* renamed from: h80.d */
/* loaded from: classes4.dex */
public final class C15065d implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f44592a;

    public C15065d(InterfaceC15348a interfaceC15348a) {
        this.f44592a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C15065d m52623a(InterfaceC15348a interfaceC15348a) {
        return new C15065d(interfaceC15348a);
    }

    /* renamed from: c */
    public static C15064c m52624c(MerchantData merchantData) {
        return new C15064c(merchantData);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C15064c get() {
        return m52624c((MerchantData) this.f44592a.get());
    }
}
