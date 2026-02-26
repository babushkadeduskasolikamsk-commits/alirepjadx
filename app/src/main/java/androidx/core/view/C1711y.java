package androidx.core.view;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* renamed from: androidx.core.view.y */
/* loaded from: classes.dex */
public final class C1711y {

    /* renamed from: a */
    public final PointerIcon f6438a;

    /* renamed from: androidx.core.view.y$a */
    public static class a {
        /* renamed from: a */
        public static PointerIcon m7733a(Context context, int i11) {
            return PointerIcon.getSystemIcon(context, i11);
        }
    }

    public C1711y(PointerIcon pointerIcon) {
        this.f6438a = pointerIcon;
    }

    /* renamed from: b */
    public static C1711y m7731b(Context context, int i11) {
        return Build.VERSION.SDK_INT >= 24 ? new C1711y(a.m7733a(context, i11)) : new C1711y(null);
    }

    /* renamed from: a */
    public Object m7732a() {
        return this.f6438a;
    }
}
