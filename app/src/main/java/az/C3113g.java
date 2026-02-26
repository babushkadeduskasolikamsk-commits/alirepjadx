package az;

import az.AbstractC3120n;
import com.google.android.datatransport.cct.internal.ComplianceData;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import java.util.Arrays;

/* renamed from: az.g */
/* loaded from: classes.dex */
public final class C3113g extends AbstractC3120n {

    /* renamed from: a */
    public final long f11312a;

    /* renamed from: b */
    public final Integer f11313b;

    /* renamed from: c */
    public final ComplianceData f11314c;

    /* renamed from: d */
    public final long f11315d;

    /* renamed from: e */
    public final byte[] f11316e;

    /* renamed from: f */
    public final String f11317f;

    /* renamed from: g */
    public final long f11318g;

    /* renamed from: h */
    public final NetworkConnectionInfo f11319h;

    /* renamed from: i */
    public final AbstractC3117k f11320i;

    /* renamed from: az.g$b */
    public static final class b extends AbstractC3120n.a {

        /* renamed from: a */
        public Long f11321a;

        /* renamed from: b */
        public Integer f11322b;

        /* renamed from: c */
        public ComplianceData f11323c;

        /* renamed from: d */
        public Long f11324d;

        /* renamed from: e */
        public byte[] f11325e;

        /* renamed from: f */
        public String f11326f;

        /* renamed from: g */
        public Long f11327g;

        /* renamed from: h */
        public NetworkConnectionInfo f11328h;

        /* renamed from: i */
        public AbstractC3117k f11329i;

        @Override // az.AbstractC3120n.a
        /* renamed from: a */
        public AbstractC3120n mo14517a() {
            String str = "";
            if (this.f11321a == null) {
                str = " eventTimeMs";
            }
            if (this.f11324d == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f11327g == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new C3113g(this.f11321a.longValue(), this.f11322b, this.f11323c, this.f11324d.longValue(), this.f11325e, this.f11326f, this.f11327g.longValue(), this.f11328h, this.f11329i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // az.AbstractC3120n.a
        /* renamed from: b */
        public AbstractC3120n.a mo14518b(ComplianceData complianceData) {
            this.f11323c = complianceData;
            return this;
        }

        @Override // az.AbstractC3120n.a
        /* renamed from: c */
        public AbstractC3120n.a mo14519c(Integer num) {
            this.f11322b = num;
            return this;
        }

        @Override // az.AbstractC3120n.a
        /* renamed from: d */
        public AbstractC3120n.a mo14520d(long j11) {
            this.f11321a = Long.valueOf(j11);
            return this;
        }

        @Override // az.AbstractC3120n.a
        /* renamed from: e */
        public AbstractC3120n.a mo14521e(long j11) {
            this.f11324d = Long.valueOf(j11);
            return this;
        }

        @Override // az.AbstractC3120n.a
        /* renamed from: f */
        public AbstractC3120n.a mo14522f(AbstractC3117k abstractC3117k) {
            this.f11329i = abstractC3117k;
            return this;
        }

        @Override // az.AbstractC3120n.a
        /* renamed from: g */
        public AbstractC3120n.a mo14523g(NetworkConnectionInfo networkConnectionInfo) {
            this.f11328h = networkConnectionInfo;
            return this;
        }

        @Override // az.AbstractC3120n.a
        /* renamed from: h */
        public AbstractC3120n.a mo14524h(byte[] bArr) {
            this.f11325e = bArr;
            return this;
        }

        @Override // az.AbstractC3120n.a
        /* renamed from: i */
        public AbstractC3120n.a mo14525i(String str) {
            this.f11326f = str;
            return this;
        }

        @Override // az.AbstractC3120n.a
        /* renamed from: j */
        public AbstractC3120n.a mo14526j(long j11) {
            this.f11327g = Long.valueOf(j11);
            return this;
        }
    }

    @Override // az.AbstractC3120n
    /* renamed from: b */
    public ComplianceData mo14508b() {
        return this.f11314c;
    }

    @Override // az.AbstractC3120n
    /* renamed from: c */
    public Integer mo14509c() {
        return this.f11313b;
    }

    @Override // az.AbstractC3120n
    /* renamed from: d */
    public long mo14510d() {
        return this.f11312a;
    }

    @Override // az.AbstractC3120n
    /* renamed from: e */
    public long mo14511e() {
        return this.f11315d;
    }

    public boolean equals(Object obj) {
        Integer num;
        ComplianceData complianceData;
        String str;
        NetworkConnectionInfo networkConnectionInfo;
        AbstractC3117k abstractC3117k;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3120n) {
            AbstractC3120n abstractC3120n = (AbstractC3120n) obj;
            if (this.f11312a == abstractC3120n.mo14510d() && ((num = this.f11313b) != null ? num.equals(abstractC3120n.mo14509c()) : abstractC3120n.mo14509c() == null) && ((complianceData = this.f11314c) != null ? complianceData.equals(abstractC3120n.mo14508b()) : abstractC3120n.mo14508b() == null) && this.f11315d == abstractC3120n.mo14511e()) {
                if (Arrays.equals(this.f11316e, abstractC3120n instanceof C3113g ? ((C3113g) abstractC3120n).f11316e : abstractC3120n.mo14514h()) && ((str = this.f11317f) != null ? str.equals(abstractC3120n.mo14515i()) : abstractC3120n.mo14515i() == null) && this.f11318g == abstractC3120n.mo14516j() && ((networkConnectionInfo = this.f11319h) != null ? networkConnectionInfo.equals(abstractC3120n.mo14513g()) : abstractC3120n.mo14513g() == null) && ((abstractC3117k = this.f11320i) != null ? abstractC3117k.equals(abstractC3120n.mo14512f()) : abstractC3120n.mo14512f() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // az.AbstractC3120n
    /* renamed from: f */
    public AbstractC3117k mo14512f() {
        return this.f11320i;
    }

    @Override // az.AbstractC3120n
    /* renamed from: g */
    public NetworkConnectionInfo mo14513g() {
        return this.f11319h;
    }

    @Override // az.AbstractC3120n
    /* renamed from: h */
    public byte[] mo14514h() {
        return this.f11316e;
    }

    public int hashCode() {
        long j11 = this.f11312a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f11313b;
        int iHashCode = (i11 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        ComplianceData complianceData = this.f11314c;
        int iHashCode2 = complianceData == null ? 0 : complianceData.hashCode();
        long j12 = this.f11315d;
        int iHashCode3 = (((((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f11316e)) * 1000003;
        String str = this.f11317f;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j13 = this.f11318g;
        int i12 = (((iHashCode3 ^ iHashCode4) * 1000003) ^ ((int) ((j13 >>> 32) ^ j13))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.f11319h;
        int iHashCode5 = (i12 ^ (networkConnectionInfo == null ? 0 : networkConnectionInfo.hashCode())) * 1000003;
        AbstractC3117k abstractC3117k = this.f11320i;
        return iHashCode5 ^ (abstractC3117k != null ? abstractC3117k.hashCode() : 0);
    }

    @Override // az.AbstractC3120n
    /* renamed from: i */
    public String mo14515i() {
        return this.f11317f;
    }

    @Override // az.AbstractC3120n
    /* renamed from: j */
    public long mo14516j() {
        return this.f11318g;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f11312a + ", eventCode=" + this.f11313b + ", complianceData=" + this.f11314c + ", eventUptimeMs=" + this.f11315d + ", sourceExtension=" + Arrays.toString(this.f11316e) + ", sourceExtensionJsonProto3=" + this.f11317f + ", timezoneOffsetSeconds=" + this.f11318g + ", networkConnectionInfo=" + this.f11319h + ", experimentIds=" + this.f11320i + "}";
    }

    public C3113g(long j11, Integer num, ComplianceData complianceData, long j12, byte[] bArr, String str, long j13, NetworkConnectionInfo networkConnectionInfo, AbstractC3117k abstractC3117k) {
        this.f11312a = j11;
        this.f11313b = num;
        this.f11314c = complianceData;
        this.f11315d = j12;
        this.f11316e = bArr;
        this.f11317f = str;
        this.f11318g = j13;
        this.f11319h = networkConnectionInfo;
        this.f11320i = abstractC3117k;
    }
}
