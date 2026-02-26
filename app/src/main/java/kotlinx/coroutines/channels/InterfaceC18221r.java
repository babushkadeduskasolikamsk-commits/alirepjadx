package kotlinx.coroutines.channels;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.AbstractC18392b0;

/* renamed from: kotlinx.coroutines.channels.r */
/* loaded from: classes3.dex */
public interface InterfaceC18221r {

    /* renamed from: kotlinx.coroutines.channels.r$a */
    /* loaded from: classes6.dex */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ boolean m58603a(InterfaceC18221r interfaceC18221r, Throwable th2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i11 & 1) != 0) {
                th2 = null;
            }
            return interfaceC18221r.mo11154z(th2);
        }

        /* renamed from: b */
        public static boolean m58604b(InterfaceC18221r interfaceC18221r, Object obj) throws Throwable {
            Object objMo58426f = interfaceC18221r.mo58426f(obj);
            if (C18213j.m58554i(objMo58426f)) {
                return true;
            }
            Throwable thM58550e = C18213j.m58550e(objMo58426f);
            if (thM58550e == null) {
                return false;
            }
            throw AbstractC18392b0.m58981a(thM58550e);
        }
    }

    /* renamed from: B */
    Object mo11151B(Object obj, Continuation continuation);

    /* renamed from: C */
    boolean mo58381C();

    /* renamed from: d */
    void mo11153d(Function1 function1);

    /* renamed from: f */
    Object mo58426f(Object obj);

    boolean offer(Object obj);

    /* renamed from: z */
    boolean mo11154z(Throwable th2);
}
