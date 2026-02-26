package okhttp3;

import hc0.AbstractC15098b;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;
import kotlin.text.Charsets;
import okio.C19781e;
import okio.InterfaceC19785g;

/* renamed from: okhttp3.b0 */
/* loaded from: classes3.dex */
public abstract class AbstractC19689b0 implements Closeable {

    /* renamed from: b */
    public static final b f57722b = new b(null);

    /* renamed from: a */
    public Reader f57723a;

    /* renamed from: okhttp3.b0$a */
    /* loaded from: classes6.dex */
    public static final class a extends Reader {

        /* renamed from: a */
        public boolean f57724a;

        /* renamed from: b */
        public Reader f57725b;

        /* renamed from: c */
        public final InterfaceC19785g f57726c;

        /* renamed from: d */
        public final Charset f57727d;

        public a(InterfaceC19785g source, Charset charset) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(charset, "charset");
            this.f57726c = source;
            this.f57727d = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f57724a = true;
            Reader reader = this.f57725b;
            if (reader != null) {
                reader.close();
            } else {
                this.f57726c.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cbuf, int i11, int i12) throws IOException {
            Intrinsics.checkNotNullParameter(cbuf, "cbuf");
            if (this.f57724a) {
                throw new IOException("Stream closed");
            }
            Reader inputStreamReader = this.f57725b;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.f57726c.mo63812c2(), AbstractC15098b.m52735G(this.f57726c, this.f57727d));
                this.f57725b = inputStreamReader;
            }
            return inputStreamReader.read(cbuf, i11, i12);
        }
    }

    /* renamed from: okhttp3.b0$b */
    public static final class b {

        /* renamed from: okhttp3.b0$b$a */
        public static final class a extends AbstractC19689b0 {

            /* renamed from: c */
            public final /* synthetic */ InterfaceC19785g f57728c;

            /* renamed from: d */
            public final /* synthetic */ C19767v f57729d;

            /* renamed from: e */
            public final /* synthetic */ long f57730e;

            public a(InterfaceC19785g interfaceC19785g, C19767v c19767v, long j11) {
                this.f57728c = interfaceC19785g;
                this.f57729d = c19767v;
                this.f57730e = j11;
            }

            @Override // okhttp3.AbstractC19689b0
            /* renamed from: g */
            public long mo29879g() {
                return this.f57730e;
            }

            @Override // okhttp3.AbstractC19689b0
            /* renamed from: h */
            public C19767v mo29880h() {
                return this.f57729d;
            }

            @Override // okhttp3.AbstractC19689b0
            /* renamed from: j */
            public InterfaceC19785g mo29881j() {
                return this.f57728c;
            }
        }

        public b() {
        }

        /* renamed from: e */
        public static /* synthetic */ AbstractC19689b0 m62896e(b bVar, byte[] bArr, C19767v c19767v, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                c19767v = null;
            }
            return bVar.m62900d(bArr, c19767v);
        }

        /* renamed from: a */
        public final AbstractC19689b0 m62897a(String toResponseBody, C19767v c19767v) {
            Intrinsics.checkNotNullParameter(toResponseBody, "$this$toResponseBody");
            Charset charset = Charsets.UTF_8;
            if (c19767v != null) {
                Charset charsetM63546d = C19767v.m63546d(c19767v, null, 1, null);
                if (charsetM63546d == null) {
                    c19767v = C19767v.f58299g.m63553b(c19767v + "; charset=utf-8");
                } else {
                    charset = charsetM63546d;
                }
            }
            C19781e c19781eM63827n1 = new C19781e().mo63841z1(toResponseBody, charset);
            return m62899c(c19781eM63827n1, c19767v, c19781eM63827n1.size());
        }

        /* renamed from: b */
        public final AbstractC19689b0 m62898b(C19767v c19767v, long j11, InterfaceC19785g content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return m62899c(content, c19767v, j11);
        }

        /* renamed from: c */
        public final AbstractC19689b0 m62899c(InterfaceC19785g asResponseBody, C19767v c19767v, long j11) {
            Intrinsics.checkNotNullParameter(asResponseBody, "$this$asResponseBody");
            return new a(asResponseBody, c19767v, j11);
        }

        /* renamed from: d */
        public final AbstractC19689b0 m62900d(byte[] toResponseBody, C19767v c19767v) {
            Intrinsics.checkNotNullParameter(toResponseBody, "$this$toResponseBody");
            return m62899c(new C19781e().write(toResponseBody), c19767v, toResponseBody.length);
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: i */
    public static final AbstractC19689b0 m62890i(C19767v c19767v, long j11, InterfaceC19785g interfaceC19785g) {
        return f57722b.m62898b(c19767v, j11, interfaceC19785g);
    }

    /* renamed from: a */
    public final InputStream m62891a() {
        return mo29881j().mo63812c2();
    }

    /* renamed from: b */
    public final byte[] m62892b() throws IOException {
        long jMo29879g = mo29879g();
        if (jMo29879g > Integer.MAX_VALUE) {
            throw new IOException("Cannot buffer entire body for content length: " + jMo29879g);
        }
        InterfaceC19785g interfaceC19785gMo29881j = mo29881j();
        try {
            byte[] bArrMo63807a1 = interfaceC19785gMo29881j.mo63807a1();
            CloseableKt.closeFinally(interfaceC19785gMo29881j, null);
            int length = bArrMo63807a1.length;
            if (jMo29879g == -1 || jMo29879g == length) {
                return bArrMo63807a1;
            }
            throw new IOException("Content-Length (" + jMo29879g + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    /* renamed from: c */
    public final Reader m62893c() {
        Reader reader = this.f57723a;
        if (reader != null) {
            return reader;
        }
        a aVar = new a(mo29881j(), m62894e());
        this.f57723a = aVar;
        return aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC15098b.m52762j(mo29881j());
    }

    /* renamed from: e */
    public final Charset m62894e() {
        Charset charsetM63549c;
        C19767v c19767vMo29880h = mo29880h();
        return (c19767vMo29880h == null || (charsetM63549c = c19767vMo29880h.m63549c(Charsets.UTF_8)) == null) ? Charsets.UTF_8 : charsetM63549c;
    }

    /* renamed from: g */
    public abstract long mo29879g();

    /* renamed from: h */
    public abstract C19767v mo29880h();

    /* renamed from: j */
    public abstract InterfaceC19785g mo29881j();

    /* renamed from: k */
    public final String m62895k() {
        InterfaceC19785g interfaceC19785gMo29881j = mo29881j();
        try {
            String strMo63835t1 = interfaceC19785gMo29881j.mo63835t1(AbstractC15098b.m52735G(interfaceC19785gMo29881j, m62894e()));
            CloseableKt.closeFinally(interfaceC19785gMo29881j, null);
            return strMo63835t1;
        } finally {
        }
    }
}
