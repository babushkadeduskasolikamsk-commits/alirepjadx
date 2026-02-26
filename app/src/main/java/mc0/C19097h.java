package mc0;

import hc0.AbstractC15098b;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.KotlinVersion;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mc0.C19091b;
import okhttp3.internal.http2.ErrorCode;
import okio.C19781e;
import okio.InterfaceC19783f;

/* renamed from: mc0.h */
/* loaded from: classes3.dex */
public final class C19097h implements Closeable {

    /* renamed from: a */
    public final C19781e f55784a;

    /* renamed from: b */
    public int f55785b;

    /* renamed from: c */
    public boolean f55786c;

    /* renamed from: d */
    public final C19091b.b f55787d;

    /* renamed from: e */
    public final InterfaceC19783f f55788e;

    /* renamed from: f */
    public final boolean f55789f;

    /* renamed from: h */
    public static final a f55783h = new a(null);

    /* renamed from: g */
    public static final Logger f55782g = Logger.getLogger(C19092c.class.getName());

    /* renamed from: mc0.h$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C19097h(InterfaceC19783f sink, boolean z11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f55788e = sink;
        this.f55789f = z11;
        C19781e c19781e = new C19781e();
        this.f55784a = c19781e;
        this.f55785b = 16384;
        this.f55787d = new C19091b.b(0, false, c19781e, 3, null);
    }

    /* renamed from: E */
    public final void m61400E(int i11, long j11) {
        while (j11 > 0) {
            long jMin = Math.min(this.f55785b, j11);
            j11 -= jMin;
            m61405g(i11, (int) jMin, 9, j11 == 0 ? 4 : 0);
            this.f55788e.mo16242l0(this.f55784a, jMin);
        }
    }

    /* renamed from: a */
    public final synchronized void m61401a(C19100k peerSettings) {
        try {
            Intrinsics.checkNotNullParameter(peerSettings, "peerSettings");
            if (this.f55786c) {
                throw new IOException("closed");
            }
            this.f55785b = peerSettings.m61429e(this.f55785b);
            if (peerSettings.m61426b() != -1) {
                this.f55787d.m61242e(peerSettings.m61426b());
            }
            m61405g(0, 0, 4, 1);
            this.f55788e.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public final synchronized void m61402b() {
        try {
            if (this.f55786c) {
                throw new IOException("closed");
            }
            if (this.f55789f) {
                Logger logger = f55782g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(AbstractC15098b.m52769q(">> CONNECTION " + C19092c.f55620a.hex(), new Object[0]));
                }
                this.f55788e.mo63792M1(C19092c.f55620a);
                this.f55788e.flush();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public final synchronized void m61403c(boolean z11, int i11, C19781e c19781e, int i12) {
        if (this.f55786c) {
            throw new IOException("closed");
        }
        m61404e(i11, z11 ? 1 : 0, c19781e, i12);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f55786c = true;
        this.f55788e.close();
    }

    /* renamed from: e */
    public final void m61404e(int i11, int i12, C19781e c19781e, int i13) {
        m61405g(i11, i13, 0, i12);
        if (i13 > 0) {
            InterfaceC19783f interfaceC19783f = this.f55788e;
            Intrinsics.checkNotNull(c19781e);
            interfaceC19783f.mo16242l0(c19781e, i13);
        }
    }

    public final synchronized void flush() {
        if (this.f55786c) {
            throw new IOException("closed");
        }
        this.f55788e.flush();
    }

    /* renamed from: g */
    public final void m61405g(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        Logger logger = f55782g;
        if (logger.isLoggable(Level.FINE)) {
            i15 = i11;
            i16 = i12;
            i17 = i13;
            i18 = i14;
            logger.fine(C19092c.f55624e.m61248c(false, i15, i16, i17, i18));
        } else {
            i15 = i11;
            i16 = i12;
            i17 = i13;
            i18 = i14;
        }
        if (!(i16 <= this.f55785b)) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f55785b + ": " + i16).toString());
        }
        if (!((((int) 2147483648L) & i15) == 0)) {
            throw new IllegalArgumentException(("reserved bit set: " + i15).toString());
        }
        AbstractC15098b.m52752X(this.f55788e, i16);
        this.f55788e.writeByte(i17 & KotlinVersion.MAX_COMPONENT_VALUE);
        this.f55788e.writeByte(i18 & KotlinVersion.MAX_COMPONENT_VALUE);
        this.f55788e.writeInt(Integer.MAX_VALUE & i15);
    }

    /* renamed from: h */
    public final synchronized void m61406h(int i11, ErrorCode errorCode, byte[] debugData) {
        try {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(debugData, "debugData");
            if (this.f55786c) {
                throw new IOException("closed");
            }
            boolean z11 = true;
            if (!(errorCode.getHttpCode() != -1)) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            m61405g(0, debugData.length + 8, 7, 0);
            this.f55788e.writeInt(i11);
            this.f55788e.writeInt(errorCode.getHttpCode());
            if (debugData.length != 0) {
                z11 = false;
            }
            if (!z11) {
                this.f55788e.write(debugData);
            }
            this.f55788e.flush();
        } finally {
        }
    }

    /* renamed from: i */
    public final synchronized void m61407i(boolean z11, int i11, List headerBlock) {
        Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
        if (this.f55786c) {
            throw new IOException("closed");
        }
        this.f55787d.m61244g(headerBlock);
        long size = this.f55784a.size();
        long jMin = Math.min(this.f55785b, size);
        int i12 = size == jMin ? 4 : 0;
        if (z11) {
            i12 |= 1;
        }
        m61405g(i11, (int) jMin, 1, i12);
        this.f55788e.mo16242l0(this.f55784a, jMin);
        if (size > jMin) {
            m61400E(i11, size - jMin);
        }
    }

    /* renamed from: j */
    public final int m61408j() {
        return this.f55785b;
    }

    /* renamed from: k */
    public final synchronized void m61409k(boolean z11, int i11, int i12) {
        if (this.f55786c) {
            throw new IOException("closed");
        }
        m61405g(0, 8, 6, z11 ? 1 : 0);
        this.f55788e.writeInt(i11);
        this.f55788e.writeInt(i12);
        this.f55788e.flush();
    }

    /* renamed from: m */
    public final synchronized void m61410m(int i11, int i12, List requestHeaders) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        if (this.f55786c) {
            throw new IOException("closed");
        }
        this.f55787d.m61244g(requestHeaders);
        long size = this.f55784a.size();
        int iMin = (int) Math.min(this.f55785b - 4, size);
        long j11 = iMin;
        m61405g(i11, iMin + 4, 5, size == j11 ? 4 : 0);
        this.f55788e.writeInt(i12 & Integer.MAX_VALUE);
        this.f55788e.mo16242l0(this.f55784a, j11);
        if (size > j11) {
            m61400E(i11, size - j11);
        }
    }

    /* renamed from: n */
    public final synchronized void m61411n(int i11, ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (this.f55786c) {
            throw new IOException("closed");
        }
        if (!(errorCode.getHttpCode() != -1)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        m61405g(i11, 4, 3, 0);
        this.f55788e.writeInt(errorCode.getHttpCode());
        this.f55788e.flush();
    }

    /* renamed from: s */
    public final synchronized void m61412s(C19100k settings) {
        try {
            Intrinsics.checkNotNullParameter(settings, "settings");
            if (this.f55786c) {
                throw new IOException("closed");
            }
            int i11 = 0;
            m61405g(0, settings.m61433i() * 6, 4, 0);
            while (i11 < 10) {
                if (settings.m61430f(i11)) {
                    this.f55788e.writeShort(i11 != 4 ? i11 != 7 ? i11 : 4 : 3);
                    this.f55788e.writeInt(settings.m61425a(i11));
                }
                i11++;
            }
            this.f55788e.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: t */
    public final synchronized void m61413t(int i11, long j11) {
        if (this.f55786c) {
            throw new IOException("closed");
        }
        if (!(j11 != 0 && j11 <= 2147483647L)) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j11).toString());
        }
        m61405g(i11, 4, 8, 0);
        this.f55788e.writeInt((int) j11);
        this.f55788e.flush();
    }
}
