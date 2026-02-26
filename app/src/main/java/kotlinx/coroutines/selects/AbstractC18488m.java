package kotlinx.coroutines.selects;

import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.InterfaceC18443m;

/* renamed from: kotlinx.coroutines.selects.m */
/* loaded from: classes6.dex */
public abstract class AbstractC18488m {
    /* renamed from: c */
    public static final void m59319c(InterfaceC18443m interfaceC18443m, Object obj) {
        AbstractC18385i0 abstractC18385i0 = (AbstractC18385i0) interfaceC18443m.getContext().get(AbstractC18385i0.f53588a);
        if (abstractC18385i0 != null) {
            interfaceC18443m.mo59135x(abstractC18385i0, obj);
        } else {
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(obj));
        }
    }

    /* renamed from: d */
    public static final void m59320d(InterfaceC18443m interfaceC18443m, Throwable th2) {
        AbstractC18385i0 abstractC18385i0 = (AbstractC18385i0) interfaceC18443m.getContext().get(AbstractC18385i0.f53588a);
        if (abstractC18385i0 != null) {
            interfaceC18443m.mo59131o(abstractC18385i0, th2);
        } else {
            Result.Companion companion = Result.INSTANCE;
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(th2)));
        }
    }
}
