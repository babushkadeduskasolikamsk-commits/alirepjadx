package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.AdSelectionManager;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.privacysandbox.ads.adservices.adselection.d */
/* loaded from: classes3.dex */
public final class C2459d extends AdSelectionManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public C2459d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AdSelectionManager adSelectionManager = AdSelectionManager.get(context);
        Intrinsics.checkNotNullExpressionValue(adSelectionManager, "get(context)");
        super(adSelectionManager);
    }
}
