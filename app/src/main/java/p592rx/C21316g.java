package p592rx;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: rx.g */
/* loaded from: classes.dex */
public final class C21316g {

    /* renamed from: a */
    public final C21313d f63268a;

    /* renamed from: b */
    public final int f63269b;

    public C21316g(C21313d atomTypeId, int i11) {
        Intrinsics.checkNotNullParameter(atomTypeId, "atomTypeId");
        this.f63268a = atomTypeId;
        this.f63269b = i11;
    }

    /* renamed from: a */
    public final C21313d m68541a() {
        return this.f63268a;
    }

    /* renamed from: b */
    public final int m68542b() {
        return this.f63269b;
    }

    /* renamed from: c */
    public final String m68543c() {
        String strM68527a = AbstractC21312c.f63253c.m68527a(this);
        return strM68527a == null ? String.valueOf(this.f63269b) : strM68527a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21316g)) {
            return false;
        }
        C21316g c21316g = (C21316g) obj;
        return Intrinsics.areEqual(this.f63268a, c21316g.f63268a) && this.f63269b == c21316g.f63269b;
    }

    public int hashCode() {
        return (this.f63268a.hashCode() * 31) + this.f63269b;
    }

    public String toString() {
        return "AttributeId(atomTypeId=" + this.f63268a + ", id=" + this.f63269b + ")";
    }
}
