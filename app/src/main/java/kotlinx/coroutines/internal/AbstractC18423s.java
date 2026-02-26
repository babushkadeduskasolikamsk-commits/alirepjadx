package kotlinx.coroutines.internal;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlinx.coroutines.AbstractC18199c2;

/* renamed from: kotlinx.coroutines.internal.s */
/* loaded from: classes3.dex */
public abstract class AbstractC18423s {
    /* renamed from: a */
    public static final AbstractC18424t m59097a(Throwable th2, String str) throws Throwable {
        if (th2 != null) {
            throw th2;
        }
        m59100d();
        throw new KotlinNothingValueException();
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC18424t m59098b(Throwable th2, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            th2 = null;
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return m59097a(th2, str);
    }

    /* renamed from: c */
    public static final boolean m59099c(AbstractC18199c2 abstractC18199c2) {
        return abstractC18199c2.mo57683w0() instanceof AbstractC18424t;
    }

    /* renamed from: d */
    public static final Void m59100d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    /* renamed from: e */
    public static final AbstractC18199c2 m59101e(InterfaceC18421q interfaceC18421q, List list) {
        try {
            return interfaceC18421q.mo57670b(list);
        } catch (Throwable th2) {
            return m59097a(th2, interfaceC18421q.mo57669a());
        }
    }
}
