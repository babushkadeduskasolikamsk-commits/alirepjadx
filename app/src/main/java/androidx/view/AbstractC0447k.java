package androidx.view;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.view.SystemBarStyle;
import kotlin.KotlinVersion;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.activity.k */
/* loaded from: classes3.dex */
public abstract class AbstractC0447k {

    /* renamed from: a */
    public static final int f1206a = Color.argb(230, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE);

    /* renamed from: b */
    public static final int f1207b = Color.argb(128, 27, 27, 27);

    /* renamed from: c */
    public static InterfaceC0452p f1208c;

    /* renamed from: a */
    public static final void m1213a(ComponentActivity componentActivity, SystemBarStyle statusBarStyle, SystemBarStyle navigationBarStyle) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        Intrinsics.checkNotNullParameter(navigationBarStyle, "navigationBarStyle");
        View decorView = componentActivity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        Function1 function1M1190b = statusBarStyle.m1190b();
        Resources resources = decorView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "view.resources");
        boolean zBooleanValue = ((Boolean) function1M1190b.invoke(resources)).booleanValue();
        Function1 function1M1190b2 = navigationBarStyle.m1190b();
        Resources resources2 = decorView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "view.resources");
        boolean zBooleanValue2 = ((Boolean) function1M1190b2.invoke(resources2)).booleanValue();
        InterfaceC0452p c0448l = f1208c;
        if (c0448l == null) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 29) {
                c0448l = new C0451o();
            } else if (i11 >= 26) {
                c0448l = new C0450n();
            } else if (i11 >= 23) {
                c0448l = new C0449m();
            } else {
                c0448l = new C0448l();
                f1208c = c0448l;
            }
        }
        InterfaceC0452p interfaceC0452p = c0448l;
        Window window = componentActivity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "window");
        interfaceC0452p.mo1215a(statusBarStyle, navigationBarStyle, window, decorView, zBooleanValue, zBooleanValue2);
    }

    /* renamed from: b */
    public static /* synthetic */ void m1214b(ComponentActivity componentActivity, SystemBarStyle systemBarStyle, SystemBarStyle systemBarStyle2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            systemBarStyle = SystemBarStyle.Companion.m1194b(SystemBarStyle.f1186e, 0, 0, null, 4, null);
        }
        if ((i11 & 2) != 0) {
            systemBarStyle2 = SystemBarStyle.Companion.m1194b(SystemBarStyle.f1186e, f1206a, f1207b, null, 4, null);
        }
        m1213a(componentActivity, systemBarStyle, systemBarStyle2);
    }
}
