package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18454o2;

/* renamed from: kotlinx.coroutines.internal.p0 */
/* loaded from: classes3.dex */
public final class C18420p0 {

    /* renamed from: a */
    public final CoroutineContext f53641a;

    /* renamed from: b */
    public final Object[] f53642b;

    /* renamed from: c */
    public final InterfaceC18454o2[] f53643c;

    /* renamed from: d */
    public int f53644d;

    public C18420p0(CoroutineContext coroutineContext, int i11) {
        this.f53641a = coroutineContext;
        this.f53642b = new Object[i11];
        this.f53643c = new InterfaceC18454o2[i11];
    }

    /* renamed from: a */
    public final void m59094a(InterfaceC18454o2 interfaceC18454o2, Object obj) {
        Object[] objArr = this.f53642b;
        int i11 = this.f53644d;
        objArr[i11] = obj;
        InterfaceC18454o2[] interfaceC18454o2Arr = this.f53643c;
        this.f53644d = i11 + 1;
        Intrinsics.checkNotNull(interfaceC18454o2, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        interfaceC18454o2Arr[i11] = interfaceC18454o2;
    }

    /* renamed from: b */
    public final void m59095b(CoroutineContext coroutineContext) {
        int length = this.f53643c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i11 = length - 1;
            InterfaceC18454o2 interfaceC18454o2 = this.f53643c[length];
            Intrinsics.checkNotNull(interfaceC18454o2);
            interfaceC18454o2.mo59052E(coroutineContext, this.f53642b[length]);
            if (i11 < 0) {
                return;
            } else {
                length = i11;
            }
        }
    }
}
