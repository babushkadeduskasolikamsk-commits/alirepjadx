package p711wj;

/* renamed from: wj.h */
/* loaded from: classes4.dex */
public final class C22772h extends AbstractC22768d {

    /* renamed from: a */
    public final int f67623a;

    /* renamed from: b */
    public final int f67624b;

    public C22772h(int i11, int i12) {
        super(null);
        this.f67623a = i11;
        this.f67624b = i12;
    }

    /* renamed from: a */
    public final int m72419a() {
        return this.f67624b;
    }

    /* renamed from: b */
    public final int m72420b() {
        return this.f67623a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22772h)) {
            return false;
        }
        C22772h c22772h = (C22772h) obj;
        return this.f67623a == c22772h.f67623a && this.f67624b == c22772h.f67624b;
    }

    public int hashCode() {
        return (this.f67623a * 31) + this.f67624b;
    }

    public String toString() {
        return "RangePriceFilter(minValue=" + this.f67623a + ", maxValue=" + this.f67624b + ")";
    }
}
