package androidx.view;

import androidx.view.Lifecycle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractC18452o0;

/* loaded from: classes.dex */
public abstract class RepeatOnLifecycleKt {
    /* renamed from: a */
    public static final Object m10297a(Lifecycle lifecycle, Lifecycle.State state, Function2 function2, Continuation continuation) {
        if (state == Lifecycle.State.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if (lifecycle.mo10258b() == Lifecycle.State.DESTROYED) {
            return Unit.INSTANCE;
        }
        Object objM59185f = AbstractC18452o0.m59185f(new RepeatOnLifecycleKt$repeatOnLifecycle$3(lifecycle, state, function2, null), continuation);
        return objM59185f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59185f : Unit.INSTANCE;
    }

    /* renamed from: b */
    public static final Object m10298b(InterfaceC2178v interfaceC2178v, Lifecycle.State state, Function2 function2, Continuation continuation) {
        Object objM10297a = m10297a(interfaceC2178v.mo1133U1(), state, function2, continuation);
        return objM10297a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM10297a : Unit.INSTANCE;
    }
}
