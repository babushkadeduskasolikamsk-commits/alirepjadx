package x40;

import a50.InterfaceC0118a;
import c50.C3613k;
import com.google.firebase.perf.p116v1.C12235h;
import com.google.firebase.perf.p116v1.NetworkRequestMetric;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.AbstractC12208k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import s40.AbstractC21425b;
import s40.C21424a;
import w40.C22673a;
import z40.AbstractC23333h;

/* renamed from: x40.g */
/* loaded from: classes.dex */
public final class C22913g extends AbstractC21425b implements InterfaceC0118a {

    /* renamed from: i */
    public static final C22673a f67826i = C22673a.m72213e();

    /* renamed from: a */
    public final List f67827a;

    /* renamed from: b */
    public final GaugeManager f67828b;

    /* renamed from: c */
    public final C3613k f67829c;

    /* renamed from: d */
    public final NetworkRequestMetric.C12220b f67830d;

    /* renamed from: e */
    public final WeakReference f67831e;

    /* renamed from: f */
    public String f67832f;

    /* renamed from: g */
    public boolean f67833g;

    /* renamed from: h */
    public boolean f67834h;

    public C22913g(C3613k c3613k) {
        this(c3613k, C21424a.m68767b(), GaugeManager.getInstance());
    }

    /* renamed from: c */
    public static C22913g m72571c(C3613k c3613k) {
        return new C22913g(c3613k);
    }

    /* renamed from: g */
    private boolean m72572g() {
        return this.f67830d.m43945F();
    }

    /* renamed from: h */
    private boolean m72573h() {
        return this.f67830d.m43947H();
    }

    /* renamed from: i */
    public static boolean m72574i(String str) {
        if (str.length() > 128) {
            return false;
        }
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 31 || cCharAt > 127) {
                return false;
            }
        }
        return true;
    }

    @Override // a50.InterfaceC0118a
    /* renamed from: a */
    public void mo394a(PerfSession perfSession) {
        if (perfSession == null) {
            f67826i.m72222j("Unable to add new SessionId to the Network Trace. Continuing without it.");
        } else {
            if (!m72572g() || m72573h()) {
                return;
            }
            this.f67827a.add(perfSession);
        }
    }

    /* renamed from: b */
    public NetworkRequestMetric m72575b() {
        SessionManager.getInstance().unregisterForSessionUpdates(this.f67831e);
        unregisterForAppState();
        C12235h[] c12235hArrM43840b = PerfSession.m43840b(m72576d());
        if (c12235hArrM43840b != null) {
            this.f67830d.m43942C(Arrays.asList(c12235hArrM43840b));
        }
        NetworkRequestMetric networkRequestMetric = (NetworkRequestMetric) this.f67830d.m45068r();
        if (!AbstractC23333h.m73854c(this.f67832f)) {
            f67826i.m72214a("Dropping network request from a 'User-Agent' that is not allowed");
            return networkRequestMetric;
        }
        if (this.f67833g) {
            if (this.f67834h) {
                f67826i.m72214a("This metric has already been queued for transmission.  Please create a new HttpMetric for each request/response");
            }
            return networkRequestMetric;
        }
        this.f67829c.m15743w(networkRequestMetric, getAppState());
        this.f67833g = true;
        return networkRequestMetric;
    }

    /* renamed from: d */
    public List m72576d() {
        List listUnmodifiableList;
        synchronized (this.f67827a) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PerfSession perfSession : this.f67827a) {
                    if (perfSession != null) {
                        arrayList.add(perfSession);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listUnmodifiableList;
    }

    /* renamed from: e */
    public long m72577e() {
        return this.f67830d.m43944E();
    }

    /* renamed from: f */
    public boolean m72578f() {
        return this.f67830d.m43946G();
    }

    /* renamed from: j */
    public C22913g m72579j(String str) {
        NetworkRequestMetric.HttpMethod httpMethod;
        if (str != null) {
            NetworkRequestMetric.HttpMethod httpMethod2 = NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN;
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            switch (upperCase) {
                case "OPTIONS":
                    httpMethod = NetworkRequestMetric.HttpMethod.OPTIONS;
                    break;
                case "GET":
                    httpMethod = NetworkRequestMetric.HttpMethod.GET;
                    break;
                case "PUT":
                    httpMethod = NetworkRequestMetric.HttpMethod.PUT;
                    break;
                case "HEAD":
                    httpMethod = NetworkRequestMetric.HttpMethod.HEAD;
                    break;
                case "POST":
                    httpMethod = NetworkRequestMetric.HttpMethod.POST;
                    break;
                case "PATCH":
                    httpMethod = NetworkRequestMetric.HttpMethod.PATCH;
                    break;
                case "TRACE":
                    httpMethod = NetworkRequestMetric.HttpMethod.TRACE;
                    break;
                case "CONNECT":
                    httpMethod = NetworkRequestMetric.HttpMethod.CONNECT;
                    break;
                case "DELETE":
                    httpMethod = NetworkRequestMetric.HttpMethod.DELETE;
                    break;
                default:
                    httpMethod = NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN;
                    break;
            }
            this.f67830d.m43949J(httpMethod);
        }
        return this;
    }

    /* renamed from: k */
    public C22913g m72580k(int i11) {
        this.f67830d.m43950K(i11);
        return this;
    }

    /* renamed from: l */
    public C22913g m72581l() {
        this.f67830d.m43951L(NetworkRequestMetric.NetworkClientErrorReason.GENERIC_CLIENT_ERROR);
        return this;
    }

    /* renamed from: m */
    public C22913g m72582m(long j11) {
        this.f67830d.m43952M(j11);
        return this;
    }

    /* renamed from: n */
    public C22913g m72583n(long j11) {
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f67831e);
        this.f67830d.m43948I(j11);
        mo394a(perfSession);
        if (perfSession.m43845e()) {
            this.f67828b.collectGaugeMetricOnce(perfSession.m43844d());
        }
        return this;
    }

    /* renamed from: o */
    public C22913g m72584o(String str) {
        if (str == null) {
            this.f67830d.m43943D();
            return this;
        }
        if (m72574i(str)) {
            this.f67830d.m43953N(str);
            return this;
        }
        f67826i.m72222j("The content type of the response is not a valid content-type:" + str);
        return this;
    }

    /* renamed from: p */
    public C22913g m72585p(long j11) {
        this.f67830d.m43954O(j11);
        return this;
    }

    /* renamed from: t */
    public C22913g m72586t(long j11) {
        this.f67830d.m43955P(j11);
        return this;
    }

    /* renamed from: u */
    public C22913g m72587u(long j11) {
        this.f67830d.m43956Q(j11);
        if (SessionManager.getInstance().perfSession().m43845e()) {
            this.f67828b.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().m43844d());
        }
        return this;
    }

    /* renamed from: v */
    public C22913g m72588v(long j11) {
        this.f67830d.m43957R(j11);
        return this;
    }

    /* renamed from: w */
    public C22913g m72589w(String str) {
        if (str != null) {
            this.f67830d.m43958S(AbstractC12208k.m43891e(AbstractC12208k.m43890d(str), 2000));
        }
        return this;
    }

    /* renamed from: x */
    public C22913g m72590x(String str) {
        this.f67832f = str;
        return this;
    }

    public C22913g(C3613k c3613k, C21424a c21424a, GaugeManager gaugeManager) {
        super(c21424a);
        this.f67830d = NetworkRequestMetric.m43892C0();
        this.f67831e = new WeakReference(this);
        this.f67829c = c3613k;
        this.f67828b = gaugeManager;
        this.f67827a = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }
}
