package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.window.layout.b */
/* loaded from: classes3.dex */
public final class C2892b {

    /* renamed from: a */
    public static final C2892b f10490a = new C2892b();

    /* renamed from: a */
    public final Rect m13645a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect bounds = activity.getWindowManager().getCurrentWindowMetrics().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "activity.windowManager.currentWindowMetrics.bounds");
        return bounds;
    }
}
