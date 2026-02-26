package androidx.window.layout;

import android.graphics.Point;
import android.view.Display;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.window.layout.c */
/* loaded from: classes3.dex */
public final class C2893c {

    /* renamed from: a */
    public static final C2893c f10491a = new C2893c();

    /* renamed from: a */
    public final void m13646a(Display display, Point point) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(point, "point");
        display.getRealSize(point);
    }
}
