package androidx.core.view;

import android.graphics.Rect;
import android.view.Gravity;

/* renamed from: androidx.core.view.f */
/* loaded from: classes.dex */
public abstract class AbstractC1676f {

    /* renamed from: androidx.core.view.f$a */
    public static class a {
        /* renamed from: a */
        public static void m7585a(int i11, int i12, int i13, Rect rect, Rect rect2, int i14) {
            Gravity.apply(i11, i12, i13, rect, rect2, i14);
        }
    }

    /* renamed from: a */
    public static void m7583a(int i11, int i12, int i13, Rect rect, Rect rect2, int i14) {
        a.m7585a(i11, i12, i13, rect, rect2, i14);
    }

    /* renamed from: b */
    public static int m7584b(int i11, int i12) {
        return Gravity.getAbsoluteGravity(i11, i12);
    }
}
