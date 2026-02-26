package androidx.fragment.app;

import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.h0 */
/* loaded from: classes3.dex */
public abstract class AbstractC2061h0 {
    /* renamed from: a */
    public static final Fragment m9936a(FragmentManager.InterfaceC2026j interfaceC2026j) {
        Intrinsics.checkNotNullParameter(interfaceC2026j, "<this>");
        ArrayList mOps = ((C2046a) interfaceC2026j).f7529c;
        Intrinsics.checkNotNullExpressionValue(mOps, "mOps");
        Fragment mFragment = ((AbstractC2075o0.a) CollectionsKt.last((List) mOps)).f7547b;
        Intrinsics.checkNotNullExpressionValue(mFragment, "mFragment");
        return mFragment;
    }

    /* renamed from: b */
    public static final Fragment m9937b(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<this>");
        return fragmentManager.m9717J0();
    }
}
