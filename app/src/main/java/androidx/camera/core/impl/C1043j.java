package androidx.camera.core.impl;

import androidx.camera.core.impl.AbstractC1066o2;

/* renamed from: androidx.camera.core.impl.j */
/* loaded from: classes3.dex */
public final class C1043j extends AbstractC1066o2.a {

    /* renamed from: a */
    public final Throwable f3732a;

    public C1043j(Throwable th2) {
        if (th2 == null) {
            throw new NullPointerException("Null error");
        }
        this.f3732a = th2;
    }

    @Override // androidx.camera.core.impl.AbstractC1066o2.a
    /* renamed from: a */
    public Throwable mo4139a() {
        return this.f3732a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1066o2.a) {
            return this.f3732a.equals(((AbstractC1066o2.a) obj).mo4139a());
        }
        return false;
    }

    public int hashCode() {
        return this.f3732a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.f3732a + "}";
    }
}
