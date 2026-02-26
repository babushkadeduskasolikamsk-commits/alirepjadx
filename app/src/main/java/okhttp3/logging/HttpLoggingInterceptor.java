package okhttp3.logging;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kc0.AbstractC17734e;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.p369io.CloseableKt;
import kotlin.text.StringsKt;
import okhttp3.AbstractC19689b0;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19729s;
import okhttp3.C19767v;
import okhttp3.C19770y;
import okhttp3.InterfaceC19697i;
import okhttp3.InterfaceC19766u;
import okio.C19781e;
import okio.C19811q;
import okio.InterfaceC19785g;
import sc0.AbstractC21509a;

/* loaded from: classes6.dex */
public final class HttpLoggingInterceptor implements InterfaceC19766u {

    /* renamed from: a */
    public volatile Set f58134a;

    /* renamed from: b */
    public volatile Level f58135b;

    /* renamed from: c */
    public final InterfaceC19722a f58136c;

    @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Level;", "", "(Ljava/lang/String;I)V", "NONE", "BASIC", "HEADERS", "BODY", "okhttp-logging-interceptor"}, m57992k = 1, m57993mv = {1, 4, 0})
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* renamed from: okhttp3.logging.HttpLoggingInterceptor$a */
    public interface InterfaceC19722a {
        void log(String str);
    }

    public HttpLoggingInterceptor(InterfaceC19722a logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f58136c = logger;
        this.f58134a = SetsKt.emptySet();
        this.f58135b = Level.NONE;
    }

    /* renamed from: a */
    public final boolean m63213a(C19729s c19729s) {
        String strM63262b = c19729s.m63262b("Content-Encoding");
        return (strM63262b == null || StringsKt.equals(strM63262b, "identity", true) || StringsKt.equals(strM63262b, "gzip", true)) ? false : true;
    }

    /* renamed from: b */
    public final void m63214b(Level level) {
        Intrinsics.checkNotNullParameter(level, "<set-?>");
        this.f58135b = level;
    }

    /* renamed from: c */
    public final void m63215c(C19729s c19729s, int i11) {
        String strM63268p = this.f58134a.contains(c19729s.m63264f(i11)) ? "██" : c19729s.m63268p(i11);
        this.f58136c.log(c19729s.m63264f(i11) + ": " + strM63268p);
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) throws Exception {
        long j11;
        char c11;
        AbstractC19689b0 abstractC19689b0;
        boolean z11;
        String string;
        Charset UTF_8;
        Charset UTF_82;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Level level = this.f58135b;
        C19770y c19770yMo57731b = chain.mo57731b();
        if (level == Level.NONE) {
            return chain.mo57730a(c19770yMo57731b);
        }
        boolean z12 = level == Level.BODY;
        boolean z13 = z12 || level == Level.HEADERS;
        AbstractC19771z abstractC19771zM63655a = c19770yMo57731b.m63655a();
        InterfaceC19697i interfaceC19697iMo57732c = chain.mo57732c();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--> ");
        sb2.append(c19770yMo57731b.m63662h());
        sb2.append(' ');
        sb2.append(c19770yMo57731b.m63666l());
        sb2.append(interfaceC19697iMo57732c != null ? " " + interfaceC19697iMo57732c.mo62968a() : "");
        String string2 = sb2.toString();
        if (!z13 && abstractC19771zM63655a != null) {
            string2 = string2 + " (" + abstractC19771zM63655a.contentLength() + "-byte body)";
        }
        this.f58136c.log(string2);
        if (z13) {
            C19729s c19729sM63660f = c19770yMo57731b.m63660f();
            j11 = -1;
            if (abstractC19771zM63655a != null) {
                C19767v c19767vContentType = abstractC19771zM63655a.contentType();
                if (c19767vContentType == null || c19729sM63660f.m63262b("Content-Type") != null) {
                    c11 = ' ';
                } else {
                    InterfaceC19722a interfaceC19722a = this.f58136c;
                    StringBuilder sb3 = new StringBuilder();
                    c11 = ' ';
                    sb3.append("Content-Type: ");
                    sb3.append(c19767vContentType);
                    interfaceC19722a.log(sb3.toString());
                }
                if (abstractC19771zM63655a.contentLength() != -1 && c19729sM63660f.m63262b("Content-Length") == null) {
                    this.f58136c.log("Content-Length: " + abstractC19771zM63655a.contentLength());
                }
            } else {
                c11 = ' ';
            }
            int size = c19729sM63660f.size();
            for (int i11 = 0; i11 < size; i11++) {
                m63215c(c19729sM63660f, i11);
            }
            if (!z12 || abstractC19771zM63655a == null) {
                this.f58136c.log("--> END " + c19770yMo57731b.m63662h());
            } else if (m63213a(c19770yMo57731b.m63660f())) {
                this.f58136c.log("--> END " + c19770yMo57731b.m63662h() + " (encoded body omitted)");
            } else if (abstractC19771zM63655a.isDuplex()) {
                this.f58136c.log("--> END " + c19770yMo57731b.m63662h() + " (duplex request body omitted)");
            } else if (abstractC19771zM63655a.isOneShot()) {
                this.f58136c.log("--> END " + c19770yMo57731b.m63662h() + " (one-shot body omitted)");
            } else {
                C19781e c19781e = new C19781e();
                abstractC19771zM63655a.writeTo(c19781e);
                C19767v c19767vContentType2 = abstractC19771zM63655a.contentType();
                if (c19767vContentType2 == null || (UTF_82 = c19767vContentType2.m63549c(StandardCharsets.UTF_8)) == null) {
                    UTF_82 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(UTF_82, "UTF_8");
                }
                this.f58136c.log("");
                if (AbstractC21509a.m69036a(c19781e)) {
                    this.f58136c.log(c19781e.mo63835t1(UTF_82));
                    this.f58136c.log("--> END " + c19770yMo57731b.m63662h() + " (" + abstractC19771zM63655a.contentLength() + "-byte body)");
                } else {
                    this.f58136c.log("--> END " + c19770yMo57731b.m63662h() + " (binary " + abstractC19771zM63655a.contentLength() + "-byte body omitted)");
                }
            }
        } else {
            j11 = -1;
            c11 = ' ';
        }
        long jNanoTime = System.nanoTime();
        try {
            C19687a0 c19687a0Mo57730a = chain.mo57730a(c19770yMo57731b);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            AbstractC19689b0 abstractC19689b0M62859a = c19687a0Mo57730a.m62859a();
            Intrinsics.checkNotNull(abstractC19689b0M62859a);
            long jMo29879g = abstractC19689b0M62859a.mo29879g();
            String str = jMo29879g != j11 ? jMo29879g + "-byte" : "unknown-length";
            InterfaceC19722a interfaceC19722a2 = this.f58136c;
            StringBuilder sb4 = new StringBuilder();
            boolean z14 = z13;
            sb4.append("<-- ");
            sb4.append(c19687a0Mo57730a.m62863g());
            if (c19687a0Mo57730a.m62869s().length() == 0) {
                abstractC19689b0 = abstractC19689b0M62859a;
                z11 = z12;
                string = "";
            } else {
                String strM62869s = c19687a0Mo57730a.m62869s();
                abstractC19689b0 = abstractC19689b0M62859a;
                StringBuilder sb5 = new StringBuilder();
                z11 = z12;
                sb5.append(String.valueOf(c11));
                sb5.append(strM62869s);
                string = sb5.toString();
            }
            sb4.append(string);
            sb4.append(' ');
            sb4.append(c19687a0Mo57730a.m62857S().m63666l());
            sb4.append(" (");
            sb4.append(millis);
            sb4.append("ms");
            sb4.append(z14 ? "" : AVFSCacheConstants.COMMA_SEP + str + " body");
            sb4.append(')');
            interfaceC19722a2.log(sb4.toString());
            if (z14) {
                C19729s c19729sM62868n = c19687a0Mo57730a.m62868n();
                int size2 = c19729sM62868n.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    m63215c(c19729sM62868n, i12);
                }
                if (z11 && AbstractC17734e.m57717b(c19687a0Mo57730a)) {
                    if (m63213a(c19687a0Mo57730a.m62868n())) {
                        this.f58136c.log("<-- END HTTP (encoded body omitted)");
                        return c19687a0Mo57730a;
                    }
                    InterfaceC19785g interfaceC19785gMo29881j = abstractC19689b0.mo29881j();
                    interfaceC19785gMo29881j.request(LongCompanionObject.MAX_VALUE);
                    C19781e c19781eMo63815f = interfaceC19785gMo29881j.mo63815f();
                    Long l11 = null;
                    if (StringsKt.equals("gzip", c19729sM62868n.m63262b("Content-Encoding"), true)) {
                        Long lValueOf = Long.valueOf(c19781eMo63815f.size());
                        C19811q c19811q = new C19811q(c19781eMo63815f.clone());
                        try {
                            c19781eMo63815f = new C19781e();
                            c19781eMo63815f.mo63828o0(c19811q);
                            CloseableKt.closeFinally(c19811q, null);
                            l11 = lValueOf;
                        } finally {
                        }
                    }
                    C19767v c19767vMo29880h = abstractC19689b0.mo29880h();
                    if (c19767vMo29880h == null || (UTF_8 = c19767vMo29880h.m63549c(StandardCharsets.UTF_8)) == null) {
                        UTF_8 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                    }
                    if (!AbstractC21509a.m69036a(c19781eMo63815f)) {
                        this.f58136c.log("");
                        this.f58136c.log("<-- END HTTP (binary " + c19781eMo63815f.size() + "-byte body omitted)");
                        return c19687a0Mo57730a;
                    }
                    if (jMo29879g != 0) {
                        this.f58136c.log("");
                        this.f58136c.log(c19781eMo63815f.clone().mo63835t1(UTF_8));
                    }
                    if (l11 == null) {
                        this.f58136c.log("<-- END HTTP (" + c19781eMo63815f.size() + "-byte body)");
                        return c19687a0Mo57730a;
                    }
                    this.f58136c.log("<-- END HTTP (" + c19781eMo63815f.size() + "-byte, " + l11 + "-gzipped-byte body)");
                    return c19687a0Mo57730a;
                }
                this.f58136c.log("<-- END HTTP");
            }
            return c19687a0Mo57730a;
        } catch (Exception e11) {
            this.f58136c.log("<-- HTTP FAILED: " + e11);
            throw e11;
        }
    }
}
