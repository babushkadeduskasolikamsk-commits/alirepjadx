package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18454o2;

/* renamed from: kotlinx.coroutines.internal.k0 */
/* loaded from: classes3.dex */
public final class C18410k0 implements InterfaceC18454o2 {

    /* renamed from: a */
    public final Object f53624a;

    /* renamed from: b */
    public final ThreadLocal f53625b;

    /* renamed from: c */
    public final CoroutineContext.Key f53626c;

    public C18410k0(Object obj, ThreadLocal threadLocal) {
        this.f53624a = obj;
        this.f53625b = threadLocal;
        this.f53626c = new C18412l0(threadLocal);
    }

    @Override // kotlinx.coroutines.InterfaceC18454o2
    /* renamed from: E */
    public void mo59052E(CoroutineContext coroutineContext, Object obj) {
        this.f53625b.set(obj);
    }

    @Override // kotlinx.coroutines.InterfaceC18454o2
    /* renamed from: c0 */
    public Object mo59053c0(CoroutineContext coroutineContext) {
        Object obj = this.f53625b.get();
        this.f53625b.set(this.f53624a);
        return obj;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return InterfaceC18454o2.a.m59192a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        if (!Intrinsics.areEqual(getKey(), key)) {
            return null;
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.Key getKey() {
        return this.f53626c;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return Intrinsics.areEqual(getKey(), key) ? EmptyCoroutineContext.INSTANCE : this;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return InterfaceC18454o2.a.m59193b(this, coroutineContext);
    }

    public String toString() {
        return "ThreadLocal(value=" + this.f53624a + ", threadLocal = " + this.f53625b + ')';
    }
}
