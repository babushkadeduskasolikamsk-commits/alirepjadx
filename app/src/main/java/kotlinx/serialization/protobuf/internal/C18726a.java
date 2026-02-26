package kotlinx.serialization.protobuf.internal;

import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;

/* renamed from: kotlinx.serialization.protobuf.internal.a */
/* loaded from: classes3.dex */
public final class C18726a {

    /* renamed from: a */
    public byte[] f54292a;

    /* renamed from: b */
    public final int f54293b;

    /* renamed from: c */
    public int f54294c;

    public C18726a(byte[] array, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f54292a = array;
        this.f54293b = i11;
    }

    /* renamed from: a */
    public final void m60296a(int i11) {
        if (i11 <= m60298c()) {
            return;
        }
        throw new SerializationException("Unexpected EOF, available " + m60298c() + " bytes, requested: " + i11);
    }

    /* renamed from: b */
    public final void m60297b() {
        throw new SerializationException("Unexpected EOF");
    }

    /* renamed from: c */
    public final int m60298c() {
        return this.f54293b - this.f54294c;
    }

    /* renamed from: d */
    public final int m60299d() {
        int i11 = this.f54294c;
        if (i11 >= this.f54293b) {
            return -1;
        }
        byte[] bArr = this.f54292a;
        this.f54294c = i11 + 1;
        return bArr[i11] & UByte.MAX_VALUE;
    }

    /* renamed from: e */
    public final byte[] m60300e(int i11) {
        m60296a(i11);
        byte[] bArr = new byte[i11];
        int i12 = this.f54293b;
        int i13 = this.f54294c;
        if (i12 - i13 < i11) {
            i11 = i12 - i13;
        }
        ArraysKt.copyInto(this.f54292a, bArr, 0, i13, i13 + i11);
        this.f54294c += i11;
        return bArr;
    }

    /* renamed from: f */
    public final String m60301f(int i11) {
        byte[] bArr = this.f54292a;
        int i12 = this.f54294c;
        String strDecodeToString$default = StringsKt.decodeToString$default(bArr, i12, i12 + i11, false, 4, null);
        this.f54294c += i11;
        return strDecodeToString$default;
    }

    /* renamed from: g */
    public final int m60302g() {
        if (this.f54294c == this.f54293b) {
            m60297b();
        }
        int i11 = this.f54294c;
        byte[] bArr = this.f54292a;
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 >= 0) {
            this.f54294c = i12;
            return b11;
        }
        if (this.f54293b - i11 > 1) {
            int i13 = i11 + 2;
            int i14 = (bArr[i12] << 7) ^ b11;
            if (i14 < 0) {
                this.f54294c = i13;
                return i14 ^ (-128);
            }
        }
        return m60303h();
    }

    /* renamed from: h */
    public final int m60303h() {
        int i11 = 0;
        for (int i12 = 0; i12 < 32; i12 += 7) {
            int iM60299d = m60299d();
            i11 |= (iM60299d & 127) << i12;
            if ((iM60299d & 128) == 0) {
                return i11;
            }
        }
        throw new SerializationException("Input stream is malformed: Varint too long (exceeded 32 bits)");
    }

    /* renamed from: i */
    public final long m60304i(boolean z11) {
        if (this.f54294c == this.f54293b) {
            if (z11) {
                return -1L;
            }
            m60297b();
        }
        int i11 = this.f54294c;
        int i12 = i11 + 1;
        long j11 = this.f54292a[i11];
        if (j11 >= 0) {
            this.f54294c = i12;
            return j11;
        }
        if (this.f54293b - i11 > 1) {
            int i13 = i11 + 2;
            long j12 = (r0[i12] << 7) ^ j11;
            if (j12 < 0) {
                this.f54294c = i13;
                return j12 ^ (-128);
            }
        }
        return m60305j();
    }

    /* renamed from: j */
    public final long m60305j() {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            j11 |= (r3 & 127) << i11;
            if ((m60299d() & 128) == 0) {
                return j11;
            }
        }
        throw new SerializationException("Input stream is malformed: Varint too long (exceeded 64 bits)");
    }

    /* renamed from: k */
    public final void m60306k(int i11) {
        m60296a(i11);
        this.f54294c += i11;
    }

    /* renamed from: l */
    public final C18726a m60307l(int i11) {
        m60296a(i11);
        C18726a c18726a = new C18726a(this.f54292a, this.f54294c + i11);
        c18726a.f54294c = this.f54294c;
        this.f54294c += i11;
        return c18726a;
    }

    public /* synthetic */ C18726a(byte[] bArr, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, (i12 & 2) != 0 ? bArr.length : i11);
    }
}
