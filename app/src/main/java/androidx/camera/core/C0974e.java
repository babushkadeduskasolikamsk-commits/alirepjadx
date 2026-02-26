package androidx.camera.core;

import androidx.camera.core.CameraState;

/* renamed from: androidx.camera.core.e */
/* loaded from: classes3.dex */
public final class C0974e extends CameraState {

    /* renamed from: a */
    public final CameraState.Type f3478a;

    /* renamed from: b */
    public final CameraState.AbstractC0930a f3479b;

    public C0974e(CameraState.Type type, CameraState.AbstractC0930a abstractC0930a) {
        if (type == null) {
            throw new NullPointerException("Null type");
        }
        this.f3478a = type;
        this.f3479b = abstractC0930a;
    }

    @Override // androidx.camera.core.CameraState
    /* renamed from: c */
    public CameraState.AbstractC0930a mo3497c() {
        return this.f3479b;
    }

    @Override // androidx.camera.core.CameraState
    /* renamed from: d */
    public CameraState.Type mo3498d() {
        return this.f3478a;
    }

    public boolean equals(Object obj) {
        CameraState.AbstractC0930a abstractC0930a;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CameraState) {
            CameraState cameraState = (CameraState) obj;
            if (this.f3478a.equals(cameraState.mo3498d()) && ((abstractC0930a = this.f3479b) != null ? abstractC0930a.equals(cameraState.mo3497c()) : cameraState.mo3497c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f3478a.hashCode() ^ 1000003) * 1000003;
        CameraState.AbstractC0930a abstractC0930a = this.f3479b;
        return iHashCode ^ (abstractC0930a == null ? 0 : abstractC0930a.hashCode());
    }

    public String toString() {
        return "CameraState{type=" + this.f3478a + ", error=" + this.f3479b + "}";
    }
}
