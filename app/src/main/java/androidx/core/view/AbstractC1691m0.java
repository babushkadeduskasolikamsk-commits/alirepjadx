package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* renamed from: androidx.core.view.m0 */
/* loaded from: classes.dex */
public abstract class AbstractC1691m0 {

    /* renamed from: androidx.core.view.m0$a */
    /* loaded from: classes3.dex */
    public static class a {
        /* renamed from: a */
        public static void m7662a(Window window, boolean z11) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z11 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* renamed from: androidx.core.view.m0$b */
    public static class b {
        /* renamed from: a */
        public static void m7663a(Window window, boolean z11) {
            window.setDecorFitsSystemWindows(z11);
        }
    }

    /* renamed from: a */
    public static C1707u0 m7660a(Window window, View view) {
        return new C1707u0(window, view);
    }

    /* renamed from: b */
    public static void m7661b(Window window, boolean z11) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.m7663a(window, z11);
        } else {
            a.m7662a(window, z11);
        }
    }
}
