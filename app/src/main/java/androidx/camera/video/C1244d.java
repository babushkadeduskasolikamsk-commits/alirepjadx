package androidx.camera.video;

import androidx.camera.video.C1328l;

/* renamed from: androidx.camera.video.d */
/* loaded from: classes3.dex */
public final class C1244d extends C1328l.a {

    /* renamed from: a */
    public final AbstractC1324j f4326a;

    /* renamed from: b */
    public final int f4327b;

    public C1244d(AbstractC1324j abstractC1324j, int i11) {
        if (abstractC1324j == null) {
            throw new NullPointerException("Null quality");
        }
        this.f4326a = abstractC1324j;
        this.f4327b = i11;
    }

    @Override // androidx.camera.video.C1328l.a
    /* renamed from: a */
    public int mo4953a() {
        return this.f4327b;
    }

    @Override // androidx.camera.video.C1328l.a
    /* renamed from: b */
    public AbstractC1324j mo4954b() {
        return this.f4326a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1328l.a) {
            C1328l.a aVar = (C1328l.a) obj;
            if (this.f4326a.equals(aVar.mo4954b()) && this.f4327b == aVar.mo4953a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f4326a.hashCode() ^ 1000003) * 1000003) ^ this.f4327b;
    }

    public String toString() {
        return "QualityRatio{quality=" + this.f4326a + ", aspectRatio=" + this.f4327b + "}";
    }
}
