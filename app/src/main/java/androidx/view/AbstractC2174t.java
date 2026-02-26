package androidx.view;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.C18527z0;
import p030b2.AbstractC3269r;

/* renamed from: androidx.lifecycle.t */
/* loaded from: classes.dex */
public abstract class AbstractC2174t {
    /* renamed from: a */
    public static final LifecycleCoroutineScope m10419a(Lifecycle lifecycle) {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        Intrinsics.checkNotNullParameter(lifecycle, "<this>");
        do {
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl2 = (LifecycleCoroutineScopeImpl) lifecycle.m10259c().get();
            if (lifecycleCoroutineScopeImpl2 != null) {
                return lifecycleCoroutineScopeImpl2;
            }
            lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(lifecycle, AbstractC18450n2.m59144b(null, 1, null).plus(C18527z0.m59438c().mo57683w0()));
        } while (!AbstractC3269r.m14909a(lifecycle.m10259c(), null, lifecycleCoroutineScopeImpl));
        lifecycleCoroutineScopeImpl.m10270h();
        return lifecycleCoroutineScopeImpl;
    }
}
