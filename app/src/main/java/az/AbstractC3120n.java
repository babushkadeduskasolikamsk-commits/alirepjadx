package az;

import az.C3113g;
import com.google.android.datatransport.cct.internal.ComplianceData;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;

/* renamed from: az.n */
/* loaded from: classes.dex */
public abstract class AbstractC3120n {

    /* renamed from: az.n$a */
    public static abstract class a {
        /* renamed from: a */
        public abstract AbstractC3120n mo14517a();

        /* renamed from: b */
        public abstract a mo14518b(ComplianceData complianceData);

        /* renamed from: c */
        public abstract a mo14519c(Integer num);

        /* renamed from: d */
        public abstract a mo14520d(long j11);

        /* renamed from: e */
        public abstract a mo14521e(long j11);

        /* renamed from: f */
        public abstract a mo14522f(AbstractC3117k abstractC3117k);

        /* renamed from: g */
        public abstract a mo14523g(NetworkConnectionInfo networkConnectionInfo);

        /* renamed from: h */
        public abstract a mo14524h(byte[] bArr);

        /* renamed from: i */
        public abstract a mo14525i(String str);

        /* renamed from: j */
        public abstract a mo14526j(long j11);
    }

    /* renamed from: a */
    public static a m14548a() {
        return new C3113g.b();
    }

    /* renamed from: k */
    public static a m14549k(String str) {
        return m14548a().mo14525i(str);
    }

    /* renamed from: l */
    public static a m14550l(byte[] bArr) {
        return m14548a().mo14524h(bArr);
    }

    /* renamed from: b */
    public abstract ComplianceData mo14508b();

    /* renamed from: c */
    public abstract Integer mo14509c();

    /* renamed from: d */
    public abstract long mo14510d();

    /* renamed from: e */
    public abstract long mo14511e();

    /* renamed from: f */
    public abstract AbstractC3117k mo14512f();

    /* renamed from: g */
    public abstract NetworkConnectionInfo mo14513g();

    /* renamed from: h */
    public abstract byte[] mo14514h();

    /* renamed from: i */
    public abstract String mo14515i();

    /* renamed from: j */
    public abstract long mo14516j();
}
