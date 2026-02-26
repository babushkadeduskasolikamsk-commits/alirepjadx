package okhttp3;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import hc0.AbstractC15098b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p315j$.util.Objects;

/* renamed from: okhttp3.k */
/* loaded from: classes3.dex */
public final class C19720k {

    /* renamed from: e */
    public static final C19696h[] f58096e;

    /* renamed from: f */
    public static final C19696h[] f58097f;

    /* renamed from: g */
    public static final C19720k f58098g;

    /* renamed from: h */
    public static final C19720k f58099h;

    /* renamed from: i */
    public static final C19720k f58100i;

    /* renamed from: j */
    public static final C19720k f58101j;

    /* renamed from: k */
    public static final b f58102k = new b(null);

    /* renamed from: a */
    public final boolean f58103a;

    /* renamed from: b */
    public final boolean f58104b;

    /* renamed from: c */
    public final String[] f58105c;

    /* renamed from: d */
    public final String[] f58106d;

    /* renamed from: okhttp3.k$a */
    public static final class a {

        /* renamed from: a */
        public boolean f58107a;

        /* renamed from: b */
        public String[] f58108b;

        /* renamed from: c */
        public String[] f58109c;

        /* renamed from: d */
        public boolean f58110d;

        public a(boolean z11) {
            this.f58107a = z11;
        }

        /* renamed from: a */
        public final C19720k m63183a() {
            return new C19720k(this.f58107a, this.f58110d, this.f58108b, this.f58109c);
        }

        /* renamed from: b */
        public final a m63184b(String... cipherSuites) throws CloneNotSupportedException {
            Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
            if (!this.f58107a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            Object objClone = cipherSuites.clone();
            if (objClone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            this.f58108b = (String[]) objClone;
            return this;
        }

        /* renamed from: c */
        public final a m63185c(C19696h... cipherSuites) {
            Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
            if (!this.f58107a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(cipherSuites.length);
            for (C19696h c19696h : cipherSuites) {
                arrayList.add(c19696h.m62961c());
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            return m63184b((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        /* renamed from: d */
        public final a m63186d(boolean z11) {
            if (!this.f58107a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            this.f58110d = z11;
            return this;
        }

        /* renamed from: e */
        public final a m63187e(String... tlsVersions) throws CloneNotSupportedException {
            Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
            if (!this.f58107a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            Object objClone = tlsVersions.clone();
            if (objClone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            this.f58109c = (String[]) objClone;
            return this;
        }

        /* renamed from: f */
        public final a m63188f(TlsVersion... tlsVersions) {
            Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
            if (!this.f58107a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(tlsVersions.length);
            for (TlsVersion tlsVersion : tlsVersions) {
                arrayList.add(tlsVersion.javaName());
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            return m63187e((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public a(C19720k connectionSpec) {
            Intrinsics.checkNotNullParameter(connectionSpec, "connectionSpec");
            this.f58107a = connectionSpec.m63179f();
            this.f58108b = connectionSpec.f58105c;
            this.f58109c = connectionSpec.f58106d;
            this.f58110d = connectionSpec.m63181h();
        }
    }

    /* renamed from: okhttp3.k$b */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C19696h c19696h = C19696h.f57884n1;
        C19696h c19696h2 = C19696h.f57887o1;
        C19696h c19696h3 = C19696h.f57890p1;
        C19696h c19696h4 = C19696h.f57843Z0;
        C19696h c19696h5 = C19696h.f57854d1;
        C19696h c19696h6 = C19696h.f57845a1;
        C19696h c19696h7 = C19696h.f57857e1;
        C19696h c19696h8 = C19696h.f57875k1;
        C19696h c19696h9 = C19696h.f57872j1;
        C19696h[] c19696hArr = {c19696h, c19696h2, c19696h3, c19696h4, c19696h5, c19696h6, c19696h7, c19696h8, c19696h9};
        f58096e = c19696hArr;
        C19696h[] c19696hArr2 = {c19696h, c19696h2, c19696h3, c19696h4, c19696h5, c19696h6, c19696h7, c19696h8, c19696h9, C19696h.f57813K0, C19696h.f57815L0, C19696h.f57868i0, C19696h.f57871j0, C19696h.f57804G, C19696h.f57812K, C19696h.f57873k};
        f58097f = c19696hArr2;
        a aVarM63185c = new a(true).m63185c((C19696h[]) Arrays.copyOf(c19696hArr, c19696hArr.length));
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        f58098g = aVarM63185c.m63188f(tlsVersion, tlsVersion2).m63186d(true).m63183a();
        f58099h = new a(true).m63185c((C19696h[]) Arrays.copyOf(c19696hArr2, c19696hArr2.length)).m63188f(tlsVersion, tlsVersion2).m63186d(true).m63183a();
        f58100i = new a(true).m63185c((C19696h[]) Arrays.copyOf(c19696hArr2, c19696hArr2.length)).m63188f(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).m63186d(true).m63183a();
        f58101j = new a(false).m63183a();
    }

    public C19720k(boolean z11, boolean z12, String[] strArr, String[] strArr2) {
        this.f58103a = z11;
        this.f58104b = z12;
        this.f58105c = strArr;
        this.f58106d = strArr2;
    }

    /* renamed from: c */
    public final void m63176c(SSLSocket sslSocket, boolean z11) throws CloneNotSupportedException {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        C19720k c19720kM63180g = m63180g(sslSocket, z11);
        if (c19720kM63180g.m63182i() != null) {
            sslSocket.setEnabledProtocols(c19720kM63180g.f58106d);
        }
        if (c19720kM63180g.m63177d() != null) {
            sslSocket.setEnabledCipherSuites(c19720kM63180g.f58105c);
        }
    }

    /* renamed from: d */
    public final List m63177d() {
        String[] strArr = this.f58105c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C19696h.f57899s1.m62964b(str));
        }
        return CollectionsKt.toList(arrayList);
    }

    /* renamed from: e */
    public final boolean m63178e(SSLSocket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        if (!this.f58103a) {
            return false;
        }
        String[] strArr = this.f58106d;
        if (strArr != null && !AbstractC15098b.m52770r(strArr, socket.getEnabledProtocols(), ComparisonsKt.naturalOrder())) {
            return false;
        }
        String[] strArr2 = this.f58105c;
        return strArr2 == null || AbstractC15098b.m52770r(strArr2, socket.getEnabledCipherSuites(), C19696h.f57899s1.m62965c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C19720k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z11 = this.f58103a;
        C19720k c19720k = (C19720k) obj;
        if (z11 != c19720k.f58103a) {
            return false;
        }
        return !z11 || (Arrays.equals(this.f58105c, c19720k.f58105c) && Arrays.equals(this.f58106d, c19720k.f58106d) && this.f58104b == c19720k.f58104b);
    }

    /* renamed from: f */
    public final boolean m63179f() {
        return this.f58103a;
    }

    /* renamed from: g */
    public final C19720k m63180g(SSLSocket sSLSocket, boolean z11) throws CloneNotSupportedException {
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        if (this.f58105c != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            Intrinsics.checkNotNullExpressionValue(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = AbstractC15098b.m52730B(enabledCipherSuites, this.f58105c, C19696h.f57899s1.m62965c());
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f58106d != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            Intrinsics.checkNotNullExpressionValue(enabledProtocols, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = AbstractC15098b.m52730B(enabledProtocols, this.f58106d, ComparisonsKt.naturalOrder());
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        Intrinsics.checkNotNullExpressionValue(supportedCipherSuites, "supportedCipherSuites");
        int iM52773u = AbstractC15098b.m52773u(supportedCipherSuites, "TLS_FALLBACK_SCSV", C19696h.f57899s1.m62965c());
        if (z11 && iM52773u != -1) {
            Intrinsics.checkNotNullExpressionValue(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[iM52773u];
            Intrinsics.checkNotNullExpressionValue(str, "supportedCipherSuites[indexOfFallbackScsv]");
            cipherSuitesIntersection = AbstractC15098b.m52764l(cipherSuitesIntersection, str);
        }
        a aVar = new a(this);
        Intrinsics.checkNotNullExpressionValue(cipherSuitesIntersection, "cipherSuitesIntersection");
        a aVarM63184b = aVar.m63184b((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        Intrinsics.checkNotNullExpressionValue(tlsVersionsIntersection, "tlsVersionsIntersection");
        return aVarM63184b.m63187e((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length)).m63183a();
    }

    /* renamed from: h */
    public final boolean m63181h() {
        return this.f58104b;
    }

    public int hashCode() {
        if (!this.f58103a) {
            return 17;
        }
        String[] strArr = this.f58105c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f58106d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f58104b ? 1 : 0);
    }

    /* renamed from: i */
    public final List m63182i() {
        String[] strArr = this.f58106d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(TlsVersion.INSTANCE.m62837a(str));
        }
        return CollectionsKt.toList(arrayList);
    }

    public String toString() {
        if (!this.f58103a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(m63177d(), "[all enabled]") + AVFSCacheConstants.COMMA_SEP + "tlsVersions=" + Objects.toString(m63182i(), "[all enabled]") + AVFSCacheConstants.COMMA_SEP + "supportsTlsExtensions=" + this.f58104b + ')';
    }
}
