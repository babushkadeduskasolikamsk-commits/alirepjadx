package p592rx;

import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: rx.h */
/* loaded from: classes.dex */
public final class C21317h {

    /* renamed from: a */
    public final C21313d f63270a;

    /* renamed from: b */
    public final long f63271b;

    public C21317h(C21313d atomTypeId, long j11) {
        Intrinsics.checkNotNullParameter(atomTypeId, "atomTypeId");
        this.f63270a = atomTypeId;
        this.f63271b = j11;
    }

    /* renamed from: a */
    public final long m68544a() {
        return this.f63271b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21317h)) {
            return false;
        }
        C21317h c21317h = (C21317h) obj;
        return Intrinsics.areEqual(this.f63270a, c21317h.f63270a) && this.f63271b == c21317h.f63271b;
    }

    public int hashCode() {
        return (this.f63270a.hashCode() * 31) + AbstractC0051k.m126a(this.f63271b);
    }

    public String toString() {
        return "StateFunctionId(atomTypeId=" + this.f63270a + ", id=" + this.f63271b + ")";
    }
}
