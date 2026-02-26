package androidx.core.widget;

import android.widget.ListView;

/* renamed from: androidx.core.widget.g */
/* loaded from: classes3.dex */
public abstract class AbstractC1730g {

    /* renamed from: androidx.core.widget.g$a */
    public static class a {
        /* renamed from: a */
        public static boolean m7899a(ListView listView, int i11) {
            return listView.canScrollList(i11);
        }

        /* renamed from: b */
        public static void m7900b(ListView listView, int i11) {
            listView.scrollListBy(i11);
        }
    }

    /* renamed from: a */
    public static boolean m7897a(ListView listView, int i11) {
        return a.m7899a(listView, i11);
    }

    /* renamed from: b */
    public static void m7898b(ListView listView, int i11) {
        a.m7900b(listView, i11);
    }
}
