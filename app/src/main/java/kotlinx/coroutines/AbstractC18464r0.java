package kotlinx.coroutines;

import kotlinx.coroutines.internal.AbstractC18396d0;
import kotlinx.coroutines.internal.AbstractC18423s;

/* renamed from: kotlinx.coroutines.r0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18464r0 {

    /* renamed from: a */
    public static final boolean f53682a = AbstractC18396d0.m59003f("kotlinx.coroutines.main.delay", false);

    /* renamed from: b */
    public static final InterfaceC18507u0 f53683b = m59214b();

    /* renamed from: a */
    public static final InterfaceC18507u0 m59213a() {
        return f53683b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static final InterfaceC18507u0 m59214b() {
        if (!f53682a) {
            return RunnableC18460q0.f53676h;
        }
        AbstractC18199c2 abstractC18199c2M59438c = C18527z0.m59438c();
        return (AbstractC18423s.m59099c(abstractC18199c2M59438c) || !(abstractC18199c2M59438c instanceof InterfaceC18507u0)) ? RunnableC18460q0.f53676h : (InterfaceC18507u0) abstractC18199c2M59438c;
    }
}
