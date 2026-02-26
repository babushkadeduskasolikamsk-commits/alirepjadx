package az;

import az.AbstractC3118l;

/* renamed from: az.e */
/* loaded from: classes3.dex */
public final class C3111e extends AbstractC3118l {

    /* renamed from: a */
    public final Integer f11308a;

    /* renamed from: az.e$b */
    public static final class b extends AbstractC3118l.a {

        /* renamed from: a */
        public Integer f11309a;

        @Override // az.AbstractC3118l.a
        /* renamed from: a */
        public AbstractC3118l mo14503a() {
            return new C3111e(this.f11309a);
        }

        @Override // az.AbstractC3118l.a
        /* renamed from: b */
        public AbstractC3118l.a mo14504b(Integer num) {
            this.f11309a = num;
            return this;
        }
    }

    @Override // az.AbstractC3118l
    /* renamed from: b */
    public Integer mo14502b() {
        return this.f11308a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3118l)) {
            return false;
        }
        Integer num = this.f11308a;
        Integer numMo14502b = ((AbstractC3118l) obj).mo14502b();
        return num == null ? numMo14502b == null : num.equals(numMo14502b);
    }

    public int hashCode() {
        Integer num = this.f11308a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f11308a + "}";
    }

    public C3111e(Integer num) {
        this.f11308a = num;
    }
}
