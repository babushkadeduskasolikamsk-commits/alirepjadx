package qd0;

import androidx.fragment.app.AbstractC2086t;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: qd0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC20463a {
    /* renamed from: a */
    public static final boolean m65446a(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return m65448c(fragment) || fragment.m9613p4().isFinishing();
    }

    /* renamed from: b */
    public static final boolean m65447b(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return AbstractC2086t.m10104a(fragment) != 0;
    }

    /* renamed from: c */
    public static final boolean m65448c(Fragment fragment) {
        Fragment fragmentM9640z2;
        return (fragment.m9580e3() && !m65447b(fragment)) || ((fragmentM9640z2 = fragment.m9640z2()) != null && m65448c(fragmentM9640z2));
    }
}
