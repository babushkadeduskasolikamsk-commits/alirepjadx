package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: kotlinx.coroutines.i2 */
/* loaded from: classes3.dex */
public final class C18387i2 extends AbstractC18524y1 {

    /* renamed from: e */
    public final C18451o f53589e;

    public C18387i2(C18451o c18451o) {
        this.f53589e = c18451o;
    }

    @Override // kotlinx.coroutines.AbstractC18524y1
    /* renamed from: v */
    public boolean mo58289v() {
        return false;
    }

    @Override // kotlinx.coroutines.AbstractC18524y1
    /* renamed from: w */
    public void mo58290w(Throwable th2) {
        Object objM58276o0 = m59431u().m58276o0();
        if (objM58276o0 instanceof C18192b0) {
            C18451o c18451o = this.f53589e;
            Result.Companion companion = Result.INSTANCE;
            c18451o.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(((C18192b0) objM58276o0).f53312a)));
        } else {
            C18451o c18451o2 = this.f53589e;
            Result.Companion companion2 = Result.INSTANCE;
            c18451o2.resumeWith(Result.m74317constructorimpl(AbstractC18528z1.m59446h(objM58276o0)));
        }
    }
}
