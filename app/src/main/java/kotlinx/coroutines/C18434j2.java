package kotlinx.coroutines;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: kotlinx.coroutines.j2 */
/* loaded from: classes6.dex */
public final class C18434j2 extends AbstractC18524y1 {

    /* renamed from: e */
    public final Continuation f53658e;

    public C18434j2(Continuation continuation) {
        this.f53658e = continuation;
    }

    @Override // kotlinx.coroutines.AbstractC18524y1
    /* renamed from: v */
    public boolean mo58289v() {
        return false;
    }

    @Override // kotlinx.coroutines.AbstractC18524y1
    /* renamed from: w */
    public void mo58290w(Throwable th2) {
        Continuation continuation = this.f53658e;
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m74317constructorimpl(Unit.INSTANCE));
    }
}
