package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.H3 */
/* loaded from: classes6.dex */
public final class C15663H3 extends ECommerceEvent {

    /* renamed from: d */
    public static final int f46183d = 4;

    /* renamed from: e */
    public static final int f46184e = 5;

    /* renamed from: a */
    public final int f46185a;

    /* renamed from: b */
    @NonNull
    public final C15737K3 f46186b;

    /* renamed from: c */
    public final InterfaceC16100Z7 f46187c;

    public C15663H3(int i11, @NonNull ECommerceCartItem eCommerceCartItem) {
        this(i11, new C15737K3(eCommerceCartItem), new C15688I3());
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final InterfaceC16100Z7 m53842a() {
        return this.f46187c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    @NonNull
    public final String getPublicDescription() {
        int i11 = this.f46185a;
        return i11 != 4 ? i11 != 5 ? "unknown cart action info" : "remove cart item info" : "add cart item info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.InterfaceC16258ff
    public final List<C16135ai> toProto() {
        return (List) this.f46187c.fromModel(this);
    }

    @NonNull
    public final String toString() {
        return "CartActionInfoEvent{eventType=" + this.f46185a + ", cartItem=" + this.f46186b + ", converter=" + this.f46187c + '}';
    }

    @VisibleForTesting
    public C15663H3(int i11, @NonNull C15737K3 c15737k3, @NonNull InterfaceC16100Z7 interfaceC16100Z7) {
        this.f46185a = i11;
        this.f46186b = c15737k3;
        this.f46187c = interfaceC16100Z7;
    }
}
