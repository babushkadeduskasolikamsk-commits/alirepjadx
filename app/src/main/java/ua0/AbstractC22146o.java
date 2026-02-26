package ua0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ua0.o */
/* loaded from: classes3.dex */
public abstract class AbstractC22146o {

    /* renamed from: a */
    public static final boolean f65763a;

    static {
        boolean z11;
        try {
            Class.forName("java.lang.ClassValue");
            z11 = true;
        } catch (Throwable unused) {
            z11 = false;
        }
        f65763a = z11;
    }

    /* renamed from: a */
    public static final InterfaceC22164r2 m70602a(Function1 factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return f65763a ? new C22165s(factory) : new C22185x(factory);
    }

    /* renamed from: b */
    public static final InterfaceC22191y1 m70603b(Function2 factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return f65763a ? new C22169t(factory) : new C22189y(factory);
    }
}
