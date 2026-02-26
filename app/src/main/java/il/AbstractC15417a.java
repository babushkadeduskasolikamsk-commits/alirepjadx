package il;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;
import p563rq.AbstractC20857b;
import tk.AbstractC21885b;

/* renamed from: il.a */
/* loaded from: classes4.dex */
public abstract class AbstractC15417a {
    /* renamed from: a */
    public static final void m53525a(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        fragment.m9613p4().getWindow().setStatusBarColor(ContextCompat.m6900d(fragment.m9619r4(), AbstractC20857b.f61732g));
        fragment.m9613p4().getWindow().setNavigationBarColor(ContextCompat.m6900d(fragment.m9619r4(), AbstractC20857b.f61732g));
    }

    /* renamed from: b */
    public static final void m53526b(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        fragment.m9613p4().getWindow().setStatusBarColor(ContextCompat.m6900d(fragment.m9619r4(), AbstractC21885b.f65067a));
        fragment.m9613p4().getWindow().setNavigationBarColor(ContextCompat.m6900d(fragment.m9619r4(), AbstractC21885b.f65067a));
    }
}
