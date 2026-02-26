package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceOrder;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Kd */
/* loaded from: classes6.dex */
public final class C15747Kd extends ECommerceEvent {

    /* renamed from: d */
    public static final int f46391d = 6;

    /* renamed from: e */
    public static final int f46392e = 7;

    /* renamed from: a */
    public final int f46393a;

    /* renamed from: b */
    @NonNull
    public final C15795Md f46394b;

    /* renamed from: c */
    public final InterfaceC16100Z7 f46395c;

    public C15747Kd(int i11, @NonNull ECommerceOrder eCommerceOrder) {
        this(i11, new C15795Md(eCommerceOrder), new C15771Ld());
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final InterfaceC16100Z7 m53945a() {
        return this.f46395c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    @NonNull
    public final String getPublicDescription() {
        return "order info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.InterfaceC16258ff
    public final List<C16135ai> toProto() {
        return (List) this.f46395c.fromModel(this);
    }

    public final String toString() {
        return "OrderInfoEvent{eventType=" + this.f46393a + ", order=" + this.f46394b + ", converter=" + this.f46395c + '}';
    }

    @VisibleForTesting
    public C15747Kd(int i11, @NonNull C15795Md c15795Md, @NonNull InterfaceC16100Z7 interfaceC16100Z7) {
        this.f46393a = i11;
        this.f46394b = c15795Md;
        this.f46395c = interfaceC16100Z7;
    }
}
