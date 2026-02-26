package com.alibaba.p065ut.abtest.internal.util.hash;

import com.adjust.sdk.Constants;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import kotlin.KotlinVersion;
import kotlin.UByte;
import p551rc.AbstractC20730f;

/* loaded from: classes4.dex */
final class Murmur3_32HashFunction extends AbstractC4522a implements Serializable {

    /* renamed from: C1 */
    private static final int f16336C1 = -862048943;

    /* renamed from: C2 */
    private static final int f16337C2 = 461845907;
    static final int CHAR_BYTES = 2;
    private static final int CHUNK_SIZE = 4;
    static final int INT_BYTES = 4;
    static final int LONG_BYTES = 8;
    private static final long serialVersionUID = 0;
    private final int seed;
    static final InterfaceC4524c MURMUR3_32 = new Murmur3_32HashFunction(0);
    static final InterfaceC4524c GOOD_FAST_HASH_32 = new Murmur3_32HashFunction(AbstractC4526e.f16343a);
    static final Charset UTF_8 = Charset.forName(Constants.ENCODING);

    /* renamed from: com.alibaba.ut.abtest.internal.util.hash.Murmur3_32HashFunction$a */
    public static final class C4521a extends AbstractC4523b {

        /* renamed from: a */
        public int f16338a;

        /* renamed from: b */
        public long f16339b;

        /* renamed from: c */
        public int f16340c;

        /* renamed from: d */
        public int f16341d = 0;

        /* renamed from: e */
        public boolean f16342e = false;

        public C4521a(int i11) {
            this.f16338a = i11;
        }

        @Override // com.alibaba.p065ut.abtest.internal.util.hash.InterfaceC4525d
        /* renamed from: a */
        public HashCode mo18942a() {
            AbstractC20730f.m66377i(!this.f16342e);
            this.f16342e = true;
            int iMixK1 = this.f16338a ^ Murmur3_32HashFunction.mixK1((int) this.f16339b);
            this.f16338a = iMixK1;
            return Murmur3_32HashFunction.fmix(iMixK1, this.f16341d);
        }

        /* renamed from: b */
        public InterfaceC4525d m18943b(byte b11) {
            m18946f(1, b11 & UByte.MAX_VALUE);
            return this;
        }

        @Override // com.alibaba.p065ut.abtest.internal.util.hash.InterfaceC4525d
        /* renamed from: c */
        public InterfaceC4525d mo18944c(ByteBuffer byteBuffer) {
            ByteOrder byteOrderOrder = byteBuffer.order();
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            while (byteBuffer.remaining() >= 4) {
                m18945e(byteBuffer.getInt());
            }
            while (byteBuffer.hasRemaining()) {
                m18943b(byteBuffer.get());
            }
            byteBuffer.order(byteOrderOrder);
            return this;
        }

        /* renamed from: e */
        public InterfaceC4525d m18945e(int i11) {
            m18946f(4, i11);
            return this;
        }

        /* renamed from: f */
        public final void m18946f(int i11, long j11) {
            long j12 = this.f16339b;
            int i12 = this.f16340c;
            long j13 = ((j11 & 4294967295L) << i12) | j12;
            this.f16339b = j13;
            int i13 = i12 + (i11 * 8);
            this.f16340c = i13;
            this.f16341d += i11;
            if (i13 >= 32) {
                this.f16338a = Murmur3_32HashFunction.mixH1(this.f16338a, Murmur3_32HashFunction.mixK1((int) j13));
                this.f16339b >>>= 32;
                this.f16340c -= 32;
            }
        }
    }

    public Murmur3_32HashFunction(int i11) {
        this.seed = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long charToThreeUtf8Bytes(char c11) {
        return (((c11 & '?') | 128) << 16) | (((c11 >>> '\f') | 480) & KotlinVersion.MAX_COMPONENT_VALUE) | ((((c11 >>> 6) & 63) | 128) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long charToTwoUtf8Bytes(char c11) {
        return (((c11 & '?') | 128) << 8) | (((c11 >>> 6) | 960) & KotlinVersion.MAX_COMPONENT_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long codePointToFourUtf8Bytes(int i11) {
        return (((i11 >>> 18) | 240) & 255) | ((((i11 >>> 12) & 63) | 128) << 8) | ((((i11 >>> 6) & 63) | 128) << 16) | (((i11 & 63) | 128) << 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HashCode fmix(int i11, int i12) {
        int i13 = i11 ^ i12;
        int i14 = (i13 ^ (i13 >>> 16)) * (-2048144789);
        int i15 = (i14 ^ (i14 >>> 13)) * (-1028477387);
        return HashCode.fromInt(i15 ^ (i15 >>> 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getIntLittleEndian(byte[] bArr, int i11) {
        return AbstractC4527f.m18949a(bArr[i11 + 3], bArr[i11 + 2], bArr[i11 + 1], bArr[i11]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int mixH1(int i11, int i12) {
        return (Integer.rotateLeft(i11 ^ i12, 13) * 5) - 430675100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int mixK1(int i11) {
        return Integer.rotateLeft(i11 * f16336C1, 15) * f16337C2;
    }

    public int bits() {
        return 32;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Murmur3_32HashFunction) && this.seed == ((Murmur3_32HashFunction) obj).seed;
    }

    @Override // com.alibaba.p065ut.abtest.internal.util.hash.AbstractC4522a
    public HashCode hashBytes(byte[] bArr, int i11, int i12) {
        AbstractC20730f.m66376h(i11, i11 + i12, bArr.length);
        int iMixH1 = this.seed;
        int iM18951a = 0;
        int i13 = 0;
        while (true) {
            int i14 = i13 + 4;
            if (i14 > i12) {
                break;
            }
            iMixH1 = mixH1(iMixH1, mixK1(getIntLittleEndian(bArr, i13 + i11)));
            i13 = i14;
        }
        int i15 = i13;
        int i16 = 0;
        while (i15 < i12) {
            iM18951a ^= AbstractC4529h.m18951a(bArr[i11 + i15]) << i16;
            i15++;
            i16 += 8;
        }
        return fmix(mixK1(iM18951a) ^ iMixH1, i12);
    }

    public int hashCode() {
        return Murmur3_32HashFunction.class.hashCode() ^ this.seed;
    }

    public HashCode hashInt(int i11) {
        return fmix(mixH1(this.seed, mixK1(i11)), 4);
    }

    public HashCode hashLong(long j11) {
        int i11 = (int) (j11 >>> 32);
        return fmix(mixH1(mixH1(this.seed, mixK1((int) j11)), mixK1(i11)), 8);
    }

    @Override // com.alibaba.p065ut.abtest.internal.util.hash.InterfaceC4524c
    public HashCode hashString(CharSequence charSequence, Charset charset) {
        if (!UTF_8.equals(charset)) {
            return hashBytes(charSequence.toString().getBytes(charset));
        }
        int length = charSequence.length();
        int iMixH1 = this.seed;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = i12 + 4;
            if (i14 > length) {
                break;
            }
            char cCharAt = charSequence.charAt(i12);
            char cCharAt2 = charSequence.charAt(i12 + 1);
            char cCharAt3 = charSequence.charAt(i12 + 2);
            char cCharAt4 = charSequence.charAt(i12 + 3);
            if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                break;
            }
            iMixH1 = mixH1(iMixH1, mixK1((cCharAt2 << '\b') | cCharAt | (cCharAt3 << 16) | (cCharAt4 << 24)));
            i13 += 4;
            i12 = i14;
        }
        long jCharToThreeUtf8Bytes = 0;
        while (i12 < length) {
            char cCharAt5 = charSequence.charAt(i12);
            if (cCharAt5 < 128) {
                jCharToThreeUtf8Bytes |= cCharAt5 << i11;
                i11 += 8;
                i13++;
            } else if (cCharAt5 < 2048) {
                jCharToThreeUtf8Bytes |= charToTwoUtf8Bytes(cCharAt5) << i11;
                i11 += 16;
                i13 += 2;
            } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                jCharToThreeUtf8Bytes |= charToThreeUtf8Bytes(cCharAt5) << i11;
                i11 += 24;
                i13 += 3;
            } else {
                int iCodePointAt = Character.codePointAt(charSequence, i12);
                if (iCodePointAt == cCharAt5) {
                    return hashBytes(charSequence.toString().getBytes(charset));
                }
                i12++;
                jCharToThreeUtf8Bytes |= codePointToFourUtf8Bytes(iCodePointAt) << i11;
                i13 += 4;
            }
            if (i11 >= 32) {
                iMixH1 = mixH1(iMixH1, mixK1((int) jCharToThreeUtf8Bytes));
                jCharToThreeUtf8Bytes >>>= 32;
                i11 -= 32;
            }
            i12++;
        }
        return fmix(mixK1((int) jCharToThreeUtf8Bytes) ^ iMixH1, i13);
    }

    public HashCode hashUnencodedChars(CharSequence charSequence) {
        int iMixK1 = this.seed;
        for (int i11 = 1; i11 < charSequence.length(); i11 += 2) {
            iMixK1 = mixH1(iMixK1, mixK1(charSequence.charAt(i11 - 1) | (charSequence.charAt(i11) << 16)));
        }
        if ((charSequence.length() & 1) == 1) {
            iMixK1 ^= mixK1(charSequence.charAt(charSequence.length() - 1));
        }
        return fmix(iMixK1, charSequence.length() * 2);
    }

    @Override // com.alibaba.p065ut.abtest.internal.util.hash.InterfaceC4524c
    public InterfaceC4525d newHasher() {
        return new C4521a(this.seed);
    }

    public String toString() {
        return "Hashing.murmur3_32(" + this.seed + ")";
    }
}
