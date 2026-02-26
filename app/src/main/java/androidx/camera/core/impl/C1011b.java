package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.DynamicRange;
import java.util.List;

/* renamed from: androidx.camera.core.impl.b */
/* loaded from: classes3.dex */
public final class C1011b extends AbstractC1006a {

    /* renamed from: a */
    public final SurfaceConfig f3627a;

    /* renamed from: b */
    public final int f3628b;

    /* renamed from: c */
    public final Size f3629c;

    /* renamed from: d */
    public final DynamicRange f3630d;

    /* renamed from: e */
    public final List f3631e;

    /* renamed from: f */
    public final Config f3632f;

    /* renamed from: g */
    public final Range f3633g;

    public C1011b(SurfaceConfig surfaceConfig, int i11, Size size, DynamicRange dynamicRange, List list, Config config, Range range) {
        if (surfaceConfig == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.f3627a = surfaceConfig;
        this.f3628b = i11;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f3629c = size;
        if (dynamicRange == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.f3630d = dynamicRange;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.f3631e = list;
        this.f3632f = config;
        this.f3633g = range;
    }

    @Override // androidx.camera.core.impl.AbstractC1006a
    /* renamed from: b */
    public List mo4038b() {
        return this.f3631e;
    }

    @Override // androidx.camera.core.impl.AbstractC1006a
    /* renamed from: c */
    public DynamicRange mo4039c() {
        return this.f3630d;
    }

    @Override // androidx.camera.core.impl.AbstractC1006a
    /* renamed from: d */
    public int mo4040d() {
        return this.f3628b;
    }

    @Override // androidx.camera.core.impl.AbstractC1006a
    /* renamed from: e */
    public Config mo4041e() {
        return this.f3632f;
    }

    public boolean equals(Object obj) {
        Config config;
        Range range;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1006a) {
            AbstractC1006a abstractC1006a = (AbstractC1006a) obj;
            if (this.f3627a.equals(abstractC1006a.mo4043g()) && this.f3628b == abstractC1006a.mo4040d() && this.f3629c.equals(abstractC1006a.mo4042f()) && this.f3630d.equals(abstractC1006a.mo4039c()) && this.f3631e.equals(abstractC1006a.mo4038b()) && ((config = this.f3632f) != null ? config.equals(abstractC1006a.mo4041e()) : abstractC1006a.mo4041e() == null) && ((range = this.f3633g) != null ? range.equals(abstractC1006a.mo4044h()) : abstractC1006a.mo4044h() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.AbstractC1006a
    /* renamed from: f */
    public Size mo4042f() {
        return this.f3629c;
    }

    @Override // androidx.camera.core.impl.AbstractC1006a
    /* renamed from: g */
    public SurfaceConfig mo4043g() {
        return this.f3627a;
    }

    @Override // androidx.camera.core.impl.AbstractC1006a
    /* renamed from: h */
    public Range mo4044h() {
        return this.f3633g;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f3627a.hashCode() ^ 1000003) * 1000003) ^ this.f3628b) * 1000003) ^ this.f3629c.hashCode()) * 1000003) ^ this.f3630d.hashCode()) * 1000003) ^ this.f3631e.hashCode()) * 1000003;
        Config config = this.f3632f;
        int iHashCode2 = (iHashCode ^ (config == null ? 0 : config.hashCode())) * 1000003;
        Range range = this.f3633g;
        return iHashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f3627a + ", imageFormat=" + this.f3628b + ", size=" + this.f3629c + ", dynamicRange=" + this.f3630d + ", captureTypes=" + this.f3631e + ", implementationOptions=" + this.f3632f + ", targetFrameRate=" + this.f3633g + "}";
    }
}
