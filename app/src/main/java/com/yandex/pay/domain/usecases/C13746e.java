package com.yandex.pay.domain.usecases;

import android.content.Context;
import com.yandex.pay.data.network.pay.PayApi;
import ia0.InterfaceC15348a;
import q70.InterfaceC20393a;
import q70.InterfaceC20394b;

/* renamed from: com.yandex.pay.domain.usecases.e */
/* loaded from: classes4.dex */
public final class C13746e {

    /* renamed from: a */
    public final InterfaceC15348a f41004a;

    /* renamed from: b */
    public final InterfaceC15348a f41005b;

    /* renamed from: c */
    public final InterfaceC15348a f41006c;

    public C13746e(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        this.f41004a = interfaceC15348a;
        this.f41005b = interfaceC15348a2;
        this.f41006c = interfaceC15348a3;
    }

    /* renamed from: a */
    public static C13746e m48895a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        return new C13746e(interfaceC15348a, interfaceC15348a2, interfaceC15348a3);
    }

    /* renamed from: c */
    public static UpgradeAndSavePersonalizationTokenUseCase m48896c(Context context, InterfaceC20394b interfaceC20394b, InterfaceC20393a interfaceC20393a, PayApi payApi) {
        return new UpgradeAndSavePersonalizationTokenUseCase(context, interfaceC20394b, interfaceC20393a, payApi);
    }

    /* renamed from: b */
    public UpgradeAndSavePersonalizationTokenUseCase m48897b(Context context) {
        return m48896c(context, (InterfaceC20394b) this.f41004a.get(), (InterfaceC20393a) this.f41005b.get(), (PayApi) this.f41006c.get());
    }
}
