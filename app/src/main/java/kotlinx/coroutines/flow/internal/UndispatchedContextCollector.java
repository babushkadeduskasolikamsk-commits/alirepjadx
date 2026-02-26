package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.internal.AbstractC18408j0;

/* loaded from: classes6.dex */
public final class UndispatchedContextCollector implements InterfaceC18297e {

    /* renamed from: a */
    public final CoroutineContext f53547a;

    /* renamed from: b */
    public final Object f53548b;

    /* renamed from: c */
    public final Function2 f53549c;

    public UndispatchedContextCollector(InterfaceC18297e interfaceC18297e, CoroutineContext coroutineContext) {
        this.f53547a = coroutineContext;
        this.f53548b = AbstractC18408j0.m59042g(coroutineContext);
        this.f53549c = new UndispatchedContextCollector$emitRef$1(interfaceC18297e, null);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18297e
    public Object emit(Object obj, Continuation continuation) {
        Object objM58870c = AbstractC18322d.m58870c(this.f53547a, obj, this.f53548b, this.f53549c, continuation);
        return objM58870c == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58870c : Unit.INSTANCE;
    }
}
