package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.flow.internal.AbstractC18320b;
import kotlinx.coroutines.flow.internal.AbstractC18321c;
import kotlinx.coroutines.internal.AbstractC18395d;
import p030b2.AbstractC3269r;

/* renamed from: kotlinx.coroutines.flow.j1 */
/* loaded from: classes3.dex */
public final class C18340j1 extends AbstractC18321c {

    /* renamed from: a */
    public final AtomicReference f53567a = new AtomicReference(null);

    @Override // kotlinx.coroutines.flow.internal.AbstractC18321c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo58771a(StateFlowImpl stateFlowImpl) {
        if (AbstractC18395d.m58996a(this.f53567a) != null) {
            return false;
        }
        AbstractC18395d.m58997b(this.f53567a, AbstractC18311i1.f53516a);
        return true;
    }

    /* renamed from: e */
    public final Object m58883e(Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        if (!AbstractC3269r.m14909a(this.f53567a, AbstractC18311i1.f53516a, c18451o)) {
            Result.Companion companion = Result.INSTANCE;
            c18451o.resumeWith(Result.m74317constructorimpl(Unit.INSTANCE));
        }
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59153B : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC18321c
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Continuation[] mo58772b(StateFlowImpl stateFlowImpl) {
        AbstractC18395d.m58997b(this.f53567a, null);
        return AbstractC18320b.f53554a;
    }

    /* renamed from: g */
    public final void m58885g() {
        AtomicReference atomicReference = this.f53567a;
        while (true) {
            Object objM58996a = AbstractC18395d.m58996a(atomicReference);
            if (objM58996a == null || objM58996a == AbstractC18311i1.f53517b) {
                return;
            }
            if (objM58996a == AbstractC18311i1.f53516a) {
                if (AbstractC3269r.m14909a(this.f53567a, objM58996a, AbstractC18311i1.f53517b)) {
                    return;
                }
            } else if (AbstractC3269r.m14909a(this.f53567a, objM58996a, AbstractC18311i1.f53516a)) {
                Result.Companion companion = Result.INSTANCE;
                ((C18451o) objM58996a).resumeWith(Result.m74317constructorimpl(Unit.INSTANCE));
                return;
            }
        }
    }

    /* renamed from: h */
    public final boolean m58886h() {
        Object andSet = this.f53567a.getAndSet(AbstractC18311i1.f53516a);
        Intrinsics.checkNotNull(andSet);
        return andSet == AbstractC18311i1.f53517b;
    }
}
