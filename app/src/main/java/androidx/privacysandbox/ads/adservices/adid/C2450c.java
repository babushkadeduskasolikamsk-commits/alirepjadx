package androidx.privacysandbox.ads.adservices.adid;

import android.adservices.adid.AdIdManager;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.privacysandbox.ads.adservices.adid.c */
/* loaded from: classes3.dex */
public final class C2450c extends AdIdManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public C2450c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AdIdManager adIdManager = AdIdManager.get(context);
        Intrinsics.checkNotNullExpressionValue(adIdManager, "get(context)");
        super(adIdManager);
    }
}
