package com.aliexpress.aer.delivery.address.presentation.p075vm.state;

import com.aliexpress.aer.delivery.address.domain.model.Location;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.e */
/* loaded from: classes4.dex */
public final class C5469e {

    /* renamed from: a */
    public final Location f18772a;

    /* renamed from: b */
    public final float f18773b;

    /* renamed from: c */
    public final boolean f18774c;

    public C5469e(Location location, float f11, boolean z11) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.f18772a = location;
        this.f18773b = f11;
        this.f18774c = z11;
    }

    /* renamed from: a */
    public final Location m22079a() {
        return this.f18772a;
    }

    /* renamed from: b */
    public final float m22080b() {
        return this.f18773b;
    }

    /* renamed from: c */
    public final boolean m22081c() {
        return this.f18774c;
    }
}
