package mc0;

import hc0.AbstractC15098b;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.KotlinVersion;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import mc0.C19091b;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;
import okio.C19781e;
import okio.C19804l0;
import okio.InterfaceC19785g;
import okio.InterfaceC19802k0;

/* renamed from: mc0.f */
/* loaded from: classes3.dex */
public final class C19095f implements Closeable {

    /* renamed from: e */
    public static final Logger f55742e;

    /* renamed from: f */
    public static final a f55743f = new a(null);

    /* renamed from: a */
    public final b f55744a;

    /* renamed from: b */
    public final C19091b.a f55745b;

    /* renamed from: c */
    public final InterfaceC19785g f55746c;

    /* renamed from: d */
    public final boolean f55747d;

    /* renamed from: mc0.f$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final Logger m61348a() {
            return C19095f.f55742e;
        }

        /* renamed from: b */
        public final int m61349b(int i11, int i12, int i13) throws IOException {
            if ((i12 & 8) != 0) {
                i11--;
            }
            if (i13 <= i11) {
                return i11 - i13;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i13 + " > remaining length " + i11);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: mc0.f$c */
    public interface c {
        /* renamed from: a */
        void mo61318a(boolean z11, int i11, int i12, List list);

        /* renamed from: b */
        void mo61319b(int i11, long j11);

        /* renamed from: c */
        void mo61320c(int i11, int i12, List list);

        /* renamed from: d */
        void mo61321d();

        /* renamed from: e */
        void mo61322e(boolean z11, int i11, InterfaceC19785g interfaceC19785g, int i12);

        /* renamed from: f */
        void mo61323f(boolean z11, int i11, int i12);

        /* renamed from: g */
        void mo61324g(int i11, int i12, int i13, boolean z11);

        /* renamed from: h */
        void mo61325h(boolean z11, C19100k c19100k);

        /* renamed from: i */
        void mo61326i(int i11, ErrorCode errorCode);

        /* renamed from: j */
        void mo61327j(int i11, ErrorCode errorCode, ByteString byteString);
    }

    static {
        Logger logger = Logger.getLogger(C19092c.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger, "Logger.getLogger(Http2::class.java.name)");
        f55742e = logger;
    }

    public C19095f(InterfaceC19785g source, boolean z11) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f55746c = source;
        this.f55747d = z11;
        b bVar = new b(source);
        this.f55744a = bVar;
        this.f55745b = new C19091b.a(bVar, 4096, 0, 4, null);
    }

    /* renamed from: E */
    public final void m61335E(c cVar, int i11, int i12, int i13) throws IOException {
        if (i11 != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i11);
        }
        long jM52756d = AbstractC15098b.m52756d(this.f55746c.readInt(), 2147483647L);
        if (jM52756d == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        cVar.mo61319b(i13, jM52756d);
    }

    /* renamed from: b */
    public final boolean m61336b(boolean z11, c handler) throws IOException {
        Intrinsics.checkNotNullParameter(handler, "handler");
        try {
            this.f55746c.mo63786I0(9L);
            int iM52737I = AbstractC15098b.m52737I(this.f55746c);
            if (iM52737I > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iM52737I);
            }
            int iM52754b = AbstractC15098b.m52754b(this.f55746c.readByte(), KotlinVersion.MAX_COMPONENT_VALUE);
            int iM52754b2 = AbstractC15098b.m52754b(this.f55746c.readByte(), KotlinVersion.MAX_COMPONENT_VALUE);
            int i11 = this.f55746c.readInt() & Integer.MAX_VALUE;
            Logger logger = f55742e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C19092c.f55624e.m61248c(true, i11, iM52737I, iM52754b, iM52754b2));
            }
            if (z11 && iM52754b != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + C19092c.f55624e.m61247b(iM52754b));
            }
            switch (iM52754b) {
                case 0:
                    m61338e(handler, iM52737I, iM52754b2, i11);
                    return true;
                case 1:
                    m61341i(handler, iM52737I, iM52754b2, i11);
                    return true;
                case 2:
                    m61344m(handler, iM52737I, iM52754b2, i11);
                    return true;
                case 3:
                    m61346s(handler, iM52737I, iM52754b2, i11);
                    return true;
                case 4:
                    m61347t(handler, iM52737I, iM52754b2, i11);
                    return true;
                case 5:
                    m61345n(handler, iM52737I, iM52754b2, i11);
                    return true;
                case 6:
                    m61342j(handler, iM52737I, iM52754b2, i11);
                    return true;
                case 7:
                    m61339g(handler, iM52737I, iM52754b2, i11);
                    return true;
                case 8:
                    m61335E(handler, iM52737I, iM52754b2, i11);
                    return true;
                default:
                    this.f55746c.skip(iM52737I);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public final void m61337c(c handler) throws IOException {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (this.f55747d) {
            if (!m61336b(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        InterfaceC19785g interfaceC19785g = this.f55746c;
        ByteString byteString = C19092c.f55620a;
        ByteString byteStringMo63796P0 = interfaceC19785g.mo63796P0(byteString.size());
        Logger logger = f55742e;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(AbstractC15098b.m52769q("<< CONNECTION " + byteStringMo63796P0.hex(), new Object[0]));
        }
        if (Intrinsics.areEqual(byteString, byteStringMo63796P0)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + byteStringMo63796P0.utf8());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f55746c.close();
    }

    /* renamed from: e */
    public final void m61338e(c cVar, int i11, int i12, int i13) throws IOException {
        if (i13 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z11 = (i12 & 1) != 0;
        if ((i12 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iM52754b = (i12 & 8) != 0 ? AbstractC15098b.m52754b(this.f55746c.readByte(), KotlinVersion.MAX_COMPONENT_VALUE) : 0;
        cVar.mo61322e(z11, i13, this.f55746c, f55743f.m61349b(i11, i12, iM52754b));
        this.f55746c.skip(iM52754b);
    }

    /* renamed from: g */
    public final void m61339g(c cVar, int i11, int i12, int i13) throws IOException {
        if (i11 < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i11);
        }
        if (i13 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i14 = this.f55746c.readInt();
        int i15 = this.f55746c.readInt();
        int i16 = i11 - 8;
        ErrorCode errorCodeM63160a = ErrorCode.INSTANCE.m63160a(i15);
        if (errorCodeM63160a == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + i15);
        }
        ByteString byteStringMo63796P0 = ByteString.EMPTY;
        if (i16 > 0) {
            byteStringMo63796P0 = this.f55746c.mo63796P0(i16);
        }
        cVar.mo61327j(i14, errorCodeM63160a, byteStringMo63796P0);
    }

    /* renamed from: h */
    public final List m61340h(int i11, int i12, int i13, int i14) throws IOException {
        this.f55744a.m61353e(i11);
        b bVar = this.f55744a;
        bVar.m61354g(bVar.m61350a());
        this.f55744a.m61355h(i12);
        this.f55744a.m61352c(i13);
        this.f55744a.m61356i(i14);
        this.f55745b.m61231k();
        return this.f55745b.m61225e();
    }

    /* renamed from: i */
    public final void m61341i(c cVar, int i11, int i12, int i13) throws IOException {
        if (i13 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z11 = (i12 & 1) != 0;
        int iM52754b = (i12 & 8) != 0 ? AbstractC15098b.m52754b(this.f55746c.readByte(), KotlinVersion.MAX_COMPONENT_VALUE) : 0;
        if ((i12 & 32) != 0) {
            m61343k(cVar, i13);
            i11 -= 5;
        }
        cVar.mo61318a(z11, i13, -1, m61340h(f55743f.m61349b(i11, i12, iM52754b), iM52754b, i12, i13));
    }

    /* renamed from: j */
    public final void m61342j(c cVar, int i11, int i12, int i13) throws IOException {
        if (i11 != 8) {
            throw new IOException("TYPE_PING length != 8: " + i11);
        }
        if (i13 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        cVar.mo61323f((i12 & 1) != 0, this.f55746c.readInt(), this.f55746c.readInt());
    }

    /* renamed from: k */
    public final void m61343k(c cVar, int i11) {
        int i12 = this.f55746c.readInt();
        cVar.mo61324g(i11, i12 & Integer.MAX_VALUE, AbstractC15098b.m52754b(this.f55746c.readByte(), KotlinVersion.MAX_COMPONENT_VALUE) + 1, (i12 & ((int) 2147483648L)) != 0);
    }

    /* renamed from: m */
    public final void m61344m(c cVar, int i11, int i12, int i13) throws IOException {
        if (i11 == 5) {
            if (i13 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            m61343k(cVar, i13);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i11 + " != 5");
        }
    }

    /* renamed from: n */
    public final void m61345n(c cVar, int i11, int i12, int i13) throws IOException {
        if (i13 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iM52754b = (i12 & 8) != 0 ? AbstractC15098b.m52754b(this.f55746c.readByte(), KotlinVersion.MAX_COMPONENT_VALUE) : 0;
        cVar.mo61320c(i13, this.f55746c.readInt() & Integer.MAX_VALUE, m61340h(f55743f.m61349b(i11 - 4, i12, iM52754b), iM52754b, i12, i13));
    }

    /* renamed from: s */
    public final void m61346s(c cVar, int i11, int i12, int i13) throws IOException {
        if (i11 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i11 + " != 4");
        }
        if (i13 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i14 = this.f55746c.readInt();
        ErrorCode errorCodeM63160a = ErrorCode.INSTANCE.m63160a(i14);
        if (errorCodeM63160a != null) {
            cVar.mo61326i(i13, errorCodeM63160a);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + i14);
    }

    /* renamed from: t */
    public final void m61347t(c cVar, int i11, int i12, int i13) throws IOException {
        int i14;
        if (i13 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i12 & 1) != 0) {
            if (i11 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            cVar.mo61321d();
            return;
        }
        if (i11 % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i11);
        }
        C19100k c19100k = new C19100k();
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, i11), 6);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if (step < 0 ? first >= last : first <= last) {
            while (true) {
                int iM52755c = AbstractC15098b.m52755c(this.f55746c.readShort(), 65535);
                i14 = this.f55746c.readInt();
                if (iM52755c != 2) {
                    if (iM52755c == 3) {
                        iM52755c = 4;
                    } else if (iM52755c != 4) {
                        if (iM52755c == 5 && (i14 < 16384 || i14 > 16777215)) {
                            break;
                        }
                    } else {
                        if (i14 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iM52755c = 7;
                    }
                } else if (i14 != 0 && i14 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                c19100k.m61432h(iM52755c, i14);
                if (first == last) {
                    break;
                } else {
                    first += step;
                }
            }
            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + i14);
        }
        cVar.mo61325h(false, c19100k);
    }

    /* renamed from: mc0.f$b */
    public static final class b implements InterfaceC19802k0 {

        /* renamed from: a */
        public int f55748a;

        /* renamed from: b */
        public int f55749b;

        /* renamed from: c */
        public int f55750c;

        /* renamed from: d */
        public int f55751d;

        /* renamed from: e */
        public int f55752e;

        /* renamed from: f */
        public final InterfaceC19785g f55753f;

        public b(InterfaceC19785g source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.f55753f = source;
        }

        @Override // okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e sink, long j11) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            while (true) {
                int i11 = this.f55751d;
                if (i11 != 0) {
                    long jMo16137Q1 = this.f55753f.mo16137Q1(sink, Math.min(j11, i11));
                    if (jMo16137Q1 == -1) {
                        return -1L;
                    }
                    this.f55751d -= (int) jMo16137Q1;
                    return jMo16137Q1;
                }
                this.f55753f.skip(this.f55752e);
                this.f55752e = 0;
                if ((this.f55749b & 4) != 0) {
                    return -1L;
                }
                m61351b();
            }
        }

        /* renamed from: a */
        public final int m61350a() {
            return this.f55751d;
        }

        /* renamed from: b */
        public final void m61351b() throws IOException {
            int i11 = this.f55750c;
            int iM52737I = AbstractC15098b.m52737I(this.f55753f);
            this.f55751d = iM52737I;
            this.f55748a = iM52737I;
            int iM52754b = AbstractC15098b.m52754b(this.f55753f.readByte(), KotlinVersion.MAX_COMPONENT_VALUE);
            this.f55749b = AbstractC15098b.m52754b(this.f55753f.readByte(), KotlinVersion.MAX_COMPONENT_VALUE);
            a aVar = C19095f.f55743f;
            if (aVar.m61348a().isLoggable(Level.FINE)) {
                aVar.m61348a().fine(C19092c.f55624e.m61248c(true, this.f55750c, this.f55748a, iM52754b, this.f55749b));
            }
            int i12 = this.f55753f.readInt() & Integer.MAX_VALUE;
            this.f55750c = i12;
            if (iM52754b == 9) {
                if (i12 != i11) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iM52754b + " != TYPE_CONTINUATION");
            }
        }

        /* renamed from: c */
        public final void m61352c(int i11) {
            this.f55749b = i11;
        }

        /* renamed from: e */
        public final void m61353e(int i11) {
            this.f55751d = i11;
        }

        /* renamed from: g */
        public final void m61354g(int i11) {
            this.f55748a = i11;
        }

        /* renamed from: h */
        public final void m61355h(int i11) {
            this.f55752e = i11;
        }

        /* renamed from: i */
        public final void m61356i(int i11) {
            this.f55750c = i11;
        }

        @Override // okio.InterfaceC19802k0
        /* renamed from: o */
        public C19804l0 mo60810o() {
            return this.f55753f.mo60810o();
        }

        @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
