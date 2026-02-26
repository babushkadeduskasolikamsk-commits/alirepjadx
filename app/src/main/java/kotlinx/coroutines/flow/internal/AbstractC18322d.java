package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.internal.AbstractC18408j0;

/* renamed from: kotlinx.coroutines.flow.internal.d */
/* loaded from: classes6.dex */
public abstract class AbstractC18322d {
    /* renamed from: b */
    public static final ChannelFlow m58869b(InterfaceC18294d interfaceC18294d) {
        ChannelFlow channelFlow = interfaceC18294d instanceof ChannelFlow ? (ChannelFlow) interfaceC18294d : null;
        if (channelFlow == null) {
            return new C18323e(interfaceC18294d, null, 0, null, 14, null);
        }
        return channelFlow;
    }

    /* renamed from: c */
    public static final Object m58870c(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, Continuation continuation) {
        Object objM59044i = AbstractC18408j0.m59044i(coroutineContext, obj2);
        try {
            C18336r c18336r = new C18336r(continuation, coroutineContext);
            Object objWrapWithContinuationImpl = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt.wrapWithContinuationImpl(function2, obj, c18336r) : ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(obj, c18336r);
            AbstractC18408j0.m59041f(coroutineContext, objM59044i);
            if (objWrapWithContinuationImpl == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objWrapWithContinuationImpl;
        } catch (Throwable th2) {
            AbstractC18408j0.m59041f(coroutineContext, objM59044i);
            throw th2;
        }
    }

    /* renamed from: d */
    public static /* synthetic */ Object m58871d(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, Continuation continuation, int i11, Object obj3) {
        if ((i11 & 4) != 0) {
            obj2 = AbstractC18408j0.m59042g(coroutineContext);
        }
        return m58870c(coroutineContext, obj, obj2, function2, continuation);
    }

    /* renamed from: e */
    public static final InterfaceC18297e m58872e(InterfaceC18297e interfaceC18297e, CoroutineContext coroutineContext) {
        return ((interfaceC18297e instanceof C18335q) || (interfaceC18297e instanceof C18329k)) ? interfaceC18297e : new UndispatchedContextCollector(interfaceC18297e, coroutineContext);
    }
}
