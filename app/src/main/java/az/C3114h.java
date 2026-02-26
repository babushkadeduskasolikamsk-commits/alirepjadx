package az;

import az.AbstractC3121o;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import java.util.List;

/* renamed from: az.h */
/* loaded from: classes.dex */
public final class C3114h extends AbstractC3121o {

    /* renamed from: a */
    public final long f11330a;

    /* renamed from: b */
    public final long f11331b;

    /* renamed from: c */
    public final ClientInfo f11332c;

    /* renamed from: d */
    public final Integer f11333d;

    /* renamed from: e */
    public final String f11334e;

    /* renamed from: f */
    public final List f11335f;

    /* renamed from: g */
    public final QosTier f11336g;

    /* renamed from: az.h$b */
    public static final class b extends AbstractC3121o.a {

        /* renamed from: a */
        public Long f11337a;

        /* renamed from: b */
        public Long f11338b;

        /* renamed from: c */
        public ClientInfo f11339c;

        /* renamed from: d */
        public Integer f11340d;

        /* renamed from: e */
        public String f11341e;

        /* renamed from: f */
        public List f11342f;

        /* renamed from: g */
        public QosTier f11343g;

        @Override // az.AbstractC3121o.a
        /* renamed from: a */
        public AbstractC3121o mo14534a() {
            String str = "";
            if (this.f11337a == null) {
                str = " requestTimeMs";
            }
            if (this.f11338b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new C3114h(this.f11337a.longValue(), this.f11338b.longValue(), this.f11339c, this.f11340d, this.f11341e, this.f11342f, this.f11343g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // az.AbstractC3121o.a
        /* renamed from: b */
        public AbstractC3121o.a mo14535b(ClientInfo clientInfo) {
            this.f11339c = clientInfo;
            return this;
        }

        @Override // az.AbstractC3121o.a
        /* renamed from: c */
        public AbstractC3121o.a mo14536c(List list) {
            this.f11342f = list;
            return this;
        }

        @Override // az.AbstractC3121o.a
        /* renamed from: d */
        public AbstractC3121o.a mo14537d(Integer num) {
            this.f11340d = num;
            return this;
        }

        @Override // az.AbstractC3121o.a
        /* renamed from: e */
        public AbstractC3121o.a mo14538e(String str) {
            this.f11341e = str;
            return this;
        }

        @Override // az.AbstractC3121o.a
        /* renamed from: f */
        public AbstractC3121o.a mo14539f(QosTier qosTier) {
            this.f11343g = qosTier;
            return this;
        }

        @Override // az.AbstractC3121o.a
        /* renamed from: g */
        public AbstractC3121o.a mo14540g(long j11) {
            this.f11337a = Long.valueOf(j11);
            return this;
        }

        @Override // az.AbstractC3121o.a
        /* renamed from: h */
        public AbstractC3121o.a mo14541h(long j11) {
            this.f11338b = Long.valueOf(j11);
            return this;
        }
    }

    @Override // az.AbstractC3121o
    /* renamed from: b */
    public ClientInfo mo14527b() {
        return this.f11332c;
    }

    @Override // az.AbstractC3121o
    /* renamed from: c */
    public List mo14528c() {
        return this.f11335f;
    }

    @Override // az.AbstractC3121o
    /* renamed from: d */
    public Integer mo14529d() {
        return this.f11333d;
    }

    @Override // az.AbstractC3121o
    /* renamed from: e */
    public String mo14530e() {
        return this.f11334e;
    }

    public boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List list;
        QosTier qosTier;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3121o) {
            AbstractC3121o abstractC3121o = (AbstractC3121o) obj;
            if (this.f11330a == abstractC3121o.mo14532g() && this.f11331b == abstractC3121o.mo14533h() && ((clientInfo = this.f11332c) != null ? clientInfo.equals(abstractC3121o.mo14527b()) : abstractC3121o.mo14527b() == null) && ((num = this.f11333d) != null ? num.equals(abstractC3121o.mo14529d()) : abstractC3121o.mo14529d() == null) && ((str = this.f11334e) != null ? str.equals(abstractC3121o.mo14530e()) : abstractC3121o.mo14530e() == null) && ((list = this.f11335f) != null ? list.equals(abstractC3121o.mo14528c()) : abstractC3121o.mo14528c() == null) && ((qosTier = this.f11336g) != null ? qosTier.equals(abstractC3121o.mo14531f()) : abstractC3121o.mo14531f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // az.AbstractC3121o
    /* renamed from: f */
    public QosTier mo14531f() {
        return this.f11336g;
    }

    @Override // az.AbstractC3121o
    /* renamed from: g */
    public long mo14532g() {
        return this.f11330a;
    }

    @Override // az.AbstractC3121o
    /* renamed from: h */
    public long mo14533h() {
        return this.f11331b;
    }

    public int hashCode() {
        long j11 = this.f11330a;
        long j12 = this.f11331b;
        int i11 = (((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        ClientInfo clientInfo = this.f11332c;
        int iHashCode = (i11 ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.f11333d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f11334e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f11335f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.f11336g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f11330a + ", requestUptimeMs=" + this.f11331b + ", clientInfo=" + this.f11332c + ", logSource=" + this.f11333d + ", logSourceName=" + this.f11334e + ", logEvents=" + this.f11335f + ", qosTier=" + this.f11336g + "}";
    }

    public C3114h(long j11, long j12, ClientInfo clientInfo, Integer num, String str, List list, QosTier qosTier) {
        this.f11330a = j11;
        this.f11331b = j12;
        this.f11332c = clientInfo;
        this.f11333d = num;
        this.f11334e = str;
        this.f11335f = list;
        this.f11336g = qosTier;
    }
}
