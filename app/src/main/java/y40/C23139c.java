package y40;

import android.content.Context;
import com.google.firebase.perf.p116v1.NetworkRequestMetric;
import com.google.firebase.perf.util.AbstractC12206i;
import com.taobao.orange.OConstant;
import java.net.URI;
import w40.C22673a;

/* renamed from: y40.c */
/* loaded from: classes.dex */
public final class C23139c extends AbstractC23141e {

    /* renamed from: c */
    public static final C22673a f68612c = C22673a.m72213e();

    /* renamed from: a */
    public final NetworkRequestMetric f68613a;

    /* renamed from: b */
    public final Context f68614b;

    public C23139c(NetworkRequestMetric networkRequestMetric, Context context) {
        this.f68614b = context;
        this.f68613a = networkRequestMetric;
    }

    @Override // y40.AbstractC23141e
    /* renamed from: c */
    public boolean mo73265c() {
        if (m73270j(this.f68613a.m43934t0())) {
            f68612c.m72222j("URL is missing:" + this.f68613a.m43934t0());
            return false;
        }
        URI uriM73267g = m73267g(this.f68613a.m43934t0());
        if (uriM73267g == null) {
            f68612c.m72222j("URL cannot be parsed");
            return false;
        }
        if (!m73268h(uriM73267g, this.f68614b)) {
            f68612c.m72222j("URL fails allowlist rule: " + uriM73267g);
            return false;
        }
        if (!m73271k(uriM73267g.getHost())) {
            f68612c.m72222j("URL host is null or invalid");
            return false;
        }
        if (!m73276p(uriM73267g.getScheme())) {
            f68612c.m72222j("URL scheme is null or invalid");
            return false;
        }
        if (!m73278r(uriM73267g.getUserInfo())) {
            f68612c.m72222j("URL user info is null");
            return false;
        }
        if (!m73275o(uriM73267g.getPort())) {
            f68612c.m72222j("URL port is less than or equal to 0");
            return false;
        }
        if (!m73272l(this.f68613a.m43937v0() ? this.f68613a.m43925k0() : null)) {
            f68612c.m72222j("HTTP Method is null or invalid: " + this.f68613a.m43925k0());
            return false;
        }
        if (this.f68613a.m43938w0() && !m73273m(this.f68613a.m43926l0())) {
            f68612c.m72222j("HTTP ResponseCode is a negative value:" + this.f68613a.m43926l0());
            return false;
        }
        if (this.f68613a.m43939x0() && !m73274n(this.f68613a.m43928n0())) {
            f68612c.m72222j("Request Payload is a negative value:" + this.f68613a.m43928n0());
            return false;
        }
        if (this.f68613a.m43940y0() && !m73274n(this.f68613a.m43930p0())) {
            f68612c.m72222j("Response Payload is a negative value:" + this.f68613a.m43930p0());
            return false;
        }
        if (!this.f68613a.m43935u0() || this.f68613a.m43924i0() <= 0) {
            f68612c.m72222j("Start time of the request is null, or zero, or a negative value:" + this.f68613a.m43924i0());
            return false;
        }
        if (this.f68613a.m43941z0() && !m73277q(this.f68613a.m43931q0())) {
            f68612c.m72222j("Time to complete the request is a negative value:" + this.f68613a.m43931q0());
            return false;
        }
        if (this.f68613a.m43909B0() && !m73277q(this.f68613a.m43933s0())) {
            f68612c.m72222j("Time from the start of the request to the start of the response is null or a negative value:" + this.f68613a.m43933s0());
            return false;
        }
        if (this.f68613a.m43908A0() && this.f68613a.m43932r0() > 0) {
            if (this.f68613a.m43938w0()) {
                return true;
            }
            f68612c.m72222j("Did not receive a HTTP Response Code");
            return false;
        }
        f68612c.m72222j("Time from the start of the request to the end of the response is null, negative or zero:" + this.f68613a.m43932r0());
        return false;
    }

    /* renamed from: g */
    public final URI m73267g(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URI.create(str);
        } catch (IllegalArgumentException | IllegalStateException e11) {
            f68612c.m72223k("getResultUrl throws exception %s", e11.getMessage());
            return null;
        }
    }

    /* renamed from: h */
    public final boolean m73268h(URI uri, Context context) {
        if (uri == null) {
            return false;
        }
        return AbstractC12206i.m43885a(uri, context);
    }

    /* renamed from: i */
    public final boolean m73269i(String str) {
        if (str == null) {
            return true;
        }
        return str.trim().isEmpty();
    }

    /* renamed from: j */
    public final boolean m73270j(String str) {
        return m73269i(str);
    }

    /* renamed from: k */
    public final boolean m73271k(String str) {
        return (str == null || m73269i(str) || str.length() > 255) ? false : true;
    }

    /* renamed from: l */
    public boolean m73272l(NetworkRequestMetric.HttpMethod httpMethod) {
        return (httpMethod == null || httpMethod == NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN) ? false : true;
    }

    /* renamed from: m */
    public final boolean m73273m(int i11) {
        return i11 > 0;
    }

    /* renamed from: n */
    public final boolean m73274n(long j11) {
        return j11 >= 0;
    }

    /* renamed from: o */
    public final boolean m73275o(int i11) {
        return i11 == -1 || i11 > 0;
    }

    /* renamed from: p */
    public final boolean m73276p(String str) {
        if (str == null) {
            return false;
        }
        return OConstant.HTTP.equalsIgnoreCase(str) || "https".equalsIgnoreCase(str);
    }

    /* renamed from: q */
    public final boolean m73277q(long j11) {
        return j11 >= 0;
    }

    /* renamed from: r */
    public final boolean m73278r(String str) {
        return str == null;
    }
}
