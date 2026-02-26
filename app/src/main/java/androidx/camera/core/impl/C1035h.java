package androidx.camera.core.impl;

/* renamed from: androidx.camera.core.impl.h */
/* loaded from: classes3.dex */
public final class C1035h extends AbstractC1021d1 {

    /* renamed from: a */
    public final Object f3706a;

    public C1035h(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null value");
        }
        this.f3706a = obj;
    }

    @Override // androidx.camera.core.impl.AbstractC1021d1
    /* renamed from: b */
    public Object mo4063b() {
        return this.f3706a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1021d1) {
            return this.f3706a.equals(((AbstractC1021d1) obj).mo4063b());
        }
        return false;
    }

    public int hashCode() {
        return this.f3706a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Identifier{value=" + this.f3706a + "}";
    }
}
