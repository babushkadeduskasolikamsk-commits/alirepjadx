package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.n3 */
/* loaded from: classes6.dex */
public final class C16446n3 implements BillingInfoStorage {

    /* renamed from: a */
    public final ProtobufStateStorage f48209a;

    /* renamed from: b */
    public C16720y2 f48210b;

    public C16446n3(@NonNull Context context) {
        this(C16165bm.m54643a(C16720y2.class).m54679a(context));
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage
    @NonNull
    public final List<BillingInfo> getBillingInfo() {
        return this.f48210b.f48883a;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage
    public final boolean isFirstInappCheckOccurred() {
        return this.f48210b.f48884b;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage
    public final void saveInfo(@NonNull List<BillingInfo> list, boolean z11) {
        for (BillingInfo billingInfo : list) {
        }
        C16720y2 c16720y2 = new C16720y2(list, z11);
        this.f48210b = c16720y2;
        this.f48209a.save(c16720y2);
    }

    public C16446n3(ProtobufStateStorage protobufStateStorage) {
        this.f48209a = protobufStateStorage;
        this.f48210b = (C16720y2) protobufStateStorage.read();
    }
}
