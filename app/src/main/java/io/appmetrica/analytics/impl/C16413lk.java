package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import io.appmetrica.analytics.ecommerce.ECommerceReferrer;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.lk */
/* loaded from: classes6.dex */
public final class C16413lk extends ECommerceEvent {

    /* renamed from: a */
    @NonNull
    public final C16183cf f48110a;

    /* renamed from: b */
    @Nullable
    public final C16036Wf f48111b;

    /* renamed from: c */
    public final InterfaceC16100Z7 f48112c;

    public C16413lk(@NonNull ECommerceProduct eCommerceProduct, @Nullable ECommerceReferrer eCommerceReferrer) {
        this(new C16183cf(eCommerceProduct), eCommerceReferrer == null ? null : new C16036Wf(eCommerceReferrer), new C16438mk());
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final InterfaceC16100Z7 m55092a() {
        return this.f48112c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    @NonNull
    public final String getPublicDescription() {
        return "shown product details info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.InterfaceC16258ff
    public final List<C16135ai> toProto() {
        return (List) this.f48112c.fromModel(this);
    }

    public final String toString() {
        return "ShownProductDetailInfoEvent{product=" + this.f48110a + ", referrer=" + this.f48111b + ", converter=" + this.f48112c + '}';
    }

    @VisibleForTesting
    public C16413lk(@NonNull C16183cf c16183cf, @Nullable C16036Wf c16036Wf, @NonNull InterfaceC16100Z7 interfaceC16100Z7) {
        this.f48110a = c16183cf;
        this.f48111b = c16036Wf;
        this.f48112c = interfaceC16100Z7;
    }
}
