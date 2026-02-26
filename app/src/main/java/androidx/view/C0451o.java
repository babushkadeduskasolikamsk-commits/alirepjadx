package androidx.view;

import android.view.View;
import android.view.Window;
import androidx.core.view.AbstractC1691m0;
import androidx.core.view.C1707u0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.activity.o */
/* loaded from: classes3.dex */
public final class C0451o implements InterfaceC0452p {
    @Override // androidx.view.InterfaceC0452p
    /* renamed from: a */
    public void mo1215a(SystemBarStyle statusBarStyle, SystemBarStyle navigationBarStyle, Window window, View view, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        Intrinsics.checkNotNullParameter(navigationBarStyle, "navigationBarStyle");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(view, "view");
        AbstractC1691m0.m7661b(window, false);
        window.setStatusBarColor(statusBarStyle.m1193e(z11));
        window.setNavigationBarColor(navigationBarStyle.m1193e(z12));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(navigationBarStyle.m1191c() == 0);
        C1707u0 c1707u0 = new C1707u0(window, view);
        c1707u0.m7710e(!z11);
        c1707u0.m7709d(true ^ z12);
    }
}
