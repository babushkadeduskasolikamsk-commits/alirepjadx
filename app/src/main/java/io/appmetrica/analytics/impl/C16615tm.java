package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;

/* renamed from: io.appmetrica.analytics.impl.tm */
/* loaded from: classes6.dex */
public final class C16615tm {

    /* renamed from: a */
    public final InterfaceC16665vm f48653a;

    /* renamed from: b */
    public final InterfaceC16665vm f48654b;

    public C16615tm(Context context) {
        if (new SafePackageManager().hasSystemFeature(context, "android.hardware.telephony")) {
            this.f48653a = new C16171c3(new C16663vk(context));
            this.f48654b = new C16171c3(new C16655vc(context));
        } else {
            this.f48653a = new C16028W7();
            this.f48654b = new C16028W7();
        }
    }
}
