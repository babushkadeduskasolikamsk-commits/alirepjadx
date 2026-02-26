package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.C18323e;
import kotlinx.coroutines.internal.C18394c0;

/* renamed from: kotlinx.coroutines.flow.b1 */
/* loaded from: classes3.dex */
public abstract class AbstractC18290b1 {

    /* renamed from: a */
    public static final C18394c0 f53504a = new C18394c0("NO_VALUE");

    /* renamed from: a */
    public static final InterfaceC18367v0 m58763a(int i11, int i12, BufferOverflow bufferOverflow) {
        if (i11 < 0) {
            throw new IllegalArgumentException(("replay cannot be negative, but was " + i11).toString());
        }
        if (i12 < 0) {
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + i12).toString());
        }
        if (i11 > 0 || i12 > 0 || bufferOverflow == BufferOverflow.SUSPEND) {
            int i13 = i12 + i11;
            if (i13 < 0) {
                i13 = Integer.MAX_VALUE;
            }
            return new SharedFlowImpl(i11, i13, bufferOverflow);
        }
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + bufferOverflow).toString());
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC18367v0 m58764b(int i11, int i12, BufferOverflow bufferOverflow, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        if ((i13 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return m58763a(i11, i12, bufferOverflow);
    }

    /* renamed from: e */
    public static final InterfaceC18294d m58767e(InterfaceC18287a1 interfaceC18287a1, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        return ((i11 == 0 || i11 == -3) && bufferOverflow == BufferOverflow.SUSPEND) ? interfaceC18287a1 : new C18323e(interfaceC18287a1, coroutineContext, i11, bufferOverflow);
    }

    /* renamed from: f */
    public static final Object m58768f(Object[] objArr, long j11) {
        return objArr[(objArr.length - 1) & ((int) j11)];
    }

    /* renamed from: g */
    public static final void m58769g(Object[] objArr, long j11, Object obj) {
        objArr[(objArr.length - 1) & ((int) j11)] = obj;
    }
}
