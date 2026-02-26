package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.nk */
/* loaded from: classes6.dex */
public final class C16463nk extends ECommerceEvent {

    /* renamed from: a */
    @NonNull
    public final C16761zi f48246a;

    /* renamed from: b */
    public final InterfaceC16100Z7 f48247b;

    public C16463nk(@NonNull ECommerceScreen eCommerceScreen) {
        this(new C16761zi(eCommerceScreen), new C16488ok());
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final InterfaceC16100Z7 m55170a() {
        return this.f48247b;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    @NonNull
    public final String getPublicDescription() {
        return "shown screen info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.InterfaceC16258ff
    public final List<C16135ai> toProto() {
        return (List) this.f48247b.fromModel(this);
    }

    public final String toString() {
        return "ShownScreenInfoEvent{screen=" + this.f48246a + ", converter=" + this.f48247b + '}';
    }

    @VisibleForTesting
    public C16463nk(@NonNull C16761zi c16761zi, @NonNull InterfaceC16100Z7 interfaceC16100Z7) {
        this.f48246a = c16761zi;
        this.f48247b = interfaceC16100Z7;
    }
}
