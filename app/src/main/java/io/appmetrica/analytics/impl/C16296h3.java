package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.BatteryInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeType;

/* renamed from: io.appmetrica.analytics.impl.h3 */
/* loaded from: classes6.dex */
public final class C16296h3 implements Consumer {

    /* renamed from: a */
    public final /* synthetic */ C16321i3 f47797a;

    public C16296h3(C16321i3 c16321i3) {
        this.f47797a = c16321i3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        Intent intent = (Intent) obj;
        BatteryInfo batteryInfo = this.f47797a.f47871b;
        ChargeType chargeType = batteryInfo == null ? null : batteryInfo.chargeType;
        this.f47797a.getClass();
        BatteryInfo batteryInfoM54947a = C16321i3.m54947a(intent);
        this.f47797a.f47871b = batteryInfoM54947a;
        if (chargeType != batteryInfoM54947a.chargeType) {
            this.f47797a.f47870a.execute(new C16271g3(this, batteryInfoM54947a));
        }
    }
}
