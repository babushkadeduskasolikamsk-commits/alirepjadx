package androidx.camera.lifecycle;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.lifecycle.LifecycleCameraRepository;
import androidx.view.InterfaceC2178v;

/* renamed from: androidx.camera.lifecycle.a */
/* loaded from: classes3.dex */
public final class C1224a extends LifecycleCameraRepository.AbstractC1222a {

    /* renamed from: a */
    public final InterfaceC2178v f4189a;

    /* renamed from: b */
    public final CameraUseCaseAdapter.AbstractC1138a f4190b;

    public C1224a(InterfaceC2178v interfaceC2178v, CameraUseCaseAdapter.AbstractC1138a abstractC1138a) {
        if (interfaceC2178v == null) {
            throw new NullPointerException("Null lifecycleOwner");
        }
        this.f4189a = interfaceC2178v;
        if (abstractC1138a == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.f4190b = abstractC1138a;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.AbstractC1222a
    /* renamed from: b */
    public CameraUseCaseAdapter.AbstractC1138a mo4781b() {
        return this.f4190b;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.AbstractC1222a
    /* renamed from: c */
    public InterfaceC2178v mo4782c() {
        return this.f4189a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LifecycleCameraRepository.AbstractC1222a) {
            LifecycleCameraRepository.AbstractC1222a abstractC1222a = (LifecycleCameraRepository.AbstractC1222a) obj;
            if (this.f4189a.equals(abstractC1222a.mo4782c()) && this.f4190b.equals(abstractC1222a.mo4781b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f4189a.hashCode() ^ 1000003) * 1000003) ^ this.f4190b.hashCode();
    }

    public String toString() {
        return "Key{lifecycleOwner=" + this.f4189a + ", cameraId=" + this.f4190b + "}";
    }
}
