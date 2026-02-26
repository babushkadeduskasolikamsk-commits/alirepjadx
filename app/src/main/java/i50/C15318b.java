package i50;

import i50.AbstractC15320d;

/* renamed from: i50.b */
/* loaded from: classes5.dex */
public final class C15318b extends AbstractC15320d {

    /* renamed from: b */
    public final String f45316b;

    /* renamed from: c */
    public final String f45317c;

    /* renamed from: d */
    public final String f45318d;

    /* renamed from: e */
    public final String f45319e;

    /* renamed from: f */
    public final long f45320f;

    /* renamed from: i50.b$b */
    public static final class b extends AbstractC15320d.a {

        /* renamed from: a */
        public String f45321a;

        /* renamed from: b */
        public String f45322b;

        /* renamed from: c */
        public String f45323c;

        /* renamed from: d */
        public String f45324d;

        /* renamed from: e */
        public long f45325e;

        /* renamed from: f */
        public byte f45326f;

        @Override // i50.AbstractC15320d.a
        /* renamed from: a */
        public AbstractC15320d mo53298a() {
            if (this.f45326f == 1 && this.f45321a != null && this.f45322b != null && this.f45323c != null && this.f45324d != null) {
                return new C15318b(this.f45321a, this.f45322b, this.f45323c, this.f45324d, this.f45325e);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f45321a == null) {
                sb2.append(" rolloutId");
            }
            if (this.f45322b == null) {
                sb2.append(" variantId");
            }
            if (this.f45323c == null) {
                sb2.append(" parameterKey");
            }
            if (this.f45324d == null) {
                sb2.append(" parameterValue");
            }
            if ((1 & this.f45326f) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // i50.AbstractC15320d.a
        /* renamed from: b */
        public AbstractC15320d.a mo53299b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f45323c = str;
            return this;
        }

        @Override // i50.AbstractC15320d.a
        /* renamed from: c */
        public AbstractC15320d.a mo53300c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f45324d = str;
            return this;
        }

        @Override // i50.AbstractC15320d.a
        /* renamed from: d */
        public AbstractC15320d.a mo53301d(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f45321a = str;
            return this;
        }

        @Override // i50.AbstractC15320d.a
        /* renamed from: e */
        public AbstractC15320d.a mo53302e(long j11) {
            this.f45325e = j11;
            this.f45326f = (byte) (this.f45326f | 1);
            return this;
        }

        @Override // i50.AbstractC15320d.a
        /* renamed from: f */
        public AbstractC15320d.a mo53303f(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f45322b = str;
            return this;
        }
    }

    @Override // i50.AbstractC15320d
    /* renamed from: b */
    public String mo53293b() {
        return this.f45318d;
    }

    @Override // i50.AbstractC15320d
    /* renamed from: c */
    public String mo53294c() {
        return this.f45319e;
    }

    @Override // i50.AbstractC15320d
    /* renamed from: d */
    public String mo53295d() {
        return this.f45316b;
    }

    @Override // i50.AbstractC15320d
    /* renamed from: e */
    public long mo53296e() {
        return this.f45320f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC15320d) {
            AbstractC15320d abstractC15320d = (AbstractC15320d) obj;
            if (this.f45316b.equals(abstractC15320d.mo53295d()) && this.f45317c.equals(abstractC15320d.mo53297f()) && this.f45318d.equals(abstractC15320d.mo53293b()) && this.f45319e.equals(abstractC15320d.mo53294c()) && this.f45320f == abstractC15320d.mo53296e()) {
                return true;
            }
        }
        return false;
    }

    @Override // i50.AbstractC15320d
    /* renamed from: f */
    public String mo53297f() {
        return this.f45317c;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f45316b.hashCode() ^ 1000003) * 1000003) ^ this.f45317c.hashCode()) * 1000003) ^ this.f45318d.hashCode()) * 1000003) ^ this.f45319e.hashCode()) * 1000003;
        long j11 = this.f45320f;
        return iHashCode ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f45316b + ", variantId=" + this.f45317c + ", parameterKey=" + this.f45318d + ", parameterValue=" + this.f45319e + ", templateVersion=" + this.f45320f + "}";
    }

    public C15318b(String str, String str2, String str3, String str4, long j11) {
        this.f45316b = str;
        this.f45317c = str2;
        this.f45318d = str3;
        this.f45319e = str4;
        this.f45320f = j11;
    }
}
