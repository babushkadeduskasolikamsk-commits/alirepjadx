package okhttp3.tls.internal.der;

import java.math.BigInteger;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import kotlin.UByte;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC19807n;
import okio.AbstractC19818x;
import okio.ByteString;
import okio.C19781e;
import okio.InterfaceC19785g;
import okio.InterfaceC19802k0;

/* renamed from: okhttp3.tls.internal.der.i */
/* loaded from: classes6.dex */
public final class C19759i {

    /* renamed from: a */
    public final b f58265a;

    /* renamed from: b */
    public final InterfaceC19785g f58266b;

    /* renamed from: c */
    public long f58267c;

    /* renamed from: d */
    public final List f58268d;

    /* renamed from: e */
    public final List f58269e;

    /* renamed from: f */
    public boolean f58270f;

    /* renamed from: g */
    public C19758h f58271g;

    /* renamed from: i */
    public static final a f58264i = new a(null);

    /* renamed from: h */
    public static final C19758h f58263h = new C19758h(0, 0, false, -1);

    /* renamed from: okhttp3.tls.internal.der.i$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: okhttp3.tls.internal.der.i$b */
    public static final class b extends AbstractC19807n {

        /* renamed from: b */
        public long f58272b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC19802k0 source) {
            super(source);
            Intrinsics.checkNotNullParameter(source, "source");
        }

        @Override // okio.AbstractC19807n, okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e sink, long j11) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            long jMo16137Q1 = m63985a().mo16137Q1(sink, j11);
            if (jMo16137Q1 == -1) {
                return -1L;
            }
            this.f58272b += jMo16137Q1;
            return jMo16137Q1;
        }

        /* renamed from: b */
        public final long m63508b() {
            return this.f58272b;
        }
    }

    public C19759i(InterfaceC19802k0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        b bVar = new b(source);
        this.f58265a = bVar;
        this.f58266b = AbstractC19818x.m64009d(bVar);
        this.f58267c = -1L;
        this.f58268d = new ArrayList();
        this.f58269e = new ArrayList();
    }

    /* renamed from: i */
    public final long m63491i() {
        return this.f58265a.m63508b() - this.f58266b.mo63815f().size();
    }

    /* renamed from: j */
    public final long m63492j() {
        long j11 = this.f58267c;
        if (j11 == -1) {
            return -1L;
        }
        return j11 - m63491i();
    }

    /* renamed from: k */
    public final Object m63493k() {
        return CollectionsKt.lastOrNull(this.f58268d);
    }

    /* renamed from: l */
    public final boolean m63494l() {
        return m63495m() != null;
    }

    /* renamed from: m */
    public final C19758h m63495m() throws ProtocolException {
        C19758h c19758hM63499q = this.f58271g;
        if (c19758hM63499q == null) {
            c19758hM63499q = m63499q();
            this.f58271g = c19758hM63499q;
        }
        if (c19758hM63499q.m63482e()) {
            return null;
        }
        return c19758hM63499q;
    }

    /* renamed from: n */
    public final BigInteger m63496n() throws ProtocolException {
        if (m63492j() != 0) {
            return new BigInteger(this.f58266b.mo63840z0(m63492j()));
        }
        throw new ProtocolException("unexpected length: " + m63492j() + " at " + this);
    }

    /* renamed from: o */
    public final C19755e m63497o() throws ProtocolException {
        if (m63492j() == -1 || this.f58270f) {
            throw new ProtocolException("constructed bit strings not supported for DER");
        }
        if (m63492j() < 1) {
            throw new ProtocolException("malformed bit string");
        }
        return new C19755e(this.f58266b.mo63796P0(m63492j()), this.f58266b.readByte() & UByte.MAX_VALUE);
    }

    /* renamed from: p */
    public final boolean m63498p() throws ProtocolException {
        if (m63492j() == 1) {
            return this.f58266b.readByte() != 0;
        }
        throw new ProtocolException("unexpected length: " + m63492j() + " at " + this);
    }

    /* renamed from: q */
    public final C19758h m63499q() throws ProtocolException {
        long j11;
        if (!(this.f58271g == null)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long jM63491i = m63491i();
        long j12 = this.f58267c;
        if (jM63491i == j12) {
            return f58263h;
        }
        if (j12 == -1 && this.f58266b.mo63811c1()) {
            return f58263h;
        }
        byte b11 = this.f58266b.readByte();
        int i11 = b11 & 192;
        boolean z11 = (b11 & 32) == 32;
        int i12 = b11 & 31;
        long jM63505w = i12 != 31 ? i12 : m63505w();
        byte b12 = this.f58266b.readByte();
        if ((b12 & UByte.MAX_VALUE) == 128) {
            throw new ProtocolException("indefinite length not permitted for DER");
        }
        if ((b12 & ByteCompanionObject.MIN_VALUE) == 128) {
            int i13 = b12 & ByteCompanionObject.MAX_VALUE;
            if (i13 > 8) {
                throw new ProtocolException("length encoded with more than 8 bytes is not supported");
            }
            long j13 = this.f58266b.readByte();
            j11 = 255 & j13;
            if (j11 == 0 || (i13 == 1 && (j13 & 128) == 0)) {
                throw new ProtocolException("invalid encoding for length");
            }
            for (int i14 = 1; i14 < i13; i14++) {
                j11 = (this.f58266b.readByte() & UByte.MAX_VALUE) + (j11 << 8);
            }
            if (j11 < 0) {
                throw new ProtocolException("length > Long.MAX_VALUE");
            }
        } else {
            j11 = b12 & ByteCompanionObject.MAX_VALUE;
        }
        return new C19758h(i11, jM63505w, z11, j11);
    }

    /* renamed from: r */
    public final long m63500r() throws ProtocolException {
        long j11 = 8;
        long jM63492j = m63492j();
        if (1 <= jM63492j && j11 >= jM63492j) {
            long j12 = this.f58266b.readByte();
            while (m63491i() < this.f58267c) {
                j12 = (j12 << 8) + (this.f58266b.readByte() & UByte.MAX_VALUE);
            }
            return j12;
        }
        throw new ProtocolException("unexpected length: " + m63492j() + " at " + this);
    }

    /* renamed from: s */
    public final String m63501s() {
        C19781e c19781e = new C19781e();
        byte b11 = (byte) 46;
        long jM63505w = m63505w();
        if (0 <= jM63505w && 40 > jM63505w) {
            c19781e.mo63788J0(0L);
            c19781e.writeByte(b11);
            c19781e.mo63788J0(jM63505w);
        } else if (40 <= jM63505w && 80 > jM63505w) {
            c19781e.mo63788J0(1L);
            c19781e.writeByte(b11);
            c19781e.mo63788J0(jM63505w - 40);
        } else {
            c19781e.mo63788J0(2L);
            c19781e.writeByte(b11);
            c19781e.mo63788J0(jM63505w - 80);
        }
        while (m63491i() < this.f58267c) {
            c19781e.writeByte(b11);
            c19781e.mo63788J0(m63505w());
        }
        return c19781e.m63801U();
    }

    /* renamed from: t */
    public final ByteString m63502t() throws ProtocolException {
        if (m63492j() == -1 || this.f58270f) {
            throw new ProtocolException("constructed octet strings not supported for DER");
        }
        return this.f58266b.mo63796P0(m63492j());
    }

    public String toString() {
        return CollectionsKt.joinToString$default(this.f58269e, " / ", null, null, 0, null, null, 62, null);
    }

    /* renamed from: u */
    public final ByteString m63503u() {
        return this.f58266b.mo63796P0(m63492j());
    }

    /* renamed from: v */
    public final String m63504v() throws ProtocolException {
        if (m63492j() == -1 || this.f58270f) {
            throw new ProtocolException("constructed strings not supported for DER");
        }
        return this.f58266b.mo63791M0(m63492j());
    }

    /* renamed from: w */
    public final long m63505w() {
        long j11 = 0;
        while (true) {
            long j12 = this.f58266b.readByte();
            long j13 = 255 & j12;
            if ((j12 & 128) != 128) {
                return j11 + j13;
            }
            j11 = (j11 + (j12 & 127)) << 7;
        }
    }

    /* renamed from: x */
    public final void m63506x(Object obj) {
        this.f58268d.set(r0.size() - 1, obj);
    }

    /* renamed from: y */
    public final Object m63507y(Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f58268d.add(null);
        try {
            Object objInvoke = block.invoke();
            this.f58268d.remove(r0.size() - 1);
            return objInvoke;
        } catch (Throwable th2) {
            this.f58268d.remove(this.f58268d.size() - 1);
            throw th2;
        }
    }
}
