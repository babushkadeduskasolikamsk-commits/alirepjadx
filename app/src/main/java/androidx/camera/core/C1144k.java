package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.SurfaceRequest;

/* renamed from: androidx.camera.core.k */
/* loaded from: classes3.dex */
public final class C1144k extends SurfaceRequest.AbstractC0953f {

    /* renamed from: a */
    public final Rect f3986a;

    /* renamed from: b */
    public final int f3987b;

    /* renamed from: c */
    public final int f3988c;

    /* renamed from: d */
    public final boolean f3989d;

    /* renamed from: e */
    public final Matrix f3990e;

    /* renamed from: f */
    public final boolean f3991f;

    public C1144k(Rect rect, int i11, int i12, boolean z11, Matrix matrix, boolean z12) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f3986a = rect;
        this.f3987b = i11;
        this.f3988c = i12;
        this.f3989d = z11;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.f3990e = matrix;
        this.f3991f = z12;
    }

    @Override // androidx.camera.core.SurfaceRequest.AbstractC0953f
    /* renamed from: a */
    public Rect mo3726a() {
        return this.f3986a;
    }

    @Override // androidx.camera.core.SurfaceRequest.AbstractC0953f
    /* renamed from: b */
    public int mo3727b() {
        return this.f3987b;
    }

    @Override // androidx.camera.core.SurfaceRequest.AbstractC0953f
    /* renamed from: c */
    public Matrix mo3728c() {
        return this.f3990e;
    }

    @Override // androidx.camera.core.SurfaceRequest.AbstractC0953f
    /* renamed from: d */
    public int mo3729d() {
        return this.f3988c;
    }

    @Override // androidx.camera.core.SurfaceRequest.AbstractC0953f
    /* renamed from: e */
    public boolean mo3730e() {
        return this.f3989d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SurfaceRequest.AbstractC0953f) {
            SurfaceRequest.AbstractC0953f abstractC0953f = (SurfaceRequest.AbstractC0953f) obj;
            if (this.f3986a.equals(abstractC0953f.mo3726a()) && this.f3987b == abstractC0953f.mo3727b() && this.f3988c == abstractC0953f.mo3729d() && this.f3989d == abstractC0953f.mo3730e() && this.f3990e.equals(abstractC0953f.mo3728c()) && this.f3991f == abstractC0953f.mo3731f()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.SurfaceRequest.AbstractC0953f
    /* renamed from: f */
    public boolean mo3731f() {
        return this.f3991f;
    }

    public int hashCode() {
        return ((((((((((this.f3986a.hashCode() ^ 1000003) * 1000003) ^ this.f3987b) * 1000003) ^ this.f3988c) * 1000003) ^ (this.f3989d ? 1231 : 1237)) * 1000003) ^ this.f3990e.hashCode()) * 1000003) ^ (this.f3991f ? 1231 : 1237);
    }

    public String toString() {
        return "TransformationInfo{getCropRect=" + this.f3986a + ", getRotationDegrees=" + this.f3987b + ", getTargetRotation=" + this.f3988c + ", hasCameraTransform=" + this.f3989d + ", getSensorToBufferTransform=" + this.f3990e + ", isMirroring=" + this.f3991f + "}";
    }
}
