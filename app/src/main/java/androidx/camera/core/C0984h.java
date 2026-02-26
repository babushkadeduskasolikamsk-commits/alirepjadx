package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.impl.CameraInternal;

/* renamed from: androidx.camera.core.h */
/* loaded from: classes3.dex */
public final class C0984h extends SurfaceOutput.AbstractC0947a {

    /* renamed from: a */
    public final Size f3514a;

    /* renamed from: b */
    public final Rect f3515b;

    /* renamed from: c */
    public final CameraInternal f3516c;

    /* renamed from: d */
    public final int f3517d;

    /* renamed from: e */
    public final boolean f3518e;

    public C0984h(Size size, Rect rect, CameraInternal cameraInternal, int i11, boolean z11) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.f3514a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.f3515b = rect;
        this.f3516c = cameraInternal;
        this.f3517d = i11;
        this.f3518e = z11;
    }

    @Override // androidx.camera.core.SurfaceOutput.AbstractC0947a
    /* renamed from: a */
    public CameraInternal mo3688a() {
        return this.f3516c;
    }

    @Override // androidx.camera.core.SurfaceOutput.AbstractC0947a
    /* renamed from: b */
    public Rect mo3689b() {
        return this.f3515b;
    }

    @Override // androidx.camera.core.SurfaceOutput.AbstractC0947a
    /* renamed from: c */
    public Size mo3690c() {
        return this.f3514a;
    }

    @Override // androidx.camera.core.SurfaceOutput.AbstractC0947a
    /* renamed from: d */
    public boolean mo3691d() {
        return this.f3518e;
    }

    @Override // androidx.camera.core.SurfaceOutput.AbstractC0947a
    /* renamed from: e */
    public int mo3692e() {
        return this.f3517d;
    }

    public boolean equals(Object obj) {
        CameraInternal cameraInternal;
        if (obj == this) {
            return true;
        }
        if (obj instanceof SurfaceOutput.AbstractC0947a) {
            SurfaceOutput.AbstractC0947a abstractC0947a = (SurfaceOutput.AbstractC0947a) obj;
            if (this.f3514a.equals(abstractC0947a.mo3690c()) && this.f3515b.equals(abstractC0947a.mo3689b()) && ((cameraInternal = this.f3516c) != null ? cameraInternal.equals(abstractC0947a.mo3688a()) : abstractC0947a.mo3688a() == null) && this.f3517d == abstractC0947a.mo3692e() && this.f3518e == abstractC0947a.mo3691d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f3514a.hashCode() ^ 1000003) * 1000003) ^ this.f3515b.hashCode()) * 1000003;
        CameraInternal cameraInternal = this.f3516c;
        return ((((iHashCode ^ (cameraInternal == null ? 0 : cameraInternal.hashCode())) * 1000003) ^ this.f3517d) * 1000003) ^ (this.f3518e ? 1231 : 1237);
    }

    public String toString() {
        return "CameraInputInfo{inputSize=" + this.f3514a + ", inputCropRect=" + this.f3515b + ", cameraInternal=" + this.f3516c + ", rotationDegrees=" + this.f3517d + ", mirroring=" + this.f3518e + "}";
    }
}
