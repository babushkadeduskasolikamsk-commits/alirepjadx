package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* renamed from: kotlinx.coroutines.flow.internal.f */
/* loaded from: classes3.dex */
public final class C18324f implements CoroutineContext {

    /* renamed from: a */
    public final /* synthetic */ CoroutineContext f53555a;

    /* renamed from: b */
    public final Throwable f53556b;

    public C18324f(Throwable th2, CoroutineContext coroutineContext) {
        this.f53555a = coroutineContext;
        this.f53556b = th2;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return this.f53555a.fold(obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return this.f53555a.get(key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return this.f53555a.minusKey(key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return this.f53555a.plus(coroutineContext);
    }
}
