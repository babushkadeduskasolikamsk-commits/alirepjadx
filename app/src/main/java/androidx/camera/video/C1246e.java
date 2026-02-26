package androidx.camera.video;

import androidx.camera.video.AbstractC1324j;
import java.util.List;

/* renamed from: androidx.camera.video.e */
/* loaded from: classes3.dex */
public final class C1246e extends AbstractC1324j.b {

    /* renamed from: j */
    public final int f4332j;

    /* renamed from: k */
    public final String f4333k;

    /* renamed from: l */
    public final List f4334l;

    public C1246e(int i11, String str, List list) {
        this.f4332j = i11;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f4333k = str;
        if (list == null) {
            throw new NullPointerException("Null typicalSizes");
        }
        this.f4334l = list;
    }

    @Override // androidx.camera.video.AbstractC1324j.b
    /* renamed from: c */
    public String mo4963c() {
        return this.f4333k;
    }

    @Override // androidx.camera.video.AbstractC1324j.b
    /* renamed from: d */
    public List mo4964d() {
        return this.f4334l;
    }

    @Override // androidx.camera.video.AbstractC1324j.b
    /* renamed from: e */
    public int mo4965e() {
        return this.f4332j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1324j.b) {
            AbstractC1324j.b bVar = (AbstractC1324j.b) obj;
            if (this.f4332j == bVar.mo4965e() && this.f4333k.equals(bVar.mo4963c()) && this.f4334l.equals(bVar.mo4964d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f4332j ^ 1000003) * 1000003) ^ this.f4333k.hashCode()) * 1000003) ^ this.f4334l.hashCode();
    }

    public String toString() {
        return "ConstantQuality{value=" + this.f4332j + ", name=" + this.f4333k + ", typicalSizes=" + this.f4334l + "}";
    }
}
