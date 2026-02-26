package androidx.core.view;

import android.view.ViewGroup;

/* renamed from: androidx.core.view.f0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1677f0 {

    /* renamed from: androidx.core.view.f0$a */
    public static class a {
        /* renamed from: a */
        public static int m7588a(ViewGroup viewGroup) {
            return viewGroup.getLayoutMode();
        }
    }

    /* renamed from: androidx.core.view.f0$b */
    public static class b {
        /* renamed from: a */
        public static boolean m7589a(ViewGroup viewGroup) {
            return viewGroup.isTransitionGroup();
        }
    }

    /* renamed from: a */
    public static int m7586a(ViewGroup viewGroup) {
        return a.m7588a(viewGroup);
    }

    /* renamed from: b */
    public static boolean m7587b(ViewGroup viewGroup) {
        return b.m7589a(viewGroup);
    }
}
