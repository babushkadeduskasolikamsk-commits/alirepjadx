package androidx.core.view;

import android.os.Build;
import android.view.DisplayCutout;
import androidx.core.util.AbstractC1609d;

/* renamed from: androidx.core.view.e */
/* loaded from: classes3.dex */
public final class C1674e {

    /* renamed from: a */
    public final DisplayCutout f6398a;

    /* renamed from: androidx.core.view.e$a */
    public static class a {
        /* renamed from: a */
        public static int m7568a(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        /* renamed from: b */
        public static int m7569b(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        /* renamed from: c */
        public static int m7570c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        /* renamed from: d */
        public static int m7571d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    public C1674e(DisplayCutout displayCutout) {
        this.f6398a = displayCutout;
    }

    /* renamed from: e */
    public static C1674e m7563e(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C1674e(displayCutout);
    }

    /* renamed from: a */
    public int m7564a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m7568a(this.f6398a);
        }
        return 0;
    }

    /* renamed from: b */
    public int m7565b() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m7569b(this.f6398a);
        }
        return 0;
    }

    /* renamed from: c */
    public int m7566c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m7570c(this.f6398a);
        }
        return 0;
    }

    /* renamed from: d */
    public int m7567d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m7571d(this.f6398a);
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1674e.class != obj.getClass()) {
            return false;
        }
        return AbstractC1609d.m7151a(this.f6398a, ((C1674e) obj).f6398a);
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f6398a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f6398a + "}";
    }
}
