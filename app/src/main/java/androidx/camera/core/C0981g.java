package androidx.camera.core;

import android.graphics.Matrix;
import androidx.camera.core.impl.C1082s2;

/* renamed from: androidx.camera.core.g */
/* loaded from: classes3.dex */
public final class C0981g extends AbstractC0959a1 {

    /* renamed from: a */
    public final C1082s2 f3499a;

    /* renamed from: b */
    public final long f3500b;

    /* renamed from: c */
    public final int f3501c;

    /* renamed from: d */
    public final Matrix f3502d;

    public C0981g(C1082s2 c1082s2, long j11, int i11, Matrix matrix) {
        if (c1082s2 == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.f3499a = c1082s2;
        this.f3500b = j11;
        this.f3501c = i11;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.f3502d = matrix;
    }

    @Override // androidx.camera.core.AbstractC0959a1, androidx.camera.core.InterfaceC1182s0
    /* renamed from: b */
    public C1082s2 mo3792b() {
        return this.f3499a;
    }

    @Override // androidx.camera.core.AbstractC0959a1, androidx.camera.core.InterfaceC1182s0
    /* renamed from: c */
    public int mo3793c() {
        return this.f3501c;
    }

    @Override // androidx.camera.core.AbstractC0959a1
    /* renamed from: e */
    public Matrix mo3794e() {
        return this.f3502d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0959a1) {
            AbstractC0959a1 abstractC0959a1 = (AbstractC0959a1) obj;
            if (this.f3499a.equals(abstractC0959a1.mo3792b()) && this.f3500b == abstractC0959a1.getTimestamp() && this.f3501c == abstractC0959a1.mo3793c() && this.f3502d.equals(abstractC0959a1.mo3794e())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.AbstractC0959a1, androidx.camera.core.InterfaceC1182s0
    public long getTimestamp() {
        return this.f3500b;
    }

    public int hashCode() {
        int iHashCode = (this.f3499a.hashCode() ^ 1000003) * 1000003;
        long j11 = this.f3500b;
        return ((((iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f3501c) * 1000003) ^ this.f3502d.hashCode();
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f3499a + ", timestamp=" + this.f3500b + ", rotationDegrees=" + this.f3501c + ", sensorToBufferTransformMatrix=" + this.f3502d + "}";
    }
}
