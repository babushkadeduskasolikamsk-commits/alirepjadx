package androidx.view;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.activity.c0 */
/* loaded from: classes.dex */
public abstract class AbstractC0435c0 {
    /* renamed from: a */
    public static final void m1202a(View view, InterfaceC0475w onBackPressedDispatcherOwner) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(AbstractC0431a0.f1193b, onBackPressedDispatcherOwner);
    }
}
