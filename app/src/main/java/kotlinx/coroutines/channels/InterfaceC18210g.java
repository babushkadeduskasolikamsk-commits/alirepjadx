package kotlinx.coroutines.channels;

import kotlinx.coroutines.channels.InterfaceC18221r;
import kotlinx.coroutines.internal.AbstractC18396d0;

/* renamed from: kotlinx.coroutines.channels.g */
/* loaded from: classes3.dex */
public interface InterfaceC18210g extends InterfaceC18221r, ReceiveChannel {

    /* renamed from: n0 */
    public static final b f53361n0 = b.f53362a;

    /* renamed from: kotlinx.coroutines.channels.g$a */
    /* loaded from: classes6.dex */
    public static final class a {
        /* renamed from: a */
        public static boolean m58540a(InterfaceC18210g interfaceC18210g, Object obj) {
            return InterfaceC18221r.a.m58604b(interfaceC18210g, obj);
        }
    }

    /* renamed from: kotlinx.coroutines.channels.g$b */
    public static final class b {

        /* renamed from: a */
        public static final /* synthetic */ b f53362a = new b();

        /* renamed from: b */
        public static final int f53363b = AbstractC18396d0.m58999b("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 2147483646);

        /* renamed from: a */
        public final int m58541a() {
            return f53363b;
        }
    }
}
