package p787yn;

import com.google.firebase.perf.metrics.Trace;
import kotlin.jvm.internal.Intrinsics;
import q40.C20364a;
import v40.AbstractC22393a;

/* renamed from: yn.a */
/* loaded from: classes4.dex */
public final class C23244a {

    /* renamed from: a */
    public final Trace f69230a;

    /* renamed from: b */
    public String f69231b;

    /* renamed from: c */
    public String f69232c;

    public C23244a(String name, String url) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Trace traceM43680e = AbstractC22393a.m71379a(C20364a.f59966a).m43680e(name);
        Intrinsics.checkNotNull(traceM43680e);
        m73597b(traceM43680e, "url", url);
        Intrinsics.checkNotNullExpressionValue(traceM43680e, "apply(...)");
        this.f69230a = traceM43680e;
    }

    /* renamed from: a */
    public final void m73596a() {
        String str = this.f69232c;
        if (str != null) {
            this.f69230a.putAttribute("http_status_code", str);
        }
        String str2 = this.f69231b;
        if (str2 != null) {
            this.f69230a.putAttribute("error_code", str2);
        }
        this.f69230a.stop();
    }

    /* renamed from: b */
    public final void m73597b(Trace trace, String str, String str2) {
        if (str2.length() <= 100) {
            trace.putAttribute(str, str2);
            return;
        }
        String strSubstring = str2.substring(0, 97);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        trace.putAttribute(str, strSubstring + "...");
    }

    /* renamed from: c */
    public final void m73598c(Integer num) {
        this.f69231b = (num != null && num.intValue() == -4) ? "ERROR_AUTHENTICATION" : (num != null && num.intValue() == -12) ? "ERROR_BAD_URL" : (num != null && num.intValue() == -6) ? "ERROR_CONNECT" : (num != null && num.intValue() == -11) ? "ERROR_FAILED_SSL_HANDSHAKE" : (num != null && num.intValue() == -13) ? "ERROR_FILE" : (num != null && num.intValue() == -14) ? "ERROR_FILE_NOT_FOUND" : (num != null && num.intValue() == -2) ? "ERROR_HOST_LOOKUP" : (num != null && num.intValue() == -7) ? "ERROR_IO" : (num != null && num.intValue() == -5) ? "ERROR_PROXY_AUTHENTICATION" : (num != null && num.intValue() == -9) ? "ERROR_REDIRECT_LOOP" : (num != null && num.intValue() == -8) ? "ERROR_TIMEOUT" : (num != null && num.intValue() == -15) ? "ERROR_TOO_MANY_REQUESTS" : (num != null && num.intValue() == -1) ? "ERROR_UNKNOWN" : (num != null && num.intValue() == -16) ? "ERROR_UNSAFE_RESOURCE" : (num != null && num.intValue() == -3) ? "ERROR_UNSUPPORTED_AUTH_SCHEME" : (num != null && num.intValue() == -10) ? "ERROR_UNSUPPORTED_SCHEME" : "UNKNOWN_ERROR_CODE";
    }

    /* renamed from: d */
    public final void m73599d(String str) {
        this.f69232c = str;
    }

    /* renamed from: e */
    public final void m73600e() {
        this.f69230a.start();
    }
}
