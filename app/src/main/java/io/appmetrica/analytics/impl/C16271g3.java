package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.BatteryInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeType;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeTypeChangeListener;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.g3 */
/* loaded from: classes6.dex */
public final class C16271g3 extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ BatteryInfo f47713a;

    /* renamed from: b */
    public final /* synthetic */ C16296h3 f47714b;

    public C16271g3(C16296h3 c16296h3, BatteryInfo batteryInfo) {
        this.f47714b = c16296h3;
        this.f47713a = batteryInfo;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C16321i3 c16321i3 = this.f47714b.f47797a;
        ChargeType chargeType = this.f47713a.chargeType;
        ChargeType chargeType2 = C16321i3.f47869d;
        synchronized (c16321i3) {
            Iterator it = c16321i3.f47872c.iterator();
            while (it.hasNext()) {
                ((ChargeTypeChangeListener) it.next()).onChargeTypeChanged(chargeType);
            }
        }
    }
}
