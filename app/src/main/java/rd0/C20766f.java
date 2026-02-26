package rd0;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: rd0.f */
/* loaded from: classes3.dex */
public final class C20766f {

    /* renamed from: a */
    public static final C20766f f61365a = new C20766f();

    /* renamed from: b */
    public static final Set f61366b = new LinkedHashSet();

    /* renamed from: c */
    public static final Set f61367c = new LinkedHashSet();

    /* renamed from: a */
    public final boolean m66497a(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return f61367c.contains(fragment);
    }

    /* renamed from: b */
    public final boolean m66498b(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return f61366b.contains(fragment);
    }

    /* renamed from: c */
    public final void m66499c(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        f61366b.remove(fragment);
    }

    /* renamed from: d */
    public final void m66500d(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        f61367c.remove(fragment);
        View viewM9549S2 = fragment.m9549S2();
        if (viewM9549S2 != null) {
            ViewCompat.m7296v0(viewM9549S2);
        }
    }

    /* renamed from: e */
    public final void m66501e(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        f61367c.add(fragment);
        View viewM9549S2 = fragment.m9549S2();
        if (viewM9549S2 != null) {
            ViewCompat.m7296v0(viewM9549S2);
        }
    }

    /* renamed from: f */
    public final void m66502f(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        f61366b.add(fragment);
        View viewM9549S2 = fragment.m9549S2();
        if (viewM9549S2 != null) {
            ViewCompat.m7296v0(viewM9549S2);
        }
    }
}
