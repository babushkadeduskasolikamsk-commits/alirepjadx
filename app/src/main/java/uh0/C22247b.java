package uh0;

import ia0.InterfaceC15348a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: uh0.b */
/* loaded from: classes6.dex */
public final class C22247b implements InterfaceC15348a {

    /* renamed from: a */
    public final Object f65967a;

    public C22247b(Object obj) {
        this.f65967a = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C22247b) && Intrinsics.areEqual(this.f65967a, ((C22247b) obj).f65967a);
    }

    @Override // ia0.InterfaceC15348a
    public Object get() {
        return this.f65967a;
    }

    public int hashCode() {
        Object obj = this.f65967a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "SimpleProvider(value=" + this.f65967a + ')';
    }
}
