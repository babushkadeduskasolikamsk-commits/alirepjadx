package az;

import az.AbstractC3119m;

/* renamed from: az.f */
/* loaded from: classes3.dex */
public final class C3112f extends AbstractC3119m {

    /* renamed from: a */
    public final AbstractC3118l f11310a;

    /* renamed from: az.f$b */
    public static final class b extends AbstractC3119m.a {

        /* renamed from: a */
        public AbstractC3118l f11311a;

        @Override // az.AbstractC3119m.a
        /* renamed from: a */
        public AbstractC3119m mo14506a() {
            return new C3112f(this.f11311a);
        }

        @Override // az.AbstractC3119m.a
        /* renamed from: b */
        public AbstractC3119m.a mo14507b(AbstractC3118l abstractC3118l) {
            this.f11311a = abstractC3118l;
            return this;
        }
    }

    @Override // az.AbstractC3119m
    /* renamed from: b */
    public AbstractC3118l mo14505b() {
        return this.f11310a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3119m)) {
            return false;
        }
        AbstractC3118l abstractC3118l = this.f11310a;
        AbstractC3118l abstractC3118lMo14505b = ((AbstractC3119m) obj).mo14505b();
        return abstractC3118l == null ? abstractC3118lMo14505b == null : abstractC3118l.equals(abstractC3118lMo14505b);
    }

    public int hashCode() {
        AbstractC3118l abstractC3118l = this.f11310a;
        return (abstractC3118l == null ? 0 : abstractC3118l.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f11310a + "}";
    }

    public C3112f(AbstractC3118l abstractC3118l) {
        this.f11310a = abstractC3118l;
    }
}
