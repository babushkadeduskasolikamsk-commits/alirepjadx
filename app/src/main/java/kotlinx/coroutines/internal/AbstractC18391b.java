package kotlinx.coroutines.internal;

import kotlin.jvm.functions.Function2;

/* renamed from: kotlinx.coroutines.internal.b */
/* loaded from: classes3.dex */
public abstract class AbstractC18391b {

    /* renamed from: a */
    public static final C18394c0 f53594a = new C18394c0("CLOSED");

    /* renamed from: b */
    public static final AbstractC18393c m58979b(AbstractC18393c abstractC18393c) {
        while (true) {
            Object objM58989g = abstractC18393c.m58989g();
            if (objM58989g == f53594a) {
                return abstractC18393c;
            }
            AbstractC18393c abstractC18393c2 = (AbstractC18393c) objM58989g;
            if (abstractC18393c2 != null) {
                abstractC18393c = abstractC18393c2;
            } else if (abstractC18393c.m58993m()) {
                return abstractC18393c;
            }
        }
    }

    /* renamed from: c */
    public static final Object m58980c(AbstractC18430z abstractC18430z, long j11, Function2 function2) {
        while (true) {
            if (abstractC18430z.f53653c >= j11 && !abstractC18430z.mo58991k()) {
                return AbstractC18390a0.m58975a(abstractC18430z);
            }
            Object objM58989g = abstractC18430z.m58989g();
            if (objM58989g == f53594a) {
                return AbstractC18390a0.m58975a(f53594a);
            }
            AbstractC18430z abstractC18430z2 = (AbstractC18430z) ((AbstractC18393c) objM58989g);
            if (abstractC18430z2 == null) {
                abstractC18430z2 = (AbstractC18430z) function2.invoke(Long.valueOf(abstractC18430z.f53653c + 1), abstractC18430z);
                if (abstractC18430z.m58995o(abstractC18430z2)) {
                    if (abstractC18430z.mo58991k()) {
                        abstractC18430z.m58994n();
                    }
                }
            }
            abstractC18430z = abstractC18430z2;
        }
    }
}
