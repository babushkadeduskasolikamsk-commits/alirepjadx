package androidx.view;

import android.view.View;
import android.view.Window;
import androidx.core.view.AbstractC1691m0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.activity.l */
/* loaded from: classes3.dex */
public final class C0448l implements InterfaceC0452p {
    @Override // androidx.view.InterfaceC0452p
    /* renamed from: a */
    public void mo1215a(SystemBarStyle statusBarStyle, SystemBarStyle navigationBarStyle, Window window, View view, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        Intrinsics.checkNotNullParameter(navigationBarStyle, "navigationBarStyle");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(view, "view");
        AbstractC1691m0.m7661b(window, false);
        window.addFlags(67108864);
        window.addFlags(134217728);
    }
}
