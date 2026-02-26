package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* renamed from: kotlinx.coroutines.y1 */
/* loaded from: classes3.dex */
public abstract class AbstractC18524y1 extends LockFreeLinkedListNode implements InterfaceC18193b1, InterfaceC18465r1 {

    /* renamed from: d */
    public JobSupport f53791d;

    @Override // kotlinx.coroutines.InterfaceC18193b1
    /* renamed from: a */
    public void mo8036a() {
        m59431u().m58235O0(this);
    }

    @Override // kotlinx.coroutines.InterfaceC18465r1
    /* renamed from: b */
    public C18226d2 mo58295b() {
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC18465r1
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return AbstractC18456p0.m59194a(this) + '@' + AbstractC18456p0.m59195b(this) + "[job@" + AbstractC18456p0.m59195b(m59431u()) + ']';
    }

    /* renamed from: u */
    public final JobSupport m59431u() {
        JobSupport jobSupport = this.f53791d;
        if (jobSupport != null) {
            return jobSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("job");
        return null;
    }

    /* renamed from: v */
    public abstract boolean mo58289v();

    /* renamed from: w */
    public abstract void mo58290w(Throwable th2);

    /* renamed from: x */
    public final void m59432x(JobSupport jobSupport) {
        this.f53791d = jobSupport;
    }
}
