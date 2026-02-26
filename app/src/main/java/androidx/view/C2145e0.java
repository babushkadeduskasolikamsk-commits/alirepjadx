package androidx.view;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.C18527z0;

/* renamed from: androidx.lifecycle.e0 */
/* loaded from: classes.dex */
public final class C2145e0 extends AbstractC18385i0 {

    /* renamed from: b */
    public final C2156k f7807b = new C2156k();

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: i0 */
    public void mo10332i0(CoroutineContext context, Runnable block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        this.f7807b.m10379c(context, block);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: r0 */
    public boolean mo10333r0(CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C18527z0.m59438c().mo57683w0().mo10333r0(context)) {
            return true;
        }
        return !this.f7807b.m10378b();
    }
}
