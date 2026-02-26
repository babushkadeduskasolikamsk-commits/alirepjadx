package androidx.navigation.fragment;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.navigation.fragment.b */
/* loaded from: classes3.dex */
public abstract class AbstractC2244b {
    /* renamed from: a */
    public static final NavController m10792a(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return NavHostFragment.INSTANCE.m10789a(fragment);
    }
}
