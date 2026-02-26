package p782yi;

/* renamed from: yi.c */
/* loaded from: classes4.dex */
public final class C23226c {

    /* renamed from: a */
    public float f69205a;

    public C23226c(float f11) {
        this.f69205a = f11;
    }

    /* renamed from: a */
    public final C23226c m73580a(float f11) {
        return new C23226c(f11);
    }

    /* renamed from: b */
    public final float m73581b() {
        return this.f69205a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C23226c) && Float.compare(this.f69205a, ((C23226c) obj).f69205a) == 0;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f69205a);
    }

    public String toString() {
        return "MapStatePure(zoomLevel=" + this.f69205a + ")";
    }
}
