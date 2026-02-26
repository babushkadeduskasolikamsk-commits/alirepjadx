package androidx.core.view.accessibility;

import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class AccessibilityEventCompat {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface ContentChangeType {
    }

    /* renamed from: androidx.core.view.accessibility.AccessibilityEventCompat$a */
    public static class C1667a {
        /* renamed from: a */
        public static int m7548a(AccessibilityEvent accessibilityEvent) {
            return accessibilityEvent.getContentChangeTypes();
        }

        /* renamed from: b */
        public static void m7549b(AccessibilityEvent accessibilityEvent, int i11) {
            accessibilityEvent.setContentChangeTypes(i11);
        }
    }

    /* renamed from: a */
    public static int m7546a(AccessibilityEvent accessibilityEvent) {
        return C1667a.m7548a(accessibilityEvent);
    }

    /* renamed from: b */
    public static void m7547b(AccessibilityEvent accessibilityEvent, int i11) {
        C1667a.m7549b(accessibilityEvent, i11);
    }
}
