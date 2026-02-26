package androidx.camera.core;

import androidx.camera.core.CameraState;

/* renamed from: androidx.camera.core.f */
/* loaded from: classes3.dex */
public final class C0978f extends CameraState.AbstractC0930a {

    /* renamed from: a */
    public final int f3483a;

    /* renamed from: b */
    public final Throwable f3484b;

    public C0978f(int i11, Throwable th2) {
        this.f3483a = i11;
        this.f3484b = th2;
    }

    @Override // androidx.camera.core.CameraState.AbstractC0930a
    /* renamed from: c */
    public Throwable mo3501c() {
        return this.f3484b;
    }

    @Override // androidx.camera.core.CameraState.AbstractC0930a
    /* renamed from: d */
    public int mo3502d() {
        return this.f3483a;
    }

    public boolean equals(Object obj) {
        Throwable th2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CameraState.AbstractC0930a) {
            CameraState.AbstractC0930a abstractC0930a = (CameraState.AbstractC0930a) obj;
            if (this.f3483a == abstractC0930a.mo3502d() && ((th2 = this.f3484b) != null ? th2.equals(abstractC0930a.mo3501c()) : abstractC0930a.mo3501c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i11 = (this.f3483a ^ 1000003) * 1000003;
        Throwable th2 = this.f3484b;
        return i11 ^ (th2 == null ? 0 : th2.hashCode());
    }

    public String toString() {
        return "StateError{code=" + this.f3483a + ", cause=" + this.f3484b + "}";
    }
}
