package okio;

import kotlin.KotlinVersion;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.C19781e;
import okio.internal.AbstractC19793b;

/* renamed from: okio.b */
/* loaded from: classes3.dex */
public abstract class AbstractC19775b {

    /* renamed from: a */
    public static final C19781e.a f58411a = new C19781e.a();

    /* renamed from: b */
    public static final int f58412b = -1234567890;

    /* renamed from: a */
    public static final boolean m63718a(byte[] a11, int i11, byte[] b11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(a11, "a");
        Intrinsics.checkNotNullParameter(b11, "b");
        for (int i14 = 0; i14 < i13; i14++) {
            if (a11[i14 + i11] != b11[i14 + i12]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static final void m63719b(long j11, long j12, long j13) {
        if ((j12 | j13) < 0 || j12 > j11 || j11 - j12 < j13) {
            throw new ArrayIndexOutOfBoundsException("size=" + j11 + " offset=" + j12 + " byteCount=" + j13);
        }
    }

    /* renamed from: c */
    public static final int m63720c() {
        return f58412b;
    }

    /* renamed from: d */
    public static final int m63721d(ByteString byteString, int i11) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        return i11 == f58412b ? byteString.size() : i11;
    }

    /* renamed from: e */
    public static final int m63722e(byte[] bArr, int i11) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return i11 == f58412b ? bArr.length : i11;
    }

    /* renamed from: f */
    public static final int m63723f(int i11) {
        return ((i11 & KotlinVersion.MAX_COMPONENT_VALUE) << 24) | (((-16777216) & i11) >>> 24) | ((16711680 & i11) >>> 8) | ((65280 & i11) << 8);
    }

    /* renamed from: g */
    public static final long m63724g(long j11) {
        return ((j11 & 255) << 56) | (((-72057594037927936L) & j11) >>> 56) | ((71776119061217280L & j11) >>> 40) | ((280375465082880L & j11) >>> 24) | ((1095216660480L & j11) >>> 8) | ((4278190080L & j11) << 8) | ((16711680 & j11) << 24) | ((65280 & j11) << 40);
    }

    /* renamed from: h */
    public static final short m63725h(short s11) {
        return (short) (((s11 & 255) << 8) | ((65280 & s11) >>> 8));
    }

    /* renamed from: i */
    public static final String m63726i(byte b11) {
        return StringsKt.concatToString(new char[]{AbstractC19793b.m63923f()[(b11 >> 4) & 15], AbstractC19793b.m63923f()[b11 & 15]});
    }

    /* renamed from: j */
    public static final String m63727j(int i11) {
        if (i11 == 0) {
            return "0";
        }
        int i12 = 0;
        char[] cArr = {AbstractC19793b.m63923f()[(i11 >> 28) & 15], AbstractC19793b.m63923f()[(i11 >> 24) & 15], AbstractC19793b.m63923f()[(i11 >> 20) & 15], AbstractC19793b.m63923f()[(i11 >> 16) & 15], AbstractC19793b.m63923f()[(i11 >> 12) & 15], AbstractC19793b.m63923f()[(i11 >> 8) & 15], AbstractC19793b.m63923f()[(i11 >> 4) & 15], AbstractC19793b.m63923f()[i11 & 15]};
        while (i12 < 8 && cArr[i12] == '0') {
            i12++;
        }
        return StringsKt.concatToString(cArr, i12, 8);
    }
}
