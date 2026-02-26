package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractC18330l;
import kotlinx.coroutines.internal.C18394c0;

/* renamed from: kotlinx.coroutines.flow.i1 */
/* loaded from: classes3.dex */
public abstract class AbstractC18311i1 {

    /* renamed from: a */
    public static final C18394c0 f53516a = new C18394c0("NONE");

    /* renamed from: b */
    public static final C18394c0 f53517b = new C18394c0("PENDING");

    /* renamed from: a */
    public static final InterfaceC18369w0 m58842a(Object obj) {
        if (obj == null) {
            obj = AbstractC18330l.f53560a;
        }
        return new StateFlowImpl(obj);
    }

    /* renamed from: d */
    public static final InterfaceC18294d m58845d(InterfaceC18308h1 interfaceC18308h1, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        return (((i11 < 0 || i11 >= 2) && i11 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? AbstractC18290b1.m58767e(interfaceC18308h1, coroutineContext, i11, bufferOverflow) : interfaceC18308h1;
    }
}
