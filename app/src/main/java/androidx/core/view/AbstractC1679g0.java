package androidx.core.view;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* renamed from: androidx.core.view.g0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1679g0 {

    /* renamed from: androidx.core.view.g0$a */
    public static class a {
        /* renamed from: a */
        public static boolean m7603a(ViewParent viewParent, View view, float f11, float f12, boolean z11) {
            return viewParent.onNestedFling(view, f11, f12, z11);
        }

        /* renamed from: b */
        public static boolean m7604b(ViewParent viewParent, View view, float f11, float f12) {
            return viewParent.onNestedPreFling(view, f11, f12);
        }

        /* renamed from: c */
        public static void m7605c(ViewParent viewParent, View view, int i11, int i12, int[] iArr) {
            viewParent.onNestedPreScroll(view, i11, i12, iArr);
        }

        /* renamed from: d */
        public static void m7606d(ViewParent viewParent, View view, int i11, int i12, int i13, int i14) {
            viewParent.onNestedScroll(view, i11, i12, i13, i14);
        }

        /* renamed from: e */
        public static void m7607e(ViewParent viewParent, View view, View view2, int i11) {
            viewParent.onNestedScrollAccepted(view, view2, i11);
        }

        /* renamed from: f */
        public static boolean m7608f(ViewParent viewParent, View view, View view2, int i11) {
            return viewParent.onStartNestedScroll(view, view2, i11);
        }

        /* renamed from: g */
        public static void m7609g(ViewParent viewParent, View view) {
            viewParent.onStopNestedScroll(view);
        }
    }

    /* renamed from: a */
    public static boolean m7596a(ViewParent viewParent, View view, float f11, float f12, boolean z11) {
        try {
            return a.m7603a(viewParent, view, f11, f12, z11);
        } catch (AbstractMethodError e11) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedFling", e11);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m7597b(ViewParent viewParent, View view, float f11, float f12) {
        try {
            return a.m7604b(viewParent, view, f11, f12);
        } catch (AbstractMethodError e11) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e11);
            return false;
        }
    }

    /* renamed from: c */
    public static void m7598c(ViewParent viewParent, View view, int i11, int i12, int[] iArr, int i13) {
        if (viewParent instanceof InterfaceC1700r) {
            ((InterfaceC1700r) viewParent).mo1829k(view, i11, i12, iArr, i13);
            return;
        }
        if (i13 == 0) {
            try {
                a.m7605c(viewParent, view, i11, i12, iArr);
            } catch (AbstractMethodError e11) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e11);
            }
        }
    }

    /* renamed from: d */
    public static void m7599d(ViewParent viewParent, View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        if (viewParent instanceof InterfaceC1702s) {
            ((InterfaceC1702s) viewParent).mo1831m(view, i11, i12, i13, i14, i15, iArr);
            return;
        }
        iArr[0] = iArr[0] + i13;
        iArr[1] = iArr[1] + i14;
        if (viewParent instanceof InterfaceC1700r) {
            ((InterfaceC1700r) viewParent).mo1832n(view, i11, i12, i13, i14, i15);
            return;
        }
        if (i15 == 0) {
            try {
                a.m7606d(viewParent, view, i11, i12, i13, i14);
            } catch (AbstractMethodError e11) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e11);
            }
        }
    }

    /* renamed from: e */
    public static void m7600e(ViewParent viewParent, View view, View view2, int i11, int i12) {
        if (viewParent instanceof InterfaceC1700r) {
            ((InterfaceC1700r) viewParent).mo1819a(view, view2, i11, i12);
            return;
        }
        if (i12 == 0) {
            try {
                a.m7607e(viewParent, view, view2, i11);
            } catch (AbstractMethodError e11) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e11);
            }
        }
    }

    /* renamed from: f */
    public static boolean m7601f(ViewParent viewParent, View view, View view2, int i11, int i12) {
        if (viewParent instanceof InterfaceC1700r) {
            return ((InterfaceC1700r) viewParent).mo1833o(view, view2, i11, i12);
        }
        if (i12 != 0) {
            return false;
        }
        try {
            return a.m7608f(viewParent, view, view2, i11);
        } catch (AbstractMethodError e11) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e11);
            return false;
        }
    }

    /* renamed from: g */
    public static void m7602g(ViewParent viewParent, View view, int i11) {
        if (viewParent instanceof InterfaceC1700r) {
            ((InterfaceC1700r) viewParent).mo1828j(view, i11);
            return;
        }
        if (i11 == 0) {
            try {
                a.m7609g(viewParent, view);
            } catch (AbstractMethodError e11) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e11);
            }
        }
    }
}
