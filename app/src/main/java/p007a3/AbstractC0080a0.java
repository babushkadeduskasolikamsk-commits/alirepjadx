package p007a3;

import android.view.View;
import android.view.accessibility.AccessibilityRecord;

/* renamed from: a3.a0 */
/* loaded from: classes.dex */
public abstract class AbstractC0080a0 {

    /* renamed from: a3.a0$a */
    public static class a {
        /* renamed from: a */
        public static void m222a(AccessibilityRecord accessibilityRecord, int i11) {
            accessibilityRecord.setMaxScrollX(i11);
        }

        /* renamed from: b */
        public static void m223b(AccessibilityRecord accessibilityRecord, int i11) {
            accessibilityRecord.setMaxScrollY(i11);
        }
    }

    /* renamed from: a3.a0$b */
    /* loaded from: classes3.dex */
    public static class b {
        /* renamed from: a */
        public static void m224a(AccessibilityRecord accessibilityRecord, View view, int i11) {
            accessibilityRecord.setSource(view, i11);
        }
    }

    /* renamed from: a */
    public static void m219a(AccessibilityRecord accessibilityRecord, int i11) {
        a.m222a(accessibilityRecord, i11);
    }

    /* renamed from: b */
    public static void m220b(AccessibilityRecord accessibilityRecord, int i11) {
        a.m223b(accessibilityRecord, i11);
    }

    /* renamed from: c */
    public static void m221c(AccessibilityRecord accessibilityRecord, View view, int i11) {
        b.m224a(accessibilityRecord, view, i11);
    }
}
