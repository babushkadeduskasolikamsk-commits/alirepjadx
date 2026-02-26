package com.google.common.hash;

import com.google.common.base.AbstractC11267o;
import com.google.common.hash.BloomFilter;
import com.google.common.math.LongMath;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;
import kotlin.jvm.internal.LongCompanionObject;

@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
enum BloomFilterStrategies implements BloomFilter.Strategy {
    MURMUR128_MITZ_32 { // from class: com.google.common.hash.BloomFilterStrategies.1
        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(@ParametricNullness T t11, Funnel<? super T> funnel, int i11, C11643a c11643a) {
            long jM41561b = c11643a.m41561b();
            long jAsLong = Hashing.m41571a().hashObject(t11, funnel).asLong();
            int i12 = (int) jAsLong;
            int i13 = (int) (jAsLong >>> 32);
            for (int i14 = 1; i14 <= i11; i14++) {
                int i15 = (i14 * i13) + i12;
                if (i15 < 0) {
                    i15 = ~i15;
                }
                if (!c11643a.m41563d(i15 % jM41561b)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(@ParametricNullness T t11, Funnel<? super T> funnel, int i11, C11643a c11643a) {
            long jM41561b = c11643a.m41561b();
            long jAsLong = Hashing.m41571a().hashObject(t11, funnel).asLong();
            int i12 = (int) jAsLong;
            int i13 = (int) (jAsLong >>> 32);
            boolean zM41565f = false;
            for (int i14 = 1; i14 <= i11; i14++) {
                int i15 = (i14 * i13) + i12;
                if (i15 < 0) {
                    i15 = ~i15;
                }
                zM41565f |= c11643a.m41565f(i15 % jM41561b);
            }
            return zM41565f;
        }
    },
    MURMUR128_MITZ_64 { // from class: com.google.common.hash.BloomFilterStrategies.2
        private long lowerEight(byte[] bArr) {
            return Longs.m41732d(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        private long upperEight(byte[] bArr) {
            return Longs.m41732d(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(@ParametricNullness T t11, Funnel<? super T> funnel, int i11, C11643a c11643a) {
            long jM41561b = c11643a.m41561b();
            byte[] bytesInternal = Hashing.m41571a().hashObject(t11, funnel).getBytesInternal();
            long jLowerEight = lowerEight(bytesInternal);
            long jUpperEight = upperEight(bytesInternal);
            for (int i12 = 0; i12 < i11; i12++) {
                if (!c11643a.m41563d((LongCompanionObject.MAX_VALUE & jLowerEight) % jM41561b)) {
                    return false;
                }
                jLowerEight += jUpperEight;
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(@ParametricNullness T t11, Funnel<? super T> funnel, int i11, C11643a c11643a) {
            long jM41561b = c11643a.m41561b();
            byte[] bytesInternal = Hashing.m41571a().hashObject(t11, funnel).getBytesInternal();
            long jLowerEight = lowerEight(bytesInternal);
            long jUpperEight = upperEight(bytesInternal);
            boolean zM41565f = false;
            for (int i12 = 0; i12 < i11; i12++) {
                zM41565f |= c11643a.m41565f((LongCompanionObject.MAX_VALUE & jLowerEight) % jM41561b);
                jLowerEight += jUpperEight;
            }
            return zM41565f;
        }
    };

    /* renamed from: com.google.common.hash.BloomFilterStrategies$a */
    public static final class C11643a {

        /* renamed from: a */
        public final AtomicLongArray f35580a;

        /* renamed from: b */
        public final InterfaceC11671j f35581b;

        public C11643a(long j11) {
            AbstractC11267o.m40604e(j11 > 0, "data length is zero!");
            this.f35580a = new AtomicLongArray(Ints.m41719c(LongMath.m41610a(j11, 64L, RoundingMode.CEILING)));
            this.f35581b = LongAddables.m41573a();
        }

        /* renamed from: g */
        public static long[] m41559g(AtomicLongArray atomicLongArray) {
            int length = atomicLongArray.length();
            long[] jArr = new long[length];
            for (int i11 = 0; i11 < length; i11++) {
                jArr[i11] = atomicLongArray.get(i11);
            }
            return jArr;
        }

        /* renamed from: a */
        public long m41560a() {
            return this.f35581b.sum();
        }

        /* renamed from: b */
        public long m41561b() {
            return this.f35580a.length() * 64;
        }

        /* renamed from: c */
        public C11643a m41562c() {
            return new C11643a(m41559g(this.f35580a));
        }

        /* renamed from: d */
        public boolean m41563d(long j11) {
            return ((1 << ((int) j11)) & this.f35580a.get((int) (j11 >>> 6))) != 0;
        }

        /* renamed from: e */
        public void m41564e(C11643a c11643a) {
            AbstractC11267o.m40606g(this.f35580a.length() == c11643a.f35580a.length(), "BitArrays must be of equal length (%s != %s)", this.f35580a.length(), c11643a.f35580a.length());
            for (int i11 = 0; i11 < this.f35580a.length(); i11++) {
                long j11 = c11643a.f35580a.get(i11);
                while (true) {
                    long j12 = this.f35580a.get(i11);
                    long j13 = j12 | j11;
                    if (j12 != j13) {
                        if (this.f35580a.compareAndSet(i11, j12, j13)) {
                            this.f35581b.add(Long.bitCount(j13) - Long.bitCount(j12));
                            break;
                        }
                    }
                }
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof C11643a) {
                return Arrays.equals(m41559g(this.f35580a), m41559g(((C11643a) obj).f35580a));
            }
            return false;
        }

        /* renamed from: f */
        public boolean m41565f(long j11) {
            long j12;
            long j13;
            if (m41563d(j11)) {
                return false;
            }
            int i11 = (int) (j11 >>> 6);
            long j14 = 1 << ((int) j11);
            do {
                j12 = this.f35580a.get(i11);
                j13 = j12 | j14;
                if (j12 == j13) {
                    return false;
                }
            } while (!this.f35580a.compareAndSet(i11, j12, j13));
            this.f35581b.increment();
            return true;
        }

        public int hashCode() {
            return Arrays.hashCode(m41559g(this.f35580a));
        }

        public C11643a(long[] jArr) {
            AbstractC11267o.m40604e(jArr.length > 0, "data length is zero!");
            this.f35580a = new AtomicLongArray(jArr);
            this.f35581b = LongAddables.m41573a();
            long jBitCount = 0;
            for (long j11 : jArr) {
                jBitCount += Long.bitCount(j11);
            }
            this.f35581b.add(jBitCount);
        }
    }
}
