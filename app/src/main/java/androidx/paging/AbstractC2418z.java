package androidx.paging;

import androidx.paging.AbstractC2396o1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.paging.z */
/* loaded from: classes3.dex */
public abstract class AbstractC2418z {
    /* renamed from: a */
    public static final boolean m11361a(C2367j shouldPrioritizeOver, C2367j previous, LoadType loadType) {
        Intrinsics.checkNotNullParameter(shouldPrioritizeOver, "$this$shouldPrioritizeOver");
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        if (shouldPrioritizeOver.m11213a() > previous.m11213a()) {
            return true;
        }
        if ((previous.m11214b() instanceof AbstractC2396o1.b) && (shouldPrioritizeOver.m11214b() instanceof AbstractC2396o1.a)) {
            return true;
        }
        if ((shouldPrioritizeOver.m11214b() instanceof AbstractC2396o1.b) && (previous.m11214b() instanceof AbstractC2396o1.a)) {
            return false;
        }
        if (shouldPrioritizeOver.m11214b().m11300a() != previous.m11214b().m11300a() || shouldPrioritizeOver.m11214b().m11301b() != previous.m11214b().m11301b()) {
            return true;
        }
        if (loadType != LoadType.PREPEND || previous.m11214b().m11303d() >= shouldPrioritizeOver.m11214b().m11303d()) {
            return loadType != LoadType.APPEND || previous.m11214b().m11302c() >= shouldPrioritizeOver.m11214b().m11302c();
        }
        return false;
    }
}
