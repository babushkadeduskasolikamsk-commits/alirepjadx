package fe0;

/* renamed from: fe0.b */
/* loaded from: classes3.dex */
public final class C14475b {

    /* renamed from: a */
    public final int f42823a;

    /* renamed from: b */
    public final int f42824b;

    public C14475b(int i11, int i12) {
        this.f42823a = i11;
        this.f42824b = i12;
    }

    /* renamed from: a */
    public final int m50958a() {
        return this.f42823a;
    }

    /* renamed from: b */
    public final int m50959b() {
        return this.f42824b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14475b)) {
            return false;
        }
        C14475b c14475b = (C14475b) obj;
        return this.f42823a == c14475b.f42823a && this.f42824b == c14475b.f42824b;
    }

    public int hashCode() {
        return (this.f42823a * 31) + this.f42824b;
    }

    public String toString() {
        return "LayoutMesh(id=" + this.f42823a + ", version=" + this.f42824b + ")";
    }
}
