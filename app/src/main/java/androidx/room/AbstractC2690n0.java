package androidx.room;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3286e;

/* renamed from: androidx.room.n0 */
/* loaded from: classes3.dex */
public abstract class AbstractC2690n0 {
    /* renamed from: b */
    public static final Object m12909b(InterfaceC2695q interfaceC2695q, String str, Continuation continuation) {
        Object objMo12797d = interfaceC2695q.mo12797d(str, new Function1() { // from class: androidx.room.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AbstractC2690n0.m12910c((InterfaceC3286e) obj));
            }
        }, continuation);
        return objMo12797d == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo12797d : Unit.INSTANCE;
    }

    /* renamed from: c */
    public static final boolean m12910c(InterfaceC3286e it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo12806X1();
    }
}
