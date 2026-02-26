package kotlinx.coroutines.channels;

import kotlin.jvm.functions.Function1;

/* renamed from: kotlinx.coroutines.channels.i */
/* loaded from: classes3.dex */
public abstract class AbstractC18212i {
    /* renamed from: a */
    public static final InterfaceC18210g m58544a(int i11, BufferOverflow bufferOverflow, Function1 function1) {
        if (i11 == -2) {
            return bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(InterfaceC18210g.f53361n0.m58541a(), function1) : new C18216m(1, bufferOverflow, function1);
        }
        if (i11 != -1) {
            return i11 != 0 ? i11 != Integer.MAX_VALUE ? bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(i11, function1) : new C18216m(i11, bufferOverflow, function1) : new BufferedChannel(Integer.MAX_VALUE, function1) : bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(0, function1) : new C18216m(1, bufferOverflow, function1);
        }
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            return new C18216m(1, BufferOverflow.DROP_OLDEST, function1);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC18210g m58545b(int i11, BufferOverflow bufferOverflow, Function1 function1, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        if ((i12 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i12 & 4) != 0) {
            function1 = null;
        }
        return m58544a(i11, bufferOverflow, function1);
    }
}
