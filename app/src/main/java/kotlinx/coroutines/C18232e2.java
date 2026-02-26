package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* renamed from: kotlinx.coroutines.e2 */
/* loaded from: classes6.dex */
public final class C18232e2 extends AbstractCoroutineContextElement implements InterfaceC18512v1 {

    /* renamed from: a */
    public static final C18232e2 f53388a = new C18232e2();

    public C18232e2() {
        super(InterfaceC18512v1.f53781m0);
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: S */
    public Object mo58242S(Continuation continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: a */
    public Sequence mo58257a() {
        return SequencesKt.emptySequence();
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: b */
    public void mo58259b(CancellationException cancellationException) {
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: d0 */
    public InterfaceC18502t mo58261d0(InterfaceC18510v interfaceC18510v) {
        return C18236f2.f53394a;
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: h */
    public boolean mo58265h() {
        return false;
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: i */
    public InterfaceC18193b1 mo58267i(boolean z11, boolean z12, Function1 function1) {
        return C18236f2.f53394a;
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    public boolean isCancelled() {
        return false;
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: j */
    public CancellationException mo58269j() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: s */
    public InterfaceC18193b1 mo58278s(Function1 function1) {
        return C18236f2.f53394a;
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }
}
