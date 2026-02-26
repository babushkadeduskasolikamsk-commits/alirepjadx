package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.SurfaceRequest;

/* renamed from: androidx.camera.core.j */
/* loaded from: classes3.dex */
public final class C1141j extends SurfaceRequest.Result {

    /* renamed from: a */
    public final int f3980a;

    /* renamed from: b */
    public final Surface f3981b;

    public C1141j(int i11, Surface surface) {
        this.f3980a = i11;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f3981b = surface;
    }

    @Override // androidx.camera.core.SurfaceRequest.Result
    /* renamed from: a */
    public int mo3718a() {
        return this.f3980a;
    }

    @Override // androidx.camera.core.SurfaceRequest.Result
    /* renamed from: b */
    public Surface mo3719b() {
        return this.f3981b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SurfaceRequest.Result) {
            SurfaceRequest.Result result = (SurfaceRequest.Result) obj;
            if (this.f3980a == result.mo3718a() && this.f3981b.equals(result.mo3719b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3980a ^ 1000003) * 1000003) ^ this.f3981b.hashCode();
    }

    public String toString() {
        return "Result{resultCode=" + this.f3980a + ", surface=" + this.f3981b + "}";
    }
}
