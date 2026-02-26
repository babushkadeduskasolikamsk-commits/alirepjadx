package androidx.fragment.app;

import android.view.View;
import androidx.collection.C1377a;
import androidx.transition.C2833c;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.p0 */
/* loaded from: classes3.dex */
public final class C2077p0 {

    /* renamed from: a */
    public static final C2077p0 f7556a;

    /* renamed from: b */
    public static final AbstractC2081r0 f7557b;

    /* renamed from: c */
    public static final AbstractC2081r0 f7558c;

    static {
        C2077p0 c2077p0 = new C2077p0();
        f7556a = c2077p0;
        f7557b = new C2079q0();
        f7558c = c2077p0.m10032b();
    }

    /* renamed from: a */
    public static final void m10029a(Fragment inFragment, Fragment outFragment, boolean z11, C1377a sharedElements, boolean z12) {
        Intrinsics.checkNotNullParameter(inFragment, "inFragment");
        Intrinsics.checkNotNullParameter(outFragment, "outFragment");
        Intrinsics.checkNotNullParameter(sharedElements, "sharedElements");
        if (z11) {
            outFragment.m9603m2();
        } else {
            inFragment.m9603m2();
        }
    }

    /* renamed from: c */
    public static final void m10030c(C1377a c1377a, C1377a namedViews) {
        Intrinsics.checkNotNullParameter(c1377a, "<this>");
        Intrinsics.checkNotNullParameter(namedViews, "namedViews");
        int size = c1377a.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!namedViews.containsKey((String) c1377a.m5522j(size))) {
                c1377a.mo5520h(size);
            }
        }
    }

    /* renamed from: d */
    public static final void m10031d(List views, int i11) {
        Intrinsics.checkNotNullParameter(views, "views");
        Iterator it = views.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i11);
        }
    }

    /* renamed from: b */
    public final AbstractC2081r0 m10032b() {
        try {
            Intrinsics.checkNotNull(C2833c.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (AbstractC2081r0) C2833c.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
