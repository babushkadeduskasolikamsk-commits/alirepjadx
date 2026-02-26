package androidx.privacysandbox.ads.adservices.appsetid;

import android.adservices.appsetid.AppSetIdManager;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.privacysandbox.ads.adservices.appsetid.c */
/* loaded from: classes3.dex */
public final class C2471c extends AppSetIdManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public C2471c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppSetIdManager appSetIdManager = AppSetIdManager.get(context);
        Intrinsics.checkNotNullExpressionValue(appSetIdManager, "get(context)");
        super(appSetIdManager);
    }
}
