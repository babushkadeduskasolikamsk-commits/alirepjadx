package androidx.view;

import android.view.View;
import android.view.Window;
import androidx.core.view.AbstractC1691m0;
import androidx.core.view.C1707u0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.activity.m */
/* loaded from: classes3.dex */
public final class C0449m implements InterfaceC0452p {
    @Override // androidx.view.InterfaceC0452p
    /* renamed from: a */
    public void mo1215a(SystemBarStyle statusBarStyle, SystemBarStyle navigationBarStyle, Window window, View view, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        Intrinsics.checkNotNullParameter(navigationBarStyle, "navigationBarStyle");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(view, "view");
        AbstractC1691m0.m7661b(window, false);
        window.setStatusBarColor(statusBarStyle.m1192d(z11));
        window.setNavigationBarColor(navigationBarStyle.m1189a());
        new C1707u0(window, view).m7710e(!z11);
    }
}
