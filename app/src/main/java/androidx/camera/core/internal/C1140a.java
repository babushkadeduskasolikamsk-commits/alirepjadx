package androidx.camera.core.internal;

import androidx.camera.core.impl.AbstractC1021d1;
import androidx.camera.core.internal.CameraUseCaseAdapter;

/* renamed from: androidx.camera.core.internal.a */
/* loaded from: classes3.dex */
public final class C1140a extends CameraUseCaseAdapter.AbstractC1138a {

    /* renamed from: a */
    public final String f3973a;

    /* renamed from: b */
    public final AbstractC1021d1 f3974b;

    public C1140a(String str, AbstractC1021d1 abstractC1021d1) {
        if (str == null) {
            throw new NullPointerException("Null cameraIdString");
        }
        this.f3973a = str;
        if (abstractC1021d1 == null) {
            throw new NullPointerException("Null cameraConfigId");
        }
        this.f3974b = abstractC1021d1;
    }

    @Override // androidx.camera.core.internal.CameraUseCaseAdapter.AbstractC1138a
    /* renamed from: b */
    public AbstractC1021d1 mo4544b() {
        return this.f3974b;
    }

    @Override // androidx.camera.core.internal.CameraUseCaseAdapter.AbstractC1138a
    /* renamed from: c */
    public String mo4545c() {
        return this.f3973a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CameraUseCaseAdapter.AbstractC1138a) {
            CameraUseCaseAdapter.AbstractC1138a abstractC1138a = (CameraUseCaseAdapter.AbstractC1138a) obj;
            if (this.f3973a.equals(abstractC1138a.mo4545c()) && this.f3974b.equals(abstractC1138a.mo4544b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3973a.hashCode() ^ 1000003) * 1000003) ^ this.f3974b.hashCode();
    }

    public String toString() {
        return "CameraId{cameraIdString=" + this.f3973a + ", cameraConfigId=" + this.f3974b + "}";
    }
}
