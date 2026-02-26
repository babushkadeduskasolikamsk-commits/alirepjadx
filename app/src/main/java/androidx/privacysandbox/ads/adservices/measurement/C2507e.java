package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.privacysandbox.ads.adservices.measurement.e */
/* loaded from: classes3.dex */
public final class C2507e extends MeasurementManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public C2507e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) C2505c.m11545a());
        Intrinsics.checkNotNullExpressionValue(systemService, "context.getSystemService…ementManager::class.java)");
        super(C2506d.m11546a(systemService));
    }
}
