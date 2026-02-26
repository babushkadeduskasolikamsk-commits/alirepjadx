package p007a3;

import android.view.accessibility.AccessibilityManager;

/* renamed from: a3.b */
/* loaded from: classes3.dex */
public abstract class AbstractC0081b {

    /* renamed from: a3.b$a */
    public static class a {
        /* renamed from: a */
        public static boolean m227a(AccessibilityManager accessibilityManager, b bVar) {
            return accessibilityManager.addTouchExplorationStateChangeListener(new c(bVar));
        }

        /* renamed from: b */
        public static boolean m228b(AccessibilityManager accessibilityManager, b bVar) {
            return accessibilityManager.removeTouchExplorationStateChangeListener(new c(bVar));
        }
    }

    /* renamed from: a3.b$b */
    public interface b {
        void onTouchExplorationStateChanged(boolean z11);
    }

    /* renamed from: a3.b$c */
    public static final class c implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* renamed from: a */
        public final b f148a;

        public c(b bVar) {
            this.f148a = bVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f148a.equals(((c) obj).f148a);
            }
            return false;
        }

        public int hashCode() {
            return this.f148a.hashCode();
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z11) {
            this.f148a.onTouchExplorationStateChanged(z11);
        }
    }

    /* renamed from: a */
    public static boolean m225a(AccessibilityManager accessibilityManager, b bVar) {
        return a.m227a(accessibilityManager, bVar);
    }

    /* renamed from: b */
    public static boolean m226b(AccessibilityManager accessibilityManager, b bVar) {
        return a.m228b(accessibilityManager, bVar);
    }
}
