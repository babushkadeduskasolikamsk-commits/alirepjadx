package se;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: se.b */
/* loaded from: classes.dex */
public abstract class AbstractC21520b {
    /* renamed from: a */
    public static final String m69056a(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return C21519a.f63778d.m69054m(bundle);
    }

    /* renamed from: b */
    public static final String m69057b(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Bundle bundleM9588h2 = fragment.m9588h2();
        if (bundleM9588h2 != null) {
            return m69056a(bundleM9588h2);
        }
        return null;
    }

    /* renamed from: c */
    public static final void m69058c(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        C21519a.f63778d.m69055n(bundle, str);
    }

    /* renamed from: d */
    public static final void m69059d(Fragment fragment, String str) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (str == null) {
            return;
        }
        Bundle bundleM9588h2 = fragment.m9588h2();
        if (bundleM9588h2 == null) {
            bundleM9588h2 = new Bundle();
        }
        m69058c(bundleM9588h2, str);
        fragment.m9642z4(bundleM9588h2);
    }
}
