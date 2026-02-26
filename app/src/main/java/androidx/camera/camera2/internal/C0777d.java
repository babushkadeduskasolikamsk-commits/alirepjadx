package androidx.camera.camera2.internal;

import android.util.Size;
import androidx.camera.camera2.internal.Camera2CameraImpl;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.SessionConfig;
import java.util.List;

/* renamed from: androidx.camera.camera2.internal.d */
/* loaded from: classes3.dex */
public final class C0777d extends Camera2CameraImpl.AbstractC0701j {

    /* renamed from: a */
    public final String f2828a;

    /* renamed from: b */
    public final Class f2829b;

    /* renamed from: c */
    public final SessionConfig f2830c;

    /* renamed from: d */
    public final InterfaceC1010a3 f2831d;

    /* renamed from: e */
    public final Size f2832e;

    /* renamed from: f */
    public final AbstractC1070p2 f2833f;

    /* renamed from: g */
    public final List f2834g;

    public C0777d(String str, Class cls, SessionConfig sessionConfig, InterfaceC1010a3 interfaceC1010a3, Size size, AbstractC1070p2 abstractC1070p2, List list) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.f2828a = str;
        if (cls == null) {
            throw new NullPointerException("Null useCaseType");
        }
        this.f2829b = cls;
        if (sessionConfig == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.f2830c = sessionConfig;
        if (interfaceC1010a3 == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.f2831d = interfaceC1010a3;
        this.f2832e = size;
        this.f2833f = abstractC1070p2;
        this.f2834g = list;
    }

    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.AbstractC0701j
    /* renamed from: c */
    public List mo2691c() {
        return this.f2834g;
    }

    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.AbstractC0701j
    /* renamed from: d */
    public SessionConfig mo2692d() {
        return this.f2830c;
    }

    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.AbstractC0701j
    /* renamed from: e */
    public AbstractC1070p2 mo2693e() {
        return this.f2833f;
    }

    public boolean equals(Object obj) {
        Size size;
        AbstractC1070p2 abstractC1070p2;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Camera2CameraImpl.AbstractC0701j) {
            Camera2CameraImpl.AbstractC0701j abstractC0701j = (Camera2CameraImpl.AbstractC0701j) obj;
            if (this.f2828a.equals(abstractC0701j.mo2696h()) && this.f2829b.equals(abstractC0701j.mo2697i()) && this.f2830c.equals(abstractC0701j.mo2692d()) && this.f2831d.equals(abstractC0701j.mo2695g()) && ((size = this.f2832e) != null ? size.equals(abstractC0701j.mo2694f()) : abstractC0701j.mo2694f() == null) && ((abstractC1070p2 = this.f2833f) != null ? abstractC1070p2.equals(abstractC0701j.mo2693e()) : abstractC0701j.mo2693e() == null) && ((list = this.f2834g) != null ? list.equals(abstractC0701j.mo2691c()) : abstractC0701j.mo2691c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.AbstractC0701j
    /* renamed from: f */
    public Size mo2694f() {
        return this.f2832e;
    }

    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.AbstractC0701j
    /* renamed from: g */
    public InterfaceC1010a3 mo2695g() {
        return this.f2831d;
    }

    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.AbstractC0701j
    /* renamed from: h */
    public String mo2696h() {
        return this.f2828a;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f2828a.hashCode() ^ 1000003) * 1000003) ^ this.f2829b.hashCode()) * 1000003) ^ this.f2830c.hashCode()) * 1000003) ^ this.f2831d.hashCode()) * 1000003;
        Size size = this.f2832e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        AbstractC1070p2 abstractC1070p2 = this.f2833f;
        int iHashCode3 = (iHashCode2 ^ (abstractC1070p2 == null ? 0 : abstractC1070p2.hashCode())) * 1000003;
        List list = this.f2834g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.AbstractC0701j
    /* renamed from: i */
    public Class mo2697i() {
        return this.f2829b;
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.f2828a + ", useCaseType=" + this.f2829b + ", sessionConfig=" + this.f2830c + ", useCaseConfig=" + this.f2831d + ", surfaceResolution=" + this.f2832e + ", streamSpec=" + this.f2833f + ", captureTypes=" + this.f2834g + "}";
    }
}
