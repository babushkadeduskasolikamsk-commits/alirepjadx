package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* renamed from: kotlinx.coroutines.flow.internal.i */
/* loaded from: classes3.dex */
public interface InterfaceC18327i extends InterfaceC18294d {

    /* renamed from: kotlinx.coroutines.flow.internal.i$a */
    /* loaded from: classes6.dex */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ InterfaceC18294d m58874a(InterfaceC18327i interfaceC18327i, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i12 & 1) != 0) {
                coroutineContext = EmptyCoroutineContext.INSTANCE;
            }
            if ((i12 & 2) != 0) {
                i11 = -3;
            }
            if ((i12 & 4) != 0) {
                bufferOverflow = BufferOverflow.SUSPEND;
            }
            return interfaceC18327i.mo58745d(coroutineContext, i11, bufferOverflow);
        }
    }

    /* renamed from: d */
    InterfaceC18294d mo58745d(CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow);
}
