package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.jk */
/* loaded from: classes6.dex */
public final class C16363jk extends ECommerceEvent {

    /* renamed from: a */
    @NonNull
    public final C16183cf f48018a;

    /* renamed from: b */
    @NonNull
    public final C16761zi f48019b;

    /* renamed from: c */
    public final InterfaceC16100Z7 f48020c;

    public C16363jk(@NonNull ECommerceProduct eCommerceProduct, @NonNull ECommerceScreen eCommerceScreen) {
        this(new C16183cf(eCommerceProduct), new C16761zi(eCommerceScreen), new C16388kk());
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final InterfaceC16100Z7 m55031a() {
        return this.f48020c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    @NonNull
    public final String getPublicDescription() {
        return "shown product card info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.InterfaceC16258ff
    public final List<C16135ai> toProto() {
        return (List) this.f48020c.fromModel(this);
    }

    public final String toString() {
        return "ShownProductCardInfoEvent{product=" + this.f48018a + ", screen=" + this.f48019b + ", converter=" + this.f48020c + '}';
    }

    @VisibleForTesting
    public C16363jk(@NonNull C16183cf c16183cf, @NonNull C16761zi c16761zi, @NonNull InterfaceC16100Z7 interfaceC16100Z7) {
        this.f48018a = c16183cf;
        this.f48019b = c16761zi;
        this.f48020c = interfaceC16100Z7;
    }
}
