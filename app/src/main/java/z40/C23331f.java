package z40;

import com.google.firebase.perf.util.Timer;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;
import x40.C22913g;

/* renamed from: z40.f */
/* loaded from: classes5.dex */
public class C23331f implements ResponseHandler {

    /* renamed from: a */
    public final ResponseHandler f69448a;

    /* renamed from: b */
    public final Timer f69449b;

    /* renamed from: c */
    public final C22913g f69450c;

    public C23331f(ResponseHandler responseHandler, Timer timer, C22913g c22913g) {
        this.f69448a = responseHandler;
        this.f69449b = timer;
        this.f69450c = c22913g;
    }

    @Override // org.apache.http.client.ResponseHandler
    public Object handleResponse(HttpResponse httpResponse) {
        this.f69450c.m72587u(this.f69449b.m43861c());
        this.f69450c.m72580k(httpResponse.getStatusLine().getStatusCode());
        Long lM73852a = AbstractC23333h.m73852a(httpResponse);
        if (lM73852a != null) {
            this.f69450c.m72585p(lM73852a.longValue());
        }
        String strM73853b = AbstractC23333h.m73853b(httpResponse);
        if (strM73853b != null) {
            this.f69450c.m72584o(strM73853b);
        }
        this.f69450c.m72575b();
        return this.f69448a.handleResponse(httpResponse);
    }
}
