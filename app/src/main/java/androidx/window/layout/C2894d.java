package androidx.window.layout;

import android.view.DisplayCutout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.window.layout.d */
/* loaded from: classes3.dex */
public final class C2894d {

    /* renamed from: a */
    public static final C2894d f10492a = new C2894d();

    /* renamed from: a */
    public final int m13647a(DisplayCutout displayCutout) {
        Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetBottom();
    }

    /* renamed from: b */
    public final int m13648b(DisplayCutout displayCutout) {
        Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetLeft();
    }

    /* renamed from: c */
    public final int m13649c(DisplayCutout displayCutout) {
        Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetRight();
    }

    /* renamed from: d */
    public final int m13650d(DisplayCutout displayCutout) {
        Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetTop();
    }
}
