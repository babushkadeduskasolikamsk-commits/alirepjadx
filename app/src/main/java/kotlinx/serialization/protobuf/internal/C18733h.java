package kotlinx.serialization.protobuf.internal;

import kotlin.KotlinVersion;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.protobuf.ProtoIntegerType;

/* renamed from: kotlinx.serialization.protobuf.internal.h */
/* loaded from: classes3.dex */
public final class C18733h {

    /* renamed from: a */
    public final C18726a f54302a;

    /* renamed from: b */
    public int f54303b;

    /* renamed from: c */
    public ProtoWireType f54304c;

    /* renamed from: d */
    public boolean f54305d;

    /* renamed from: e */
    public int f54306e;

    /* renamed from: kotlinx.serialization.protobuf.internal.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f54307a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f54308b;

        static {
            int[] iArr = new int[ProtoWireType.values().length];
            try {
                iArr[ProtoWireType.VARINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoWireType.i64.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoWireType.SIZE_DELIMITED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProtoWireType.i32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f54307a = iArr;
            int[] iArr2 = new int[ProtoIntegerType.values().length];
            try {
                iArr2[ProtoIntegerType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ProtoIntegerType.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ProtoIntegerType.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f54308b = iArr2;
        }
    }

    public C18733h(C18726a input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.f54302a = input;
        this.f54303b = -1;
        this.f54304c = ProtoWireType.INVALID;
    }

    /* renamed from: c */
    public static /* synthetic */ int m60321c(C18733h c18733h, ProtoIntegerType protoIntegerType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            protoIntegerType = ProtoIntegerType.DEFAULT;
        }
        return c18733h.m60325b(protoIntegerType);
    }

    /* renamed from: A */
    public final void m60322A() {
        ProtoWireType protoWireType = ProtoWireType.SIZE_DELIMITED;
        Throwable th2 = null;
        byte b11 = 0;
        if (this.f54304c == protoWireType) {
            int iM60321c = m60321c(this, null, 1, null);
            m60324a(iM60321c);
            this.f54302a.m60306k(iM60321c);
        } else {
            throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.f54304c, th2, 2, b11 == true ? 1 : 0);
        }
    }

    /* renamed from: B */
    public final int m60323B(int i11) {
        if (i11 == -1) {
            this.f54303b = -1;
            this.f54304c = ProtoWireType.INVALID;
            return -1;
        }
        this.f54303b = i11 >>> 3;
        this.f54304c = ProtoWireType.INSTANCE.m60272a(i11 & 7);
        return this.f54303b;
    }

    /* renamed from: a */
    public final void m60324a(int i11) {
        if (i11 >= 0) {
            return;
        }
        throw new ProtobufDecodingException("Unexpected negative length: " + i11, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: b */
    public final int m60325b(ProtoIntegerType protoIntegerType) {
        int i11 = a.f54308b[protoIntegerType.ordinal()];
        if (i11 == 1) {
            return (int) this.f54302a.m60304i(false);
        }
        if (i11 == 2) {
            return m60327e(this.f54302a);
        }
        if (i11 == 3) {
            return m60341s();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: d */
    public final long m60326d(ProtoIntegerType protoIntegerType) {
        int i11 = a.f54308b[protoIntegerType.ordinal()];
        if (i11 == 1) {
            return this.f54302a.m60304i(false);
        }
        if (i11 == 2) {
            return m60328f(this.f54302a);
        }
        if (i11 == 3) {
            return m60343u();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: e */
    public final int m60327e(C18726a c18726a) {
        int iM60302g = c18726a.m60302g();
        return (iM60302g & Integer.MIN_VALUE) ^ ((((iM60302g << 31) >> 31) ^ iM60302g) >> 1);
    }

    /* renamed from: f */
    public final long m60328f(C18726a c18726a) {
        long jM60304i = c18726a.m60304i(false);
        return (jM60304i & Long.MIN_VALUE) ^ ((((jM60304i << 63) >> 63) ^ jM60304i) >> 1);
    }

    /* renamed from: g */
    public final boolean m60329g() {
        return !this.f54305d && this.f54302a.m60298c() == 0;
    }

    /* renamed from: h */
    public final C18726a m60330h() {
        ProtoWireType protoWireType = ProtoWireType.SIZE_DELIMITED;
        if (this.f54304c == protoWireType) {
            return m60331i();
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.f54304c, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: i */
    public final C18726a m60331i() {
        int iM60321c = m60321c(this, null, 1, null);
        m60324a(iM60321c);
        return this.f54302a.m60307l(iM60321c);
    }

    /* renamed from: j */
    public final void m60332j() {
        this.f54305d = true;
        int typeId = (this.f54303b << 3) | this.f54304c.getTypeId();
        m60323B(this.f54306e);
        this.f54306e = typeId;
    }

    /* renamed from: k */
    public final byte[] m60333k() {
        ProtoWireType protoWireType = ProtoWireType.SIZE_DELIMITED;
        if (this.f54304c == protoWireType) {
            return m60334l();
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.f54304c, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: l */
    public final byte[] m60334l() {
        int iM60321c = m60321c(this, null, 1, null);
        m60324a(iM60321c);
        return this.f54302a.m60300e(iM60321c);
    }

    /* renamed from: m */
    public final double m60335m() {
        ProtoWireType protoWireType = ProtoWireType.i64;
        if (this.f54304c == protoWireType) {
            DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.INSTANCE;
            return Double.longBitsToDouble(m60343u());
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.f54304c, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: n */
    public final double m60336n() {
        DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.INSTANCE;
        return Double.longBitsToDouble(m60343u());
    }

    /* renamed from: o */
    public final float m60337o() {
        ProtoWireType protoWireType = ProtoWireType.i32;
        if (this.f54304c == protoWireType) {
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            return Float.intBitsToFloat(m60341s());
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.f54304c, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: p */
    public final float m60338p() {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat(m60341s());
    }

    /* renamed from: q */
    public final int m60339q(ProtoIntegerType format) {
        Intrinsics.checkNotNullParameter(format, "format");
        ProtoWireType protoWireType = format == ProtoIntegerType.FIXED ? ProtoWireType.i32 : ProtoWireType.VARINT;
        if (this.f54304c == protoWireType) {
            return m60325b(format);
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.f54304c, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: r */
    public final int m60340r() {
        return m60321c(this, null, 1, null);
    }

    /* renamed from: s */
    public final int m60341s() {
        int iM60299d = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            iM60299d |= (this.f54302a.m60299d() & KotlinVersion.MAX_COMPONENT_VALUE) << (i11 * 8);
        }
        return iM60299d;
    }

    /* renamed from: t */
    public final long m60342t(ProtoIntegerType format) {
        Intrinsics.checkNotNullParameter(format, "format");
        ProtoWireType protoWireType = format == ProtoIntegerType.FIXED ? ProtoWireType.i64 : ProtoWireType.VARINT;
        if (this.f54304c == protoWireType) {
            return m60326d(format);
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.f54304c, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: u */
    public final long m60343u() {
        long jM60299d = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            jM60299d |= (this.f54302a.m60299d() & KotlinVersion.MAX_COMPONENT_VALUE) << (i11 * 8);
        }
        return jM60299d;
    }

    /* renamed from: v */
    public final long m60344v() {
        return m60326d(ProtoIntegerType.DEFAULT);
    }

    /* renamed from: w */
    public final String m60345w() {
        ProtoWireType protoWireType = ProtoWireType.SIZE_DELIMITED;
        Throwable th2 = null;
        byte b11 = 0;
        if (this.f54304c == protoWireType) {
            int iM60321c = m60321c(this, null, 1, null);
            m60324a(iM60321c);
            return this.f54302a.m60301f(iM60321c);
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.f54304c, th2, 2, b11 == true ? 1 : 0);
    }

    /* renamed from: x */
    public final String m60346x() {
        int iM60321c = m60321c(this, null, 1, null);
        m60324a(iM60321c);
        return this.f54302a.m60301f(iM60321c);
    }

    /* renamed from: y */
    public final int m60347y() {
        if (!this.f54305d) {
            this.f54306e = (this.f54303b << 3) | this.f54304c.getTypeId();
            return m60323B((int) this.f54302a.m60304i(true));
        }
        this.f54305d = false;
        int typeId = (this.f54303b << 3) | this.f54304c.getTypeId();
        int iM60323B = m60323B(this.f54306e);
        this.f54306e = typeId;
        return iM60323B;
    }

    /* renamed from: z */
    public final void m60348z() {
        int i11 = a.f54307a[this.f54304c.ordinal()];
        if (i11 == 1) {
            m60339q(ProtoIntegerType.DEFAULT);
            return;
        }
        int i12 = 2;
        if (i11 == 2) {
            m60342t(ProtoIntegerType.FIXED);
            return;
        }
        if (i11 == 3) {
            m60322A();
        } else {
            if (i11 == 4) {
                m60339q(ProtoIntegerType.FIXED);
                return;
            }
            throw new ProtobufDecodingException("Unsupported start group or end group wire type: " + this.f54304c, null, i12, 0 == true ? 1 : 0);
        }
    }
}
