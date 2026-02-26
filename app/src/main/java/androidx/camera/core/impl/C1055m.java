package androidx.camera.core.impl;

import android.util.Size;
import java.util.Map;

/* renamed from: androidx.camera.core.impl.m */
/* loaded from: classes3.dex */
public final class C1055m extends AbstractC1078r2 {

    /* renamed from: a */
    public final Size f3768a;

    /* renamed from: b */
    public final Map f3769b;

    /* renamed from: c */
    public final Size f3770c;

    /* renamed from: d */
    public final Map f3771d;

    /* renamed from: e */
    public final Size f3772e;

    /* renamed from: f */
    public final Map f3773f;

    /* renamed from: g */
    public final Map f3774g;

    public C1055m(Size size, Map map, Size size2, Map map2, Size size3, Map map3, Map map4) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.f3768a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.f3769b = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.f3770c = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.f3771d = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.f3772e = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.f3773f = map3;
        if (map4 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.f3774g = map4;
    }

    @Override // androidx.camera.core.impl.AbstractC1078r2
    /* renamed from: b */
    public Size mo4198b() {
        return this.f3768a;
    }

    @Override // androidx.camera.core.impl.AbstractC1078r2
    /* renamed from: d */
    public Map mo4199d() {
        return this.f3773f;
    }

    @Override // androidx.camera.core.impl.AbstractC1078r2
    /* renamed from: e */
    public Size mo4200e() {
        return this.f3770c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1078r2) {
            AbstractC1078r2 abstractC1078r2 = (AbstractC1078r2) obj;
            if (this.f3768a.equals(abstractC1078r2.mo4198b()) && this.f3769b.equals(abstractC1078r2.mo4203j()) && this.f3770c.equals(abstractC1078r2.mo4200e()) && this.f3771d.equals(abstractC1078r2.mo4202h()) && this.f3772e.equals(abstractC1078r2.mo4201f()) && this.f3773f.equals(abstractC1078r2.mo4199d()) && this.f3774g.equals(abstractC1078r2.mo4204l())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.AbstractC1078r2
    /* renamed from: f */
    public Size mo4201f() {
        return this.f3772e;
    }

    @Override // androidx.camera.core.impl.AbstractC1078r2
    /* renamed from: h */
    public Map mo4202h() {
        return this.f3771d;
    }

    public int hashCode() {
        return ((((((((((((this.f3768a.hashCode() ^ 1000003) * 1000003) ^ this.f3769b.hashCode()) * 1000003) ^ this.f3770c.hashCode()) * 1000003) ^ this.f3771d.hashCode()) * 1000003) ^ this.f3772e.hashCode()) * 1000003) ^ this.f3773f.hashCode()) * 1000003) ^ this.f3774g.hashCode();
    }

    @Override // androidx.camera.core.impl.AbstractC1078r2
    /* renamed from: j */
    public Map mo4203j() {
        return this.f3769b;
    }

    @Override // androidx.camera.core.impl.AbstractC1078r2
    /* renamed from: l */
    public Map mo4204l() {
        return this.f3774g;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f3768a + ", s720pSizeMap=" + this.f3769b + ", previewSize=" + this.f3770c + ", s1440pSizeMap=" + this.f3771d + ", recordSize=" + this.f3772e + ", maximumSizeMap=" + this.f3773f + ", ultraMaximumSizeMap=" + this.f3774g + "}";
    }
}
