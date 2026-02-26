package androidx.view;

import androidx.view.Lifecycle;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.C18527z0;

/* loaded from: classes.dex */
public abstract class PausingDispatcherKt {
    /* renamed from: a */
    public static final Object m10292a(Lifecycle lifecycle, Function2 function2, Continuation continuation) {
        return m10295d(lifecycle, Lifecycle.State.CREATED, function2, continuation);
    }

    /* renamed from: b */
    public static final Object m10293b(Lifecycle lifecycle, Function2 function2, Continuation continuation) {
        return m10295d(lifecycle, Lifecycle.State.RESUMED, function2, continuation);
    }

    /* renamed from: c */
    public static final Object m10294c(Lifecycle lifecycle, Function2 function2, Continuation continuation) {
        return m10295d(lifecycle, Lifecycle.State.STARTED, function2, continuation);
    }

    /* renamed from: d */
    public static final Object m10295d(Lifecycle lifecycle, Lifecycle.State state, Function2 function2, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59438c().mo57683w0(), new PausingDispatcherKt$whenStateAtLeast$2(lifecycle, state, function2, null), continuation);
    }
}
