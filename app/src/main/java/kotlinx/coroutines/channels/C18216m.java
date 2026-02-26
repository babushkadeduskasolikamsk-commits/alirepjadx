package kotlinx.coroutines.channels;

import kotlin.ExceptionsKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.channels.C18213j;
import kotlinx.coroutines.internal.AbstractC18426v;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.InterfaceC18485j;

/* renamed from: kotlinx.coroutines.channels.m */
/* loaded from: classes6.dex */
public class C18216m extends BufferedChannel {

    /* renamed from: m */
    public final int f53371m;

    /* renamed from: n */
    public final BufferOverflow f53372n;

    public C18216m(int i11, BufferOverflow bufferOverflow, Function1 function1) {
        super(i11, function1);
        this.f53371m = i11;
        this.f53372n = bufferOverflow;
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + Reflection.getOrCreateKotlinClass(BufferedChannel.class).getSimpleName() + " instead").toString());
        }
        if (i11 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i11 + " was specified").toString());
    }

    /* renamed from: E1 */
    public static /* synthetic */ Object m58597E1(C18216m c18216m, Object obj, Continuation continuation) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionM59104c;
        Object objM58599G1 = c18216m.m58599G1(obj, true);
        if (!(objM58599G1 instanceof C18213j.a)) {
            return Unit.INSTANCE;
        }
        C18213j.m58550e(objM58599G1);
        Function1 function1 = c18216m.f53327b;
        if (function1 == null || (undeliveredElementExceptionM59104c = AbstractC18426v.m59104c(function1, obj, null, 2, null)) == null) {
            throw c18216m.m58443r0();
        }
        ExceptionsKt.addSuppressed(undeliveredElementExceptionM59104c, c18216m.m58443r0());
        throw undeliveredElementExceptionM59104c;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.InterfaceC18221r
    /* renamed from: B */
    public Object mo11151B(Object obj, Continuation continuation) {
        return m58597E1(this, obj, continuation);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* renamed from: F0 */
    public boolean mo58387F0() {
        return this.f53372n == BufferOverflow.DROP_OLDEST;
    }

    /* renamed from: F1 */
    public final Object m58598F1(Object obj, boolean z11) {
        Function1 function1;
        UndeliveredElementException undeliveredElementExceptionM59104c;
        Object objMo58426f = super.mo58426f(obj);
        if (C18213j.m58554i(objMo58426f) || C18213j.m58553h(objMo58426f)) {
            return objMo58426f;
        }
        if (!z11 || (function1 = this.f53327b) == null || (undeliveredElementExceptionM59104c = AbstractC18426v.m59104c(function1, obj, null, 2, null)) == null) {
            return C18213j.f53365b.m58559c(Unit.INSTANCE);
        }
        throw undeliveredElementExceptionM59104c;
    }

    /* renamed from: G1 */
    public final Object m58599G1(Object obj, boolean z11) {
        return this.f53372n == BufferOverflow.DROP_LATEST ? m58598F1(obj, z11) : m58450u1(obj);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.InterfaceC18221r
    /* renamed from: f */
    public Object mo58426f(Object obj) {
        return m58599G1(obj, false);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* renamed from: k1 */
    public void mo58434k1(InterfaceC18485j interfaceC18485j, Object obj) {
        Object objMo58426f = mo58426f(obj);
        if (!(objMo58426f instanceof C18213j.c)) {
            interfaceC18485j.mo59279d(Unit.INSTANCE);
        } else {
            if (!(objMo58426f instanceof C18213j.a)) {
                throw new IllegalStateException("unreachable");
            }
            C18213j.m58550e(objMo58426f);
            interfaceC18485j.mo59279d(BufferedChannelKt.m58498z());
        }
    }
}
