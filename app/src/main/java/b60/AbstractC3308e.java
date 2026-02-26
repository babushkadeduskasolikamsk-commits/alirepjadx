package b60;

import com.twitter.sdk.android.core.C13017d;
import com.twitter.sdk.android.core.Session;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import okhttp3.C19769x;
import okhttp3.CertificatePinner;

/* renamed from: b60.e */
/* loaded from: classes5.dex */
public abstract class AbstractC3308e {
    /* renamed from: a */
    public static C19769x.a m14976a(C19769x.a aVar, C13017d c13017d) {
        return aVar.m63632f(m14978c()).m63629c(new C3306c(c13017d)).m63627a(new C3304a(c13017d)).m63628b(new C3305b());
    }

    /* renamed from: b */
    public static C19769x.a m14977b(C19769x.a aVar, Session session, TwitterAuthConfig twitterAuthConfig) {
        return aVar.m63632f(m14978c()).m63627a(new C3307d(session, twitterAuthConfig));
    }

    /* renamed from: c */
    public static CertificatePinner m14978c() {
        return new CertificatePinner.C19681a().m62820a("*.twitter.com", "sha1/I0PRSKJViZuUfUYaeX7ATP7RcLc=").m62820a("*.twitter.com", "sha1/VRmyeKyygdftp6vBg5nDu2kEJLU=").m62820a("*.twitter.com", "sha1/Eje6RRfurSkm/cHN/r7t8t7ZFFw=").m62820a("*.twitter.com", "sha1/Wr7Fddyu87COJxlD/H8lDD32YeM=").m62820a("*.twitter.com", "sha1/GiG0lStik84Ys2XsnA6TTLOB5tQ=").m62820a("*.twitter.com", "sha1/IvGeLsbqzPxdI0b0wuj2xVTdXgc=").m62820a("*.twitter.com", "sha1/7WYxNdMb1OymFMQp4xkGn5TBJlA=").m62820a("*.twitter.com", "sha1/sYEIGhmkwJQf+uiVKMEkyZs0rMc=").m62820a("*.twitter.com", "sha1/PANDaGiVHPNpKri0Jtq6j+ki5b0=").m62820a("*.twitter.com", "sha1/u8I+KQuzKHcdrT6iTb30I70GsD0=").m62820a("*.twitter.com", "sha1/wHqYaI2J+6sFZAwRfap9ZbjKzE4=").m62820a("*.twitter.com", "sha1/cTg28gIxU0crbrplRqkQFVggBQk=").m62820a("*.twitter.com", "sha1/sBmJ5+/7Sq/LFI9YRjl2IkFQ4bo=").m62820a("*.twitter.com", "sha1/vb6nG6txV/nkddlU0rcngBqCJoI=").m62820a("*.twitter.com", "sha1/nKmNAK90Dd2BgNITRaWLjy6UONY=").m62820a("*.twitter.com", "sha1/h+hbY1PGI6MSjLD/u/VR/lmADiI=").m62820a("*.twitter.com", "sha1/Xk9ThoXdT57KX9wNRW99UbHcm3s=").m62820a("*.twitter.com", "sha1/1S4TwavjSdrotJWU73w4Q2BkZr0=").m62820a("*.twitter.com", "sha1/gzF+YoVCU9bXeDGQ7JGQVumRueM=").m62820a("*.twitter.com", "sha1/aDMOYTWFIVkpg6PI0tLhQG56s8E=").m62820a("*.twitter.com", "sha1/Vv7zwhR9TtOIN/29MFI4cgHld40=").m62821b();
    }

    /* renamed from: d */
    public static C19769x m14979d(C13017d c13017d) {
        return m14976a(new C19769x.a(), c13017d).m63630d();
    }

    /* renamed from: e */
    public static C19769x m14980e(Session session, TwitterAuthConfig twitterAuthConfig) {
        if (session != null) {
            return m14977b(new C19769x.a(), session, twitterAuthConfig).m63630d();
        }
        throw new IllegalArgumentException("Session must not be null.");
    }
}
