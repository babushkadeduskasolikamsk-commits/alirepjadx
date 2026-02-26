package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.billinginterface.internal.ProductInfo;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoSender;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.m3 */
/* loaded from: classes6.dex */
public final class C16421m3 implements BillingInfoSender {

    /* renamed from: a */
    public final InterfaceC15695Ia f48126a;

    /* renamed from: b */
    public final ICommonExecutor f48127b;

    public C16421m3(@NonNull InterfaceC15695Ia interfaceC15695Ia) {
        this(interfaceC15695Ia, C16278ga.m54855h().m54876u().m53645e());
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoSender
    public final void sendInfo(@NonNull List<ProductInfo> list) {
        Iterator<ProductInfo> it = list.iterator();
        while (it.hasNext()) {
            this.f48127b.execute(new C16396l3(this, it.next()));
        }
    }

    public C16421m3(@NonNull InterfaceC15695Ia interfaceC15695Ia, @NonNull ICommonExecutor iCommonExecutor) {
        this.f48126a = interfaceC15695Ia;
        this.f48127b = iCommonExecutor;
    }
}
