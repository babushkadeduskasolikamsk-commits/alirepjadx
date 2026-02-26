package androidx.privacysandbox.ads.adservices.customaudience;

import android.adservices.customaudience.CustomAudienceManager;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.privacysandbox.ads.adservices.customaudience.b */
/* loaded from: classes3.dex */
public final class C2474b extends AbstractC2477e {
    /* JADX WARN: Illegal instructions before constructor call */
    public C2474b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CustomAudienceManager customAudienceManager = CustomAudienceManager.get(context);
        Intrinsics.checkNotNullExpressionValue(customAudienceManager, "get(context)");
        super(customAudienceManager);
    }
}
