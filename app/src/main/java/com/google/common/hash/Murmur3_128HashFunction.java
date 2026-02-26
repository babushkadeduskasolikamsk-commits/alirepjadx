package com.google.common.hash;

import com.google.common.primitives.AbstractC11698f;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.annotation.CheckForNull;

@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class Murmur3_128HashFunction extends AbstractC11663b implements Serializable {
    private static final long serialVersionUID = 0;
    private final int seed;
    static final InterfaceC11666e MURMUR3_128 = new Murmur3_128HashFunction(0);
    static final InterfaceC11666e GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(Hashing.f35584a);

    /* renamed from: com.google.common.hash.Murmur3_128HashFunction$a */
    public static final class C11657a extends AbstractC11665d {

        /* renamed from: d */
        public long f35589d;

        /* renamed from: e */
        public long f35590e;

        /* renamed from: f */
        public int f35591f;

        public C11657a(int i11) {
            super(16);
            long j11 = i11;
            this.f35589d = j11;
            this.f35590e = j11;
            this.f35591f = 0;
        }

        /* renamed from: s */
        public static long m41579s(long j11) {
            long j12 = (j11 ^ (j11 >>> 33)) * (-49064778989728563L);
            long j13 = (j12 ^ (j12 >>> 33)) * (-4265267296055464877L);
            return j13 ^ (j13 >>> 33);
        }

        /* renamed from: t */
        public static long m41580t(long j11) {
            return Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L;
        }

        /* renamed from: u */
        public static long m41581u(long j11) {
            return Long.rotateLeft(j11 * 5545529020109919103L, 33) * (-8663945395140668459L);
        }

        @Override // com.google.common.hash.AbstractC11665d
        /* renamed from: l */
        public HashCode mo41582l() {
            long j11 = this.f35589d;
            int i11 = this.f35591f;
            long j12 = this.f35590e ^ i11;
            long j13 = (j11 ^ i11) + j12;
            this.f35589d = j13;
            this.f35590e = j12 + j13;
            this.f35589d = m41579s(j13);
            long jM41579s = m41579s(this.f35590e);
            long j14 = this.f35589d + jM41579s;
            this.f35589d = j14;
            this.f35590e = jM41579s + j14;
            return HashCode.fromBytesNoCopy(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f35589d).putLong(this.f35590e).array());
        }

        @Override // com.google.common.hash.AbstractC11665d
        /* renamed from: o */
        public void mo41583o(ByteBuffer byteBuffer) {
            m41585r(byteBuffer.getLong(), byteBuffer.getLong());
            this.f35591f += 16;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.common.hash.AbstractC11665d
        /* renamed from: p */
        public void mo41584p(ByteBuffer byteBuffer) {
            long jM41767c;
            long jM41767c2;
            long jM41767c3;
            long jM41767c4;
            long jM41767c5;
            long jM41767c6;
            long jM41767c7;
            this.f35591f += byteBuffer.remaining();
            long jM41767c8 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    jM41767c = 0;
                    jM41767c7 = jM41767c ^ AbstractC11698f.m41767c(byteBuffer.get(0));
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 2:
                    jM41767c2 = 0;
                    jM41767c = jM41767c2 ^ (AbstractC11698f.m41767c(byteBuffer.get(1)) << 8);
                    jM41767c7 = jM41767c ^ AbstractC11698f.m41767c(byteBuffer.get(0));
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 3:
                    jM41767c3 = 0;
                    jM41767c2 = (AbstractC11698f.m41767c(byteBuffer.get(2)) << 16) ^ jM41767c3;
                    jM41767c = jM41767c2 ^ (AbstractC11698f.m41767c(byteBuffer.get(1)) << 8);
                    jM41767c7 = jM41767c ^ AbstractC11698f.m41767c(byteBuffer.get(0));
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 4:
                    jM41767c4 = 0;
                    jM41767c3 = (AbstractC11698f.m41767c(byteBuffer.get(3)) << 24) ^ jM41767c4;
                    jM41767c2 = (AbstractC11698f.m41767c(byteBuffer.get(2)) << 16) ^ jM41767c3;
                    jM41767c = jM41767c2 ^ (AbstractC11698f.m41767c(byteBuffer.get(1)) << 8);
                    jM41767c7 = jM41767c ^ AbstractC11698f.m41767c(byteBuffer.get(0));
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 5:
                    jM41767c5 = 0;
                    jM41767c4 = jM41767c5 ^ (AbstractC11698f.m41767c(byteBuffer.get(4)) << 32);
                    jM41767c3 = (AbstractC11698f.m41767c(byteBuffer.get(3)) << 24) ^ jM41767c4;
                    jM41767c2 = (AbstractC11698f.m41767c(byteBuffer.get(2)) << 16) ^ jM41767c3;
                    jM41767c = jM41767c2 ^ (AbstractC11698f.m41767c(byteBuffer.get(1)) << 8);
                    jM41767c7 = jM41767c ^ AbstractC11698f.m41767c(byteBuffer.get(0));
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 6:
                    jM41767c6 = 0;
                    jM41767c5 = (AbstractC11698f.m41767c(byteBuffer.get(5)) << 40) ^ jM41767c6;
                    jM41767c4 = jM41767c5 ^ (AbstractC11698f.m41767c(byteBuffer.get(4)) << 32);
                    jM41767c3 = (AbstractC11698f.m41767c(byteBuffer.get(3)) << 24) ^ jM41767c4;
                    jM41767c2 = (AbstractC11698f.m41767c(byteBuffer.get(2)) << 16) ^ jM41767c3;
                    jM41767c = jM41767c2 ^ (AbstractC11698f.m41767c(byteBuffer.get(1)) << 8);
                    jM41767c7 = jM41767c ^ AbstractC11698f.m41767c(byteBuffer.get(0));
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 7:
                    jM41767c6 = AbstractC11698f.m41767c(byteBuffer.get(6)) << 48;
                    jM41767c5 = (AbstractC11698f.m41767c(byteBuffer.get(5)) << 40) ^ jM41767c6;
                    jM41767c4 = jM41767c5 ^ (AbstractC11698f.m41767c(byteBuffer.get(4)) << 32);
                    jM41767c3 = (AbstractC11698f.m41767c(byteBuffer.get(3)) << 24) ^ jM41767c4;
                    jM41767c2 = (AbstractC11698f.m41767c(byteBuffer.get(2)) << 16) ^ jM41767c3;
                    jM41767c = jM41767c2 ^ (AbstractC11698f.m41767c(byteBuffer.get(1)) << 8);
                    jM41767c7 = jM41767c ^ AbstractC11698f.m41767c(byteBuffer.get(0));
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 8:
                    jM41767c7 = byteBuffer.getLong();
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 9:
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(8));
                    jM41767c7 = byteBuffer.getLong();
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 10:
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(9)) << 8;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(8));
                    jM41767c7 = byteBuffer.getLong();
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 11:
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(10)) << 16;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(9)) << 8;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(8));
                    jM41767c7 = byteBuffer.getLong();
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 12:
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(11)) << 24;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(10)) << 16;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(9)) << 8;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(8));
                    jM41767c7 = byteBuffer.getLong();
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 13:
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(12)) << 32;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(11)) << 24;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(10)) << 16;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(9)) << 8;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(8));
                    jM41767c7 = byteBuffer.getLong();
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 14:
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(13)) << 40;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(12)) << 32;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(11)) << 24;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(10)) << 16;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(9)) << 8;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(8));
                    jM41767c7 = byteBuffer.getLong();
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                case 15:
                    jM41767c8 = AbstractC11698f.m41767c(byteBuffer.get(14)) << 48;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(13)) << 40;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(12)) << 32;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(11)) << 24;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(10)) << 16;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(9)) << 8;
                    jM41767c8 ^= AbstractC11698f.m41767c(byteBuffer.get(8));
                    jM41767c7 = byteBuffer.getLong();
                    this.f35589d = m41580t(jM41767c7) ^ this.f35589d;
                    this.f35590e ^= m41581u(jM41767c8);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }

        /* renamed from: r */
        public final void m41585r(long j11, long j12) {
            long jM41580t = m41580t(j11) ^ this.f35589d;
            this.f35589d = jM41580t;
            long jRotateLeft = Long.rotateLeft(jM41580t, 27);
            long j13 = this.f35590e;
            this.f35589d = ((jRotateLeft + j13) * 5) + 1390208809;
            long jM41581u = m41581u(j12) ^ j13;
            this.f35590e = jM41581u;
            this.f35590e = ((Long.rotateLeft(jM41581u, 31) + this.f35589d) * 5) + 944331445;
        }
    }

    public Murmur3_128HashFunction(int i11) {
        this.seed = i11;
    }

    public int bits() {
        return 128;
    }

    public boolean equals(@CheckForNull Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.seed == ((Murmur3_128HashFunction) obj).seed;
    }

    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.seed;
    }

    @Override // com.google.common.hash.InterfaceC11666e
    public InterfaceC11667f newHasher() {
        return new C11657a(this.seed);
    }

    public String toString() {
        int i11 = this.seed;
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append("Hashing.murmur3_128(");
        sb2.append(i11);
        sb2.append(")");
        return sb2.toString();
    }
}
