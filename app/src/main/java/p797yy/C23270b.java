package p797yy;

/* renamed from: yy.b */
/* loaded from: classes3.dex */
public final class C23270b extends AbstractC23274f {

    /* renamed from: a */
    public final Integer f69281a;

    public C23270b(Integer num) {
        this.f69281a = num;
    }

    @Override // p797yy.AbstractC23274f
    /* renamed from: a */
    public Integer mo73649a() {
        return this.f69281a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC23274f)) {
            return false;
        }
        Integer num = this.f69281a;
        Integer numMo73649a = ((AbstractC23274f) obj).mo73649a();
        return num == null ? numMo73649a == null : num.equals(numMo73649a);
    }

    public int hashCode() {
        Integer num = this.f69281a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.f69281a + "}";
    }
}
