package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* renamed from: kotlinx.coroutines.u1 */
/* loaded from: classes3.dex */
public final class C18508u1 extends AbstractC18524y1 {

    /* renamed from: e */
    public final Function1 f53779e;

    public C18508u1(Function1 function1) {
        this.f53779e = function1;
    }

    @Override // kotlinx.coroutines.AbstractC18524y1
    /* renamed from: v */
    public boolean mo58289v() {
        return false;
    }

    @Override // kotlinx.coroutines.AbstractC18524y1
    /* renamed from: w */
    public void mo58290w(Throwable th2) {
        this.f53779e.invoke(th2);
    }
}
