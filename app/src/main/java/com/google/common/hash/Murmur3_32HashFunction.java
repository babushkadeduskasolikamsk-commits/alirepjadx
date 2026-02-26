package com.google.common.hash;

import com.google.common.base.AbstractC11255c;
import com.google.common.base.AbstractC11267o;
import com.google.common.primitives.AbstractC11698f;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import javax.annotation.CheckForNull;
import kotlin.UByte;

@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class Murmur3_32HashFunction extends AbstractC11663b implements Serializable {

    /* renamed from: C1 */
    private static final int f35592C1 = -862048943;

    /* renamed from: C2 */
    private static final int f35593C2 = 461845907;
    private static final int CHUNK_SIZE = 4;
    private static final long serialVersionUID = 0;
    private final int seed;
    private final boolean supplementaryPlaneFix;
    static final InterfaceC11666e MURMUR3_32 = new Murmur3_32HashFunction(0, false);
    static final InterfaceC11666e MURMUR3_32_FIXED = new Murmur3_32HashFunction(0, true);
    static final InterfaceC11666e GOOD_FAST_HASH_32 = new Murmur3_32HashFunction(Hashing.f35584a, true);

    /* renamed from: com.google.common.hash.Murmur3_32HashFunction$a */
    public static final class C11658a extends AbstractC11664c {

        /* renamed from: a */
        public int f35594a;

        /* renamed from: b */
        public long f35595b;

        /* renamed from: c */
        public int f35596c;

        /* renamed from: d */
        public int f35597d = 0;

        /* renamed from: e */
        public boolean f35598e = false;

        public C11658a(int i11) {
            this.f35594a = i11;
        }

        @Override // com.google.common.hash.InterfaceC11667f
        /* renamed from: a */
        public HashCode mo41566a() {
            AbstractC11267o.m40620u(!this.f35598e);
            this.f35598e = true;
            int iMixK1 = this.f35594a ^ Murmur3_32HashFunction.mixK1((int) this.f35595b);
            this.f35594a = iMixK1;
            return Murmur3_32HashFunction.fmix(iMixK1, this.f35597d);
        }

        @Override // com.google.common.hash.InterfaceC11667f
        /* renamed from: c */
        public InterfaceC11667f mo41586c(ByteBuffer byteBuffer) {
            ByteOrder byteOrderOrder = byteBuffer.order();
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            while (byteBuffer.remaining() >= 4) {
                mo41587d(byteBuffer.getInt());
            }
            while (byteBuffer.hasRemaining()) {
                m41592l(byteBuffer.get());
            }
            byteBuffer.order(byteOrderOrder);
            return this;
        }

        @Override // com.google.common.hash.AbstractC11664c, com.google.common.hash.InterfaceC11667f
        /* renamed from: i */
        public InterfaceC11667f mo41590i(byte[] bArr, int i11, int i12) {
            AbstractC11267o.m40619t(i11, i11 + i12, bArr.length);
            int i13 = 0;
            while (true) {
                int i14 = i13 + 4;
                if (i14 > i12) {
                    break;
                }
                m41593m(4, Murmur3_32HashFunction.getIntLittleEndian(bArr, i13 + i11));
                i13 = i14;
            }
            while (i13 < i12) {
                m41592l(bArr[i11 + i13]);
                i13++;
            }
            return this;
        }

        @Override // com.google.common.hash.AbstractC11664c
        /* renamed from: k */
        public InterfaceC11667f mo41591k(char c11) {
            m41593m(2, c11);
            return this;
        }

        /* renamed from: l */
        public InterfaceC11667f m41592l(byte b11) {
            m41593m(1, b11 & UByte.MAX_VALUE);
            return this;
        }

        /* renamed from: m */
        public final void m41593m(int i11, long j11) {
            long j12 = this.f35595b;
            int i12 = this.f35596c;
            long j13 = ((j11 & 4294967295L) << i12) | j12;
            this.f35595b = j13;
            int i13 = i12 + (i11 * 8);
            this.f35596c = i13;
            this.f35597d += i11;
            if (i13 >= 32) {
                this.f35594a = Murmur3_32HashFunction.mixH1(this.f35594a, Murmur3_32HashFunction.mixK1((int) j13));
                this.f35595b >>>= 32;
                this.f35596c -= 32;
            }
        }

        @Override // com.google.common.hash.InterfaceC11672k
        /* renamed from: d */
        public InterfaceC11667f mo41587d(int i11) {
            m41593m(4, i11);
            return this;
        }

        @Override // com.google.common.hash.AbstractC11664c, com.google.common.hash.InterfaceC11672k
        /* renamed from: e */
        public InterfaceC11667f mo41588e(CharSequence charSequence, Charset charset) {
            if (!AbstractC11255c.f34940c.equals(charset)) {
                return super.mo41588e(charSequence, charset);
            }
            int length = charSequence.length();
            int i11 = 0;
            while (true) {
                int i12 = i11 + 4;
                if (i12 > length) {
                    break;
                }
                char cCharAt = charSequence.charAt(i11);
                char cCharAt2 = charSequence.charAt(i11 + 1);
                char cCharAt3 = charSequence.charAt(i11 + 2);
                char cCharAt4 = charSequence.charAt(i11 + 3);
                if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                    break;
                }
                m41593m(4, (cCharAt2 << '\b') | cCharAt | (cCharAt3 << 16) | (cCharAt4 << 24));
                i11 = i12;
            }
            while (i11 < length) {
                char cCharAt5 = charSequence.charAt(i11);
                if (cCharAt5 < 128) {
                    m41593m(1, cCharAt5);
                } else if (cCharAt5 < 2048) {
                    m41593m(2, Murmur3_32HashFunction.charToTwoUtf8Bytes(cCharAt5));
                } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                    m41593m(3, Murmur3_32HashFunction.charToThreeUtf8Bytes(cCharAt5));
                } else {
                    int iCodePointAt = Character.codePointAt(charSequence, i11);
                    if (iCodePointAt == cCharAt5) {
                        mo41598g(charSequence.subSequence(i11, length).toString().getBytes(charset));
                        return this;
                    }
                    i11++;
                    m41593m(4, Murmur3_32HashFunction.codePointToFourUtf8Bytes(iCodePointAt));
                }
                i11++;
            }
            return this;
        }

        @Override // com.google.common.hash.InterfaceC11672k
        /* renamed from: f */
        public InterfaceC11667f mo41589f(long j11) {
            m41593m(4, (int) j11);
            m41593m(4, j11 >>> 32);
            return this;
        }
    }

    public Murmur3_32HashFunction(int i11, boolean z11) {
        this.seed = i11;
        this.supplementaryPlaneFix = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long charToThreeUtf8Bytes(char c11) {
        return (c11 >>> '\f') | 224 | ((((c11 >>> 6) & 63) | 128) << 8) | (((c11 & '?') | 128) << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long charToTwoUtf8Bytes(char c11) {
        return (c11 >>> 6) | 192 | (((c11 & '?') | 128) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long codePointToFourUtf8Bytes(int i11) {
        return (i11 >>> 18) | 240 | ((((i11 >>> 12) & 63) | 128) << 8) | ((((i11 >>> 6) & 63) | 128) << 16) | (((i11 & 63) | 128) << 24);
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
        return Ints.m41722f(bArr[i11 + 3], bArr[i11 + 2], bArr[i11 + 1], bArr[i11]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int mixH1(int i11, int i12) {
        return (Integer.rotateLeft(i11 ^ i12, 13) * 5) - 430675100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int mixK1(int i11) {
        return Integer.rotateLeft(i11 * f35592C1, 15) * f35593C2;
    }

    public int bits() {
        return 32;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Murmur3_32HashFunction) {
            Murmur3_32HashFunction murmur3_32HashFunction = (Murmur3_32HashFunction) obj;
            if (this.seed == murmur3_32HashFunction.seed && this.supplementaryPlaneFix == murmur3_32HashFunction.supplementaryPlaneFix) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.hash.AbstractC11663b
    public HashCode hashBytes(byte[] bArr, int i11, int i12) {
        AbstractC11267o.m40619t(i11, i11 + i12, bArr.length);
        int iMixH1 = this.seed;
        int iM41767c = 0;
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
            iM41767c ^= AbstractC11698f.m41767c(bArr[i11 + i15]) << i16;
            i15++;
            i16 += 8;
        }
        return fmix(mixK1(iM41767c) ^ iMixH1, i12);
    }

    public int hashCode() {
        return Murmur3_32HashFunction.class.hashCode() ^ this.seed;
    }

    @Override // com.google.common.hash.AbstractC11663b
    public HashCode hashInt(int i11) {
        return fmix(mixH1(this.seed, mixK1(i11)), 4);
    }

    @Override // com.google.common.hash.AbstractC11663b
    public HashCode hashLong(long j11) {
        int i11 = (int) (j11 >>> 32);
        return fmix(mixH1(mixH1(this.seed, mixK1((int) j11)), mixK1(i11)), 8);
    }

    @Override // com.google.common.hash.AbstractC11663b
    public HashCode hashString(CharSequence charSequence, Charset charset) {
        if (!AbstractC11255c.f34940c.equals(charset)) {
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
                if (this.supplementaryPlaneFix) {
                    i11 += 32;
                }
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

    @Override // com.google.common.hash.AbstractC11663b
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

    @Override // com.google.common.hash.InterfaceC11666e
    public InterfaceC11667f newHasher() {
        return new C11658a(this.seed);
    }

    public String toString() {
        int i11 = this.seed;
        StringBuilder sb2 = new StringBuilder(31);
        sb2.append("Hashing.murmur3_32(");
        sb2.append(i11);
        sb2.append(")");
        return sb2.toString();
    }
}
