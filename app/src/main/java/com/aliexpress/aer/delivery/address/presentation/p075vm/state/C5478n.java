package com.aliexpress.aer.delivery.address.presentation.p075vm.state;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.n */
/* loaded from: classes4.dex */
public final class C5478n {

    /* renamed from: a */
    public final C5469e f18788a;

    /* renamed from: b */
    public final boolean f18789b;

    public C5478n(C5469e c5469e, boolean z11) {
        this.f18788a = c5469e;
        this.f18789b = z11;
    }

    /* renamed from: a */
    public final C5469e m22092a() {
        return this.f18788a;
    }

    /* renamed from: b */
    public final boolean m22093b() {
        return this.f18789b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5478n)) {
            return false;
        }
        C5478n c5478n = (C5478n) obj;
        return Intrinsics.areEqual(this.f18788a, c5478n.f18788a) && this.f18789b == c5478n.f18789b;
    }

    public int hashCode() {
        C5469e c5469e = this.f18788a;
        return ((c5469e == null ? 0 : c5469e.hashCode()) * 31) + AbstractC2394o.m11299a(this.f18789b);
    }

    public String toString() {
        return "UiMapState(camera=" + this.f18788a + ", isMapControlGroupEnabled=" + this.f18789b + ")";
    }
}
