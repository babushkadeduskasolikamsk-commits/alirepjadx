package androidx.view;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.activity.b0 */
/* loaded from: classes3.dex */
public abstract class AbstractC0433b0 {
    /* renamed from: a */
    public static final void m1201a(View view, InterfaceC0471s fullyDrawnReporterOwner) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(fullyDrawnReporterOwner, "fullyDrawnReporterOwner");
        view.setTag(AbstractC0431a0.f1192a, fullyDrawnReporterOwner);
    }
}
