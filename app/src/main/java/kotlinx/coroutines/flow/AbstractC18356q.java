package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.C18323e;
import kotlinx.coroutines.flow.internal.InterfaceC18327i;

/* renamed from: kotlinx.coroutines.flow.q */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC18356q {
    /* renamed from: a */
    public static final InterfaceC18294d m58887a(InterfaceC18294d interfaceC18294d, int i11, BufferOverflow bufferOverflow) {
        int i12;
        if (i11 < 0 && i11 != -2 && i11 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i11).toString());
        }
        if (i11 == -1 && bufferOverflow != BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i11 == -1) {
            bufferOverflow = BufferOverflow.DROP_OLDEST;
            i12 = 0;
        } else {
            i12 = i11;
        }
        BufferOverflow bufferOverflow2 = bufferOverflow;
        if (interfaceC18294d instanceof InterfaceC18327i) {
            return InterfaceC18327i.a.m58874a((InterfaceC18327i) interfaceC18294d, null, i12, bufferOverflow2, 1, null);
        }
        return new C18323e(interfaceC18294d, null, i12, bufferOverflow2, 2, null);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC18294d m58888b(InterfaceC18294d interfaceC18294d, int i11, BufferOverflow bufferOverflow, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = -2;
        }
        if ((i12 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return AbstractC18300f.m58813f(interfaceC18294d, i11, bufferOverflow);
    }

    /* renamed from: c */
    public static final InterfaceC18294d m58889c(InterfaceC18294d interfaceC18294d) {
        return interfaceC18294d instanceof InterfaceC18285a ? interfaceC18294d : new CancellableFlowImpl(interfaceC18294d);
    }

    /* renamed from: d */
    public static final void m58890d(CoroutineContext coroutineContext) {
        if (coroutineContext.get(InterfaceC18512v1.f53781m0) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + coroutineContext).toString());
    }

    /* renamed from: e */
    public static final InterfaceC18294d m58891e(InterfaceC18294d interfaceC18294d) {
        return m58888b(interfaceC18294d, -1, null, 2, null);
    }

    /* renamed from: f */
    public static final InterfaceC18294d m58892f(InterfaceC18294d interfaceC18294d, CoroutineContext coroutineContext) {
        m58890d(coroutineContext);
        if (Intrinsics.areEqual(coroutineContext, EmptyCoroutineContext.INSTANCE)) {
            return interfaceC18294d;
        }
        if (interfaceC18294d instanceof InterfaceC18327i) {
            return InterfaceC18327i.a.m58874a((InterfaceC18327i) interfaceC18294d, coroutineContext, 0, null, 6, null);
        }
        return new C18323e(interfaceC18294d, coroutineContext, 0, null, 12, null);
    }
}
