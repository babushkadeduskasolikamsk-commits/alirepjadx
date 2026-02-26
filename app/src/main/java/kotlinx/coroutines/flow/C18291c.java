package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC18219p;
import kotlinx.coroutines.flow.internal.ChannelFlow;

/* renamed from: kotlinx.coroutines.flow.c */
/* loaded from: classes3.dex */
public class C18291c extends ChannelFlow {

    /* renamed from: d */
    public final Function2 f53505d;

    public /* synthetic */ C18291c(Function2 function2, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i12 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i12 & 4) != 0 ? -2 : i11, (i12 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    /* renamed from: o */
    public static /* synthetic */ Object m58770o(C18291c c18291c, InterfaceC18219p interfaceC18219p, Continuation continuation) {
        Object objInvoke = c18291c.f53505d.invoke(interfaceC18219p, continuation);
        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: i */
    public Object mo58631i(InterfaceC18219p interfaceC18219p, Continuation continuation) {
        return m58770o(this, interfaceC18219p, continuation);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: j */
    public ChannelFlow mo58632j(CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        return new C18291c(this.f53505d, coroutineContext, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public String toString() {
        return "block[" + this.f53505d + "] -> " + super.toString();
    }

    public C18291c(Function2 function2, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        super(coroutineContext, i11, bufferOverflow);
        this.f53505d = function2;
    }
}
