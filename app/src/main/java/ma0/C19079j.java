package ma0;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.internal.AbstractC18411l;

/* renamed from: ma0.j */
/* loaded from: classes3.dex */
public final class C19079j extends AbstractC18385i0 {

    /* renamed from: b */
    public static final C19079j f55555b = new C19079j();

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: i0 */
    public void mo10332i0(CoroutineContext coroutineContext, Runnable runnable) {
        C19071b.f55539h.m61156D0(runnable, true, false);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: q0 */
    public void mo58952q0(CoroutineContext coroutineContext, Runnable runnable) {
        C19071b.f55539h.m61156D0(runnable, true, true);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: t0 */
    public AbstractC18385i0 mo58329t0(int i11, String str) {
        AbstractC18411l.m59054a(i11);
        return i11 >= AbstractC19078i.f55552d ? AbstractC18411l.m59055b(this, str) : super.mo58329t0(i11, str);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    public String toString() {
        return "Dispatchers.IO";
    }
}
