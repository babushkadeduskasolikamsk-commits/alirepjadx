package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* renamed from: kotlinx.coroutines.flow.internal.s */
/* loaded from: classes6.dex */
public final class C18337s extends SharedFlowImpl implements InterfaceC18308h1 {
    public C18337s(int i11) {
        super(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
        mo58744b(Integer.valueOf(i11));
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18308h1
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) m58731M()).intValue());
        }
        return numValueOf;
    }

    /* renamed from: a0 */
    public final boolean m58880a0(int i11) {
        boolean zMo58744b;
        synchronized (this) {
            zMo58744b = mo58744b(Integer.valueOf(((Number) m58731M()).intValue() + i11));
        }
        return zMo58744b;
    }
}
