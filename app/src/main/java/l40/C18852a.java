package l40;

import l40.AbstractC18862k;

/* renamed from: l40.a */
/* loaded from: classes.dex */
public final class C18852a extends AbstractC18862k {

    /* renamed from: a */
    public final String f54984a;

    /* renamed from: b */
    public final long f54985b;

    /* renamed from: c */
    public final long f54986c;

    /* renamed from: l40.a$b */
    public static final class b extends AbstractC18862k.a {

        /* renamed from: a */
        public String f54987a;

        /* renamed from: b */
        public Long f54988b;

        /* renamed from: c */
        public Long f54989c;

        @Override // l40.AbstractC18862k.a
        /* renamed from: a */
        public AbstractC18862k mo60582a() {
            String str = "";
            if (this.f54987a == null) {
                str = " token";
            }
            if (this.f54988b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f54989c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new C18852a(this.f54987a, this.f54988b.longValue(), this.f54989c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // l40.AbstractC18862k.a
        /* renamed from: b */
        public AbstractC18862k.a mo60583b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f54987a = str;
            return this;
        }

        @Override // l40.AbstractC18862k.a
        /* renamed from: c */
        public AbstractC18862k.a mo60584c(long j11) {
            this.f54989c = Long.valueOf(j11);
            return this;
        }

        @Override // l40.AbstractC18862k.a
        /* renamed from: d */
        public AbstractC18862k.a mo60585d(long j11) {
            this.f54988b = Long.valueOf(j11);
            return this;
        }
    }

    @Override // l40.AbstractC18862k
    /* renamed from: b */
    public String mo60579b() {
        return this.f54984a;
    }

    @Override // l40.AbstractC18862k
    /* renamed from: c */
    public long mo60580c() {
        return this.f54986c;
    }

    @Override // l40.AbstractC18862k
    /* renamed from: d */
    public long mo60581d() {
        return this.f54985b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC18862k) {
            AbstractC18862k abstractC18862k = (AbstractC18862k) obj;
            if (this.f54984a.equals(abstractC18862k.mo60579b()) && this.f54985b == abstractC18862k.mo60581d() && this.f54986c == abstractC18862k.mo60580c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f54984a.hashCode() ^ 1000003) * 1000003;
        long j11 = this.f54985b;
        long j12 = this.f54986c;
        return ((iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f54984a + ", tokenExpirationTimestamp=" + this.f54985b + ", tokenCreationTimestamp=" + this.f54986c + "}";
    }

    public C18852a(String str, long j11, long j12) {
        this.f54984a = str;
        this.f54985b = j11;
        this.f54986c = j12;
    }
}
