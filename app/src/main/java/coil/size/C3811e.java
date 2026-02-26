package coil.size;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: coil.size.e */
/* loaded from: classes3.dex */
public final class C3811e implements InterfaceC3814h {

    /* renamed from: a */
    public final C3813g f13094a;

    public C3811e(C3813g c3813g) {
        this.f13094a = c3813g;
    }

    @Override // coil.size.InterfaceC3814h
    /* renamed from: b */
    public Object mo16487b(Continuation continuation) {
        return this.f13094a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3811e) && Intrinsics.areEqual(this.f13094a, ((C3811e) obj).f13094a);
    }

    public int hashCode() {
        return this.f13094a.hashCode();
    }
}
