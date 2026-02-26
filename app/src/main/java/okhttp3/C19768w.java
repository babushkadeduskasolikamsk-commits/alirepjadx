package okhttp3;

import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import hc0.AbstractC15098b;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import okhttp3.AbstractC19771z;
import okhttp3.C19729s;
import okhttp3.C19767v;
import okio.ByteString;
import okio.C19781e;
import okio.InterfaceC19783f;

/* renamed from: okhttp3.w */
/* loaded from: classes6.dex */
public final class C19768w extends AbstractC19771z {

    /* renamed from: f */
    public static final C19767v f58304f;

    /* renamed from: g */
    public static final C19767v f58305g;

    /* renamed from: h */
    public static final C19767v f58306h;

    /* renamed from: i */
    public static final C19767v f58307i;

    /* renamed from: j */
    public static final C19767v f58308j;

    /* renamed from: k */
    public static final byte[] f58309k;

    /* renamed from: l */
    public static final byte[] f58310l;

    /* renamed from: m */
    public static final byte[] f58311m;

    /* renamed from: n */
    public static final b f58312n = new b(null);

    /* renamed from: a */
    public final C19767v f58313a;

    /* renamed from: b */
    public long f58314b;

    /* renamed from: c */
    public final ByteString f58315c;

    /* renamed from: d */
    public final C19767v f58316d;

    /* renamed from: e */
    public final List f58317e;

    /* renamed from: okhttp3.w$a */
    public static final class a {

        /* renamed from: a */
        public final ByteString f58318a;

        /* renamed from: b */
        public C19767v f58319b;

        /* renamed from: c */
        public final List f58320c;

        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: a */
        public final a m63556a(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            m63559d(c.f58321c.m63566b(name, value));
            return this;
        }

        /* renamed from: b */
        public final a m63557b(String name, String str, AbstractC19771z body) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(body, "body");
            m63559d(c.f58321c.m63567c(name, str, body));
            return this;
        }

        /* renamed from: c */
        public final a m63558c(C19729s c19729s, AbstractC19771z body) {
            Intrinsics.checkNotNullParameter(body, "body");
            m63559d(c.f58321c.m63565a(c19729s, body));
            return this;
        }

        /* renamed from: d */
        public final a m63559d(c part) {
            Intrinsics.checkNotNullParameter(part, "part");
            this.f58320c.add(part);
            return this;
        }

        /* renamed from: e */
        public final C19768w m63560e() {
            if (this.f58320c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new C19768w(this.f58318a, this.f58319b, AbstractC15098b.m52745Q(this.f58320c));
        }

        /* renamed from: f */
        public final a m63561f(C19767v type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (Intrinsics.areEqual(type.m63551h(), "multipart")) {
                this.f58319b = type;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }

        public a(String boundary) {
            Intrinsics.checkNotNullParameter(boundary, "boundary");
            this.f58318a = ByteString.INSTANCE.m63698d(boundary);
            this.f58319b = C19768w.f58304f;
            this.f58320c = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i11 & 1) != 0) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "UUID.randomUUID().toString()");
            }
            this(str);
        }
    }

    /* renamed from: okhttp3.w$b */
    public static final class b {
        public b() {
        }

        /* renamed from: a */
        public final void m63562a(StringBuilder appendQuotedString, String key) {
            Intrinsics.checkNotNullParameter(appendQuotedString, "$this$appendQuotedString");
            Intrinsics.checkNotNullParameter(key, "key");
            appendQuotedString.append(Typography.quote);
            int length = key.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = key.charAt(i11);
                if (cCharAt == '\n') {
                    appendQuotedString.append("%0A");
                } else if (cCharAt == '\r') {
                    appendQuotedString.append("%0D");
                } else if (cCharAt != '\"') {
                    appendQuotedString.append(cCharAt);
                } else {
                    appendQuotedString.append("%22");
                }
            }
            appendQuotedString.append(Typography.quote);
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: okhttp3.w$c */
    public static final class c {

        /* renamed from: c */
        public static final a f58321c = new a(null);

        /* renamed from: a */
        public final C19729s f58322a;

        /* renamed from: b */
        public final AbstractC19771z f58323b;

        /* renamed from: okhttp3.w$c$a */
        public static final class a {
            public a() {
            }

            /* renamed from: a */
            public final c m63565a(C19729s c19729s, AbstractC19771z body) {
                Intrinsics.checkNotNullParameter(body, "body");
                DefaultConstructorMarker defaultConstructorMarker = null;
                if (!((c19729s != null ? c19729s.m63262b("Content-Type") : null) == null)) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((c19729s != null ? c19729s.m63262b("Content-Length") : null) == null) {
                    return new c(c19729s, body, defaultConstructorMarker);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            /* renamed from: b */
            public final c m63566b(String name, String value) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(value, "value");
                return m63567c(name, null, AbstractC19771z.a.m63680i(AbstractC19771z.Companion, value, null, 1, null));
            }

            /* renamed from: c */
            public final c m63567c(String name, String str, AbstractC19771z body) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(body, "body");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("form-data; name=");
                b bVar = C19768w.f58312n;
                bVar.m63562a(sb2, name);
                if (str != null) {
                    sb2.append("; filename=");
                    bVar.m63562a(sb2, str);
                }
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                return m63565a(new C19729s.a().m63275f("Content-Disposition", string).m63276g(), body);
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public c(C19729s c19729s, AbstractC19771z abstractC19771z) {
            this.f58322a = c19729s;
            this.f58323b = abstractC19771z;
        }

        /* renamed from: a */
        public final AbstractC19771z m63563a() {
            return this.f58323b;
        }

        /* renamed from: b */
        public final C19729s m63564b() {
            return this.f58322a;
        }

        public /* synthetic */ c(C19729s c19729s, AbstractC19771z abstractC19771z, DefaultConstructorMarker defaultConstructorMarker) {
            this(c19729s, abstractC19771z);
        }
    }

    static {
        C19767v.a aVar = C19767v.f58299g;
        f58304f = aVar.m63552a("multipart/mixed");
        f58305g = aVar.m63552a("multipart/alternative");
        f58306h = aVar.m63552a("multipart/digest");
        f58307i = aVar.m63552a("multipart/parallel");
        f58308j = aVar.m63552a(MimeType.MULTIPART_FORM);
        f58309k = new byte[]{(byte) 58, (byte) 32};
        f58310l = new byte[]{(byte) 13, (byte) 10};
        byte b11 = (byte) 45;
        f58311m = new byte[]{b11, b11};
    }

    public C19768w(ByteString boundaryByteString, C19767v type, List parts) {
        Intrinsics.checkNotNullParameter(boundaryByteString, "boundaryByteString");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.f58315c = boundaryByteString;
        this.f58316d = type;
        this.f58317e = parts;
        this.f58313a = C19767v.f58299g.m63552a(type + "; boundary=" + m63555a());
        this.f58314b = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private final long m63554b(InterfaceC19783f interfaceC19783f, boolean z11) {
        C19781e c19781e;
        if (z11) {
            interfaceC19783f = new C19781e();
            c19781e = interfaceC19783f;
        } else {
            c19781e = 0;
        }
        int size = this.f58317e.size();
        long j11 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = (c) this.f58317e.get(i11);
            C19729s c19729sM63564b = cVar.m63564b();
            AbstractC19771z abstractC19771zM63563a = cVar.m63563a();
            Intrinsics.checkNotNull(interfaceC19783f);
            interfaceC19783f.write(f58311m);
            interfaceC19783f.mo63792M1(this.f58315c);
            interfaceC19783f.write(f58310l);
            if (c19729sM63564b != null) {
                int size2 = c19729sM63564b.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    interfaceC19783f.mo63816f0(c19729sM63564b.m63264f(i12)).write(f58309k).mo63816f0(c19729sM63564b.m63268p(i12)).write(f58310l);
                }
            }
            C19767v c19767vContentType = abstractC19771zM63563a.contentType();
            if (c19767vContentType != null) {
                interfaceC19783f.mo63816f0("Content-Type: ").mo63816f0(c19767vContentType.toString()).write(f58310l);
            }
            long jContentLength = abstractC19771zM63563a.contentLength();
            if (jContentLength != -1) {
                interfaceC19783f.mo63816f0("Content-Length: ").mo63788J0(jContentLength).write(f58310l);
            } else if (z11) {
                Intrinsics.checkNotNull(c19781e);
                c19781e.m63806a();
                return -1L;
            }
            byte[] bArr = f58310l;
            interfaceC19783f.write(bArr);
            if (z11) {
                j11 += jContentLength;
            } else {
                abstractC19771zM63563a.writeTo(interfaceC19783f);
            }
            interfaceC19783f.write(bArr);
        }
        Intrinsics.checkNotNull(interfaceC19783f);
        byte[] bArr2 = f58311m;
        interfaceC19783f.write(bArr2);
        interfaceC19783f.mo63792M1(this.f58315c);
        interfaceC19783f.write(bArr2);
        interfaceC19783f.write(f58310l);
        if (!z11) {
            return j11;
        }
        Intrinsics.checkNotNull(c19781e);
        long size3 = j11 + c19781e.size();
        c19781e.m63806a();
        return size3;
    }

    /* renamed from: a */
    public final String m63555a() {
        return this.f58315c.utf8();
    }

    @Override // okhttp3.AbstractC19771z
    public long contentLength() {
        long j11 = this.f58314b;
        if (j11 != -1) {
            return j11;
        }
        long jM63554b = m63554b(null, true);
        this.f58314b = jM63554b;
        return jM63554b;
    }

    @Override // okhttp3.AbstractC19771z
    public C19767v contentType() {
        return this.f58313a;
    }

    @Override // okhttp3.AbstractC19771z
    public void writeTo(InterfaceC19783f sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        m63554b(sink, false);
    }
}
