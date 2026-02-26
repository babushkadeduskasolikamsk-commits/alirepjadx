package androidx.camera.core.impl;

import androidx.camera.core.impl.SurfaceConfig;

/* renamed from: androidx.camera.core.impl.l */
/* loaded from: classes3.dex */
public final class C1051l extends SurfaceConfig {

    /* renamed from: a */
    public final SurfaceConfig.ConfigType f3745a;

    /* renamed from: b */
    public final SurfaceConfig.ConfigSize f3746b;

    /* renamed from: c */
    public final long f3747c;

    public C1051l(SurfaceConfig.ConfigType configType, SurfaceConfig.ConfigSize configSize, long j11) {
        if (configType == null) {
            throw new NullPointerException("Null configType");
        }
        this.f3745a = configType;
        if (configSize == null) {
            throw new NullPointerException("Null configSize");
        }
        this.f3746b = configSize;
        this.f3747c = j11;
    }

    @Override // androidx.camera.core.impl.SurfaceConfig
    /* renamed from: c */
    public SurfaceConfig.ConfigSize mo4032c() {
        return this.f3746b;
    }

    @Override // androidx.camera.core.impl.SurfaceConfig
    /* renamed from: d */
    public SurfaceConfig.ConfigType mo4033d() {
        return this.f3745a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SurfaceConfig) {
            SurfaceConfig surfaceConfig = (SurfaceConfig) obj;
            if (this.f3745a.equals(surfaceConfig.mo4033d()) && this.f3746b.equals(surfaceConfig.mo4032c()) && this.f3747c == surfaceConfig.mo4034f()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.SurfaceConfig
    /* renamed from: f */
    public long mo4034f() {
        return this.f3747c;
    }

    public int hashCode() {
        int iHashCode = (((this.f3745a.hashCode() ^ 1000003) * 1000003) ^ this.f3746b.hashCode()) * 1000003;
        long j11 = this.f3747c;
        return iHashCode ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "SurfaceConfig{configType=" + this.f3745a + ", configSize=" + this.f3746b + ", streamUseCase=" + this.f3747c + "}";
    }
}
