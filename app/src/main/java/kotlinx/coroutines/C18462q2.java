package kotlinx.coroutines;

import kotlinx.coroutines.internal.AbstractC18414m0;
import kotlinx.coroutines.internal.C18394c0;

/* renamed from: kotlinx.coroutines.q2 */
/* loaded from: classes3.dex */
public final class C18462q2 {

    /* renamed from: a */
    public static final C18462q2 f53679a = new C18462q2();

    /* renamed from: b */
    public static final ThreadLocal f53680b = AbstractC18414m0.m59056a(new C18394c0("ThreadLocalEventLoop"));

    /* renamed from: a */
    public final AbstractC18235f1 m59207a() {
        return (AbstractC18235f1) f53680b.get();
    }

    /* renamed from: b */
    public final AbstractC18235f1 m59208b() {
        ThreadLocal threadLocal = f53680b;
        AbstractC18235f1 abstractC18235f1 = (AbstractC18235f1) threadLocal.get();
        if (abstractC18235f1 != null) {
            return abstractC18235f1;
        }
        AbstractC18235f1 abstractC18235f1M58956a = AbstractC18386i1.m58956a();
        threadLocal.set(abstractC18235f1M58956a);
        return abstractC18235f1M58956a;
    }

    /* renamed from: c */
    public final void m59209c() {
        f53680b.set(null);
    }

    /* renamed from: d */
    public final void m59210d(AbstractC18235f1 abstractC18235f1) {
        f53680b.set(abstractC18235f1);
    }
}
