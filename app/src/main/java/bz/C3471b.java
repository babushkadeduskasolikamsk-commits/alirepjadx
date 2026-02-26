package bz;

import bz.AbstractC3478i;
import java.util.Arrays;
import java.util.Map;

/* renamed from: bz.b */
/* loaded from: classes.dex */
public final class C3471b extends AbstractC3478i {

    /* renamed from: a */
    public final String f12087a;

    /* renamed from: b */
    public final Integer f12088b;

    /* renamed from: c */
    public final C3477h f12089c;

    /* renamed from: d */
    public final long f12090d;

    /* renamed from: e */
    public final long f12091e;

    /* renamed from: f */
    public final Map f12092f;

    /* renamed from: g */
    public final Integer f12093g;

    /* renamed from: h */
    public final String f12094h;

    /* renamed from: i */
    public final byte[] f12095i;

    /* renamed from: j */
    public final byte[] f12096j;

    /* renamed from: bz.b$b */
    public static final class b extends AbstractC3478i.a {

        /* renamed from: a */
        public String f12097a;

        /* renamed from: b */
        public Integer f12098b;

        /* renamed from: c */
        public C3477h f12099c;

        /* renamed from: d */
        public Long f12100d;

        /* renamed from: e */
        public Long f12101e;

        /* renamed from: f */
        public Map f12102f;

        /* renamed from: g */
        public Integer f12103g;

        /* renamed from: h */
        public String f12104h;

        /* renamed from: i */
        public byte[] f12105i;

        /* renamed from: j */
        public byte[] f12106j;

        @Override // bz.AbstractC3478i.a
        /* renamed from: d */
        public AbstractC3478i mo15383d() {
            String str = "";
            if (this.f12097a == null) {
                str = " transportName";
            }
            if (this.f12099c == null) {
                str = str + " encodedPayload";
            }
            if (this.f12100d == null) {
                str = str + " eventMillis";
            }
            if (this.f12101e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f12102f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new C3471b(this.f12097a, this.f12098b, this.f12099c, this.f12100d.longValue(), this.f12101e.longValue(), this.f12102f, this.f12103g, this.f12104h, this.f12105i, this.f12106j);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // bz.AbstractC3478i.a
        /* renamed from: e */
        public Map mo15384e() {
            Map map = this.f12102f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // bz.AbstractC3478i.a
        /* renamed from: f */
        public AbstractC3478i.a mo15385f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f12102f = map;
            return this;
        }

        @Override // bz.AbstractC3478i.a
        /* renamed from: g */
        public AbstractC3478i.a mo15386g(Integer num) {
            this.f12098b = num;
            return this;
        }

        @Override // bz.AbstractC3478i.a
        /* renamed from: h */
        public AbstractC3478i.a mo15387h(C3477h c3477h) {
            if (c3477h == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f12099c = c3477h;
            return this;
        }

        @Override // bz.AbstractC3478i.a
        /* renamed from: i */
        public AbstractC3478i.a mo15388i(long j11) {
            this.f12100d = Long.valueOf(j11);
            return this;
        }

        @Override // bz.AbstractC3478i.a
        /* renamed from: j */
        public AbstractC3478i.a mo15389j(byte[] bArr) {
            this.f12105i = bArr;
            return this;
        }

        @Override // bz.AbstractC3478i.a
        /* renamed from: k */
        public AbstractC3478i.a mo15390k(byte[] bArr) {
            this.f12106j = bArr;
            return this;
        }

        @Override // bz.AbstractC3478i.a
        /* renamed from: l */
        public AbstractC3478i.a mo15391l(Integer num) {
            this.f12103g = num;
            return this;
        }

        @Override // bz.AbstractC3478i.a
        /* renamed from: m */
        public AbstractC3478i.a mo15392m(String str) {
            this.f12104h = str;
            return this;
        }

        @Override // bz.AbstractC3478i.a
        /* renamed from: n */
        public AbstractC3478i.a mo15393n(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f12097a = str;
            return this;
        }

        @Override // bz.AbstractC3478i.a
        /* renamed from: o */
        public AbstractC3478i.a mo15394o(long j11) {
            this.f12101e = Long.valueOf(j11);
            return this;
        }
    }

    @Override // bz.AbstractC3478i
    /* renamed from: c */
    public Map mo15373c() {
        return this.f12092f;
    }

    @Override // bz.AbstractC3478i
    /* renamed from: d */
    public Integer mo15374d() {
        return this.f12088b;
    }

    @Override // bz.AbstractC3478i
    /* renamed from: e */
    public C3477h mo15375e() {
        return this.f12089c;
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3478i) {
            AbstractC3478i abstractC3478i = (AbstractC3478i) obj;
            if (this.f12087a.equals(abstractC3478i.mo15381n()) && ((num = this.f12088b) != null ? num.equals(abstractC3478i.mo15374d()) : abstractC3478i.mo15374d() == null) && this.f12089c.equals(abstractC3478i.mo15375e()) && this.f12090d == abstractC3478i.mo15376f() && this.f12091e == abstractC3478i.mo15382o() && this.f12092f.equals(abstractC3478i.mo15373c()) && ((num2 = this.f12093g) != null ? num2.equals(abstractC3478i.mo15379l()) : abstractC3478i.mo15379l() == null) && ((str = this.f12094h) != null ? str.equals(abstractC3478i.mo15380m()) : abstractC3478i.mo15380m() == null)) {
                boolean z11 = abstractC3478i instanceof C3471b;
                if (Arrays.equals(this.f12095i, z11 ? ((C3471b) abstractC3478i).f12095i : abstractC3478i.mo15377g())) {
                    if (Arrays.equals(this.f12096j, z11 ? ((C3471b) abstractC3478i).f12096j : abstractC3478i.mo15378h())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // bz.AbstractC3478i
    /* renamed from: f */
    public long mo15376f() {
        return this.f12090d;
    }

    @Override // bz.AbstractC3478i
    /* renamed from: g */
    public byte[] mo15377g() {
        return this.f12095i;
    }

    @Override // bz.AbstractC3478i
    /* renamed from: h */
    public byte[] mo15378h() {
        return this.f12096j;
    }

    public int hashCode() {
        int iHashCode = (this.f12087a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f12088b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f12089c.hashCode()) * 1000003;
        long j11 = this.f12090d;
        int i11 = (iHashCode2 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f12091e;
        int iHashCode3 = (((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ this.f12092f.hashCode()) * 1000003;
        Integer num2 = this.f12093g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f12094h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f12095i)) * 1000003) ^ Arrays.hashCode(this.f12096j);
    }

    @Override // bz.AbstractC3478i
    /* renamed from: l */
    public Integer mo15379l() {
        return this.f12093g;
    }

    @Override // bz.AbstractC3478i
    /* renamed from: m */
    public String mo15380m() {
        return this.f12094h;
    }

    @Override // bz.AbstractC3478i
    /* renamed from: n */
    public String mo15381n() {
        return this.f12087a;
    }

    @Override // bz.AbstractC3478i
    /* renamed from: o */
    public long mo15382o() {
        return this.f12091e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f12087a + ", code=" + this.f12088b + ", encodedPayload=" + this.f12089c + ", eventMillis=" + this.f12090d + ", uptimeMillis=" + this.f12091e + ", autoMetadata=" + this.f12092f + ", productId=" + this.f12093g + ", pseudonymousId=" + this.f12094h + ", experimentIdsClear=" + Arrays.toString(this.f12095i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f12096j) + "}";
    }

    public C3471b(String str, Integer num, C3477h c3477h, long j11, long j12, Map map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f12087a = str;
        this.f12088b = num;
        this.f12089c = c3477h;
        this.f12090d = j11;
        this.f12091e = j12;
        this.f12092f = map;
        this.f12093g = num2;
        this.f12094h = str2;
        this.f12095i = bArr;
        this.f12096j = bArr2;
    }
}
