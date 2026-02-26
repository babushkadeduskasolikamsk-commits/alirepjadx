package androidx.camera.video;

import androidx.camera.video.AbstractC1254i;

/* renamed from: androidx.camera.video.b */
/* loaded from: classes3.dex */
public final class C1240b extends AbstractC1254i.b {

    /* renamed from: b */
    public final AbstractC1324j f4314b;

    /* renamed from: c */
    public final int f4315c;

    public C1240b(AbstractC1324j abstractC1324j, int i11) {
        if (abstractC1324j == null) {
            throw new NullPointerException("Null fallbackQuality");
        }
        this.f4314b = abstractC1324j;
        this.f4315c = i11;
    }

    @Override // androidx.camera.video.AbstractC1254i.b
    /* renamed from: b */
    public AbstractC1324j mo4951b() {
        return this.f4314b;
    }

    @Override // androidx.camera.video.AbstractC1254i.b
    /* renamed from: c */
    public int mo4952c() {
        return this.f4315c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1254i.b) {
            AbstractC1254i.b bVar = (AbstractC1254i.b) obj;
            if (this.f4314b.equals(bVar.mo4951b()) && this.f4315c == bVar.mo4952c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f4314b.hashCode() ^ 1000003) * 1000003) ^ this.f4315c;
    }

    public String toString() {
        return "RuleStrategy{fallbackQuality=" + this.f4314b + ", fallbackRule=" + this.f4315c + "}";
    }
}
