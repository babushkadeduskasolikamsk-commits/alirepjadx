package p348jz;

import p348jz.AbstractC17576e;

/* renamed from: jz.a */
/* loaded from: classes.dex */
public final class C17568a extends AbstractC17576e {

    /* renamed from: b */
    public final long f50725b;

    /* renamed from: c */
    public final int f50726c;

    /* renamed from: d */
    public final int f50727d;

    /* renamed from: e */
    public final long f50728e;

    /* renamed from: f */
    public final int f50729f;

    /* renamed from: jz.a$b */
    public static final class b extends AbstractC17576e.a {

        /* renamed from: a */
        public Long f50730a;

        /* renamed from: b */
        public Integer f50731b;

        /* renamed from: c */
        public Integer f50732c;

        /* renamed from: d */
        public Long f50733d;

        /* renamed from: e */
        public Integer f50734e;

        @Override // p348jz.AbstractC17576e.a
        /* renamed from: a */
        public AbstractC17576e mo57366a() {
            String str = "";
            if (this.f50730a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f50731b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f50732c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f50733d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f50734e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C17568a(this.f50730a.longValue(), this.f50731b.intValue(), this.f50732c.intValue(), this.f50733d.longValue(), this.f50734e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p348jz.AbstractC17576e.a
        /* renamed from: b */
        public AbstractC17576e.a mo57367b(int i11) {
            this.f50732c = Integer.valueOf(i11);
            return this;
        }

        @Override // p348jz.AbstractC17576e.a
        /* renamed from: c */
        public AbstractC17576e.a mo57368c(long j11) {
            this.f50733d = Long.valueOf(j11);
            return this;
        }

        @Override // p348jz.AbstractC17576e.a
        /* renamed from: d */
        public AbstractC17576e.a mo57369d(int i11) {
            this.f50731b = Integer.valueOf(i11);
            return this;
        }

        @Override // p348jz.AbstractC17576e.a
        /* renamed from: e */
        public AbstractC17576e.a mo57370e(int i11) {
            this.f50734e = Integer.valueOf(i11);
            return this;
        }

        @Override // p348jz.AbstractC17576e.a
        /* renamed from: f */
        public AbstractC17576e.a mo57371f(long j11) {
            this.f50730a = Long.valueOf(j11);
            return this;
        }
    }

    @Override // p348jz.AbstractC17576e
    /* renamed from: b */
    public int mo57361b() {
        return this.f50727d;
    }

    @Override // p348jz.AbstractC17576e
    /* renamed from: c */
    public long mo57362c() {
        return this.f50728e;
    }

    @Override // p348jz.AbstractC17576e
    /* renamed from: d */
    public int mo57363d() {
        return this.f50726c;
    }

    @Override // p348jz.AbstractC17576e
    /* renamed from: e */
    public int mo57364e() {
        return this.f50729f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC17576e) {
            AbstractC17576e abstractC17576e = (AbstractC17576e) obj;
            if (this.f50725b == abstractC17576e.mo57365f() && this.f50726c == abstractC17576e.mo57363d() && this.f50727d == abstractC17576e.mo57361b() && this.f50728e == abstractC17576e.mo57362c() && this.f50729f == abstractC17576e.mo57364e()) {
                return true;
            }
        }
        return false;
    }

    @Override // p348jz.AbstractC17576e
    /* renamed from: f */
    public long mo57365f() {
        return this.f50725b;
    }

    public int hashCode() {
        long j11 = this.f50725b;
        int i11 = (((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ this.f50726c) * 1000003) ^ this.f50727d) * 1000003;
        long j12 = this.f50728e;
        return this.f50729f ^ ((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f50725b + ", loadBatchSize=" + this.f50726c + ", criticalSectionEnterTimeoutMs=" + this.f50727d + ", eventCleanUpAge=" + this.f50728e + ", maxBlobByteSizePerRow=" + this.f50729f + "}";
    }

    public C17568a(long j11, int i11, int i12, long j12, int i13) {
        this.f50725b = j11;
        this.f50726c = i11;
        this.f50727d = i12;
        this.f50728e = j12;
        this.f50729f = i13;
    }
}
