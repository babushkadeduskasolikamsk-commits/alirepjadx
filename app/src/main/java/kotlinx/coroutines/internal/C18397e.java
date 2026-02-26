package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.InterfaceC18448n0;

/* renamed from: kotlinx.coroutines.internal.e */
/* loaded from: classes3.dex */
public final class C18397e implements InterfaceC18448n0 {

    /* renamed from: a */
    public final CoroutineContext f53601a;

    public C18397e(CoroutineContext coroutineContext) {
        this.f53601a = coroutineContext;
    }

    @Override // kotlinx.coroutines.InterfaceC18448n0
    /* renamed from: D0 */
    public CoroutineContext mo10269D0() {
        return this.f53601a;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + mo10269D0() + ')';
    }
}
