package com.google.common.hash;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.common.annotations.Beta;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11268p;
import com.google.common.hash.BloomFilterStrategies;
import com.google.common.math.AbstractC11679a;
import com.google.common.primitives.AbstractC11698f;
import com.google.common.primitives.SignedBytes;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import javax.annotation.CheckForNull;

@Beta
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public final class BloomFilter<T> implements InterfaceC11268p, Serializable {
    private final BloomFilterStrategies.C11643a bits;
    private final Funnel<? super T> funnel;
    private final int numHashFunctions;
    private final Strategy strategy;

    public static class SerialForm<T> implements Serializable {
        private static final long serialVersionUID = 1;
        final long[] data;
        final Funnel<? super T> funnel;
        final int numHashFunctions;
        final Strategy strategy;

        public SerialForm(BloomFilter<T> bloomFilter) {
            this.data = BloomFilterStrategies.C11643a.m41559g(((BloomFilter) bloomFilter).bits.f35580a);
            this.numHashFunctions = ((BloomFilter) bloomFilter).numHashFunctions;
            this.funnel = ((BloomFilter) bloomFilter).funnel;
            this.strategy = ((BloomFilter) bloomFilter).strategy;
        }

        public Object readResolve() {
            return new BloomFilter(new BloomFilterStrategies.C11643a(this.data), this.numHashFunctions, this.funnel, this.strategy);
        }
    }

    public interface Strategy extends Serializable {
        <T> boolean mightContain(@ParametricNullness T t11, Funnel<? super T> funnel, int i11, BloomFilterStrategies.C11643a c11643a);

        int ordinal();

        <T> boolean put(@ParametricNullness T t11, Funnel<? super T> funnel, int i11, BloomFilterStrategies.C11643a c11643a);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, int i11, double d11) {
        return create(funnel, i11, d11);
    }

    @VisibleForTesting
    public static long optimalNumOfBits(long j11, double d11) {
        if (d11 == 0.0d) {
            d11 = Double.MIN_VALUE;
        }
        return (long) (((-j11) * Math.log(d11)) / (Math.log(2.0d) * Math.log(2.0d)));
    }

    @VisibleForTesting
    public static int optimalNumOfHashFunctions(long j11, long j12) {
        return Math.max(1, (int) Math.round((j12 / j11) * Math.log(2.0d)));
    }

    public static <T> BloomFilter<T> readFrom(InputStream inputStream, Funnel<? super T> funnel) throws IOException {
        int i11;
        int iM41767c;
        int i12;
        AbstractC11267o.m40616q(inputStream, "InputStream");
        AbstractC11267o.m40616q(funnel, "Funnel");
        byte b11 = -1;
        try {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            byte b12 = dataInputStream.readByte();
            try {
                iM41767c = AbstractC11698f.m41767c(dataInputStream.readByte());
                try {
                    i12 = dataInputStream.readInt();
                } catch (RuntimeException e11) {
                    e = e11;
                    b11 = b12;
                    i11 = -1;
                    StringBuilder sb2 = new StringBuilder(SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR);
                    sb2.append("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: ");
                    sb2.append((int) b11);
                    sb2.append(" numHashFunctions: ");
                    sb2.append(iM41767c);
                    sb2.append(" dataLength: ");
                    sb2.append(i11);
                    throw new IOException(sb2.toString(), e);
                }
                try {
                    BloomFilterStrategies bloomFilterStrategies = BloomFilterStrategies.values()[b12];
                    long[] jArr = new long[i12];
                    for (int i13 = 0; i13 < i12; i13++) {
                        jArr[i13] = dataInputStream.readLong();
                    }
                    return new BloomFilter<>(new BloomFilterStrategies.C11643a(jArr), iM41767c, funnel, bloomFilterStrategies);
                } catch (RuntimeException e12) {
                    e = e12;
                    b11 = b12;
                    i11 = i12;
                    StringBuilder sb22 = new StringBuilder(SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR);
                    sb22.append("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: ");
                    sb22.append((int) b11);
                    sb22.append(" numHashFunctions: ");
                    sb22.append(iM41767c);
                    sb22.append(" dataLength: ");
                    sb22.append(i11);
                    throw new IOException(sb22.toString(), e);
                }
            } catch (RuntimeException e13) {
                e = e13;
                iM41767c = -1;
            }
        } catch (RuntimeException e14) {
            e = e14;
            i11 = -1;
            iM41767c = -1;
        }
    }

    private Object writeReplace() {
        return new SerialForm(this);
    }

    @Override // com.google.common.base.InterfaceC11268p
    @Deprecated
    public boolean apply(@ParametricNullness T t11) {
        return mightContain(t11);
    }

    public long approximateElementCount() {
        double dM41561b = this.bits.m41561b();
        return AbstractC11679a.m41618c(((-Math.log1p(-(this.bits.m41560a() / dM41561b))) * dM41561b) / this.numHashFunctions, RoundingMode.HALF_UP);
    }

    @VisibleForTesting
    public long bitSize() {
        return this.bits.m41561b();
    }

    public BloomFilter<T> copy() {
        return new BloomFilter<>(this.bits.m41562c(), this.numHashFunctions, this.funnel, this.strategy);
    }

    @Override // com.google.common.base.InterfaceC11268p
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BloomFilter) {
            BloomFilter bloomFilter = (BloomFilter) obj;
            if (this.numHashFunctions == bloomFilter.numHashFunctions && this.funnel.equals(bloomFilter.funnel) && this.bits.equals(bloomFilter.bits) && this.strategy.equals(bloomFilter.strategy)) {
                return true;
            }
        }
        return false;
    }

    public double expectedFpp() {
        return Math.pow(this.bits.m41560a() / bitSize(), this.numHashFunctions);
    }

    public int hashCode() {
        return AbstractC11264l.m40590b(Integer.valueOf(this.numHashFunctions), this.funnel, this.strategy, this.bits);
    }

    public boolean isCompatible(BloomFilter<T> bloomFilter) {
        AbstractC11267o.m40615p(bloomFilter);
        return this != bloomFilter && this.numHashFunctions == bloomFilter.numHashFunctions && bitSize() == bloomFilter.bitSize() && this.strategy.equals(bloomFilter.strategy) && this.funnel.equals(bloomFilter.funnel);
    }

    public boolean mightContain(@ParametricNullness T t11) {
        return this.strategy.mightContain(t11, this.funnel, this.numHashFunctions, this.bits);
    }

    @CanIgnoreReturnValue
    public boolean put(@ParametricNullness T t11) {
        return this.strategy.put(t11, this.funnel, this.numHashFunctions, this.bits);
    }

    public void putAll(BloomFilter<T> bloomFilter) {
        AbstractC11267o.m40615p(bloomFilter);
        AbstractC11267o.m40604e(this != bloomFilter, "Cannot combine a BloomFilter with itself.");
        int i11 = this.numHashFunctions;
        int i12 = bloomFilter.numHashFunctions;
        AbstractC11267o.m40606g(i11 == i12, "BloomFilters must have the same number of hash functions (%s != %s)", i11, i12);
        AbstractC11267o.m40608i(bitSize() == bloomFilter.bitSize(), "BloomFilters must have the same size underlying bit arrays (%s != %s)", bitSize(), bloomFilter.bitSize());
        AbstractC11267o.m40611l(this.strategy.equals(bloomFilter.strategy), "BloomFilters must have equal strategies (%s != %s)", this.strategy, bloomFilter.strategy);
        AbstractC11267o.m40611l(this.funnel.equals(bloomFilter.funnel), "BloomFilters must have equal funnels (%s != %s)", this.funnel, bloomFilter.funnel);
        this.bits.m41564e(bloomFilter.bits);
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.writeByte(SignedBytes.m41743a(this.strategy.ordinal()));
        dataOutputStream.writeByte(AbstractC11698f.m41765a(this.numHashFunctions));
        dataOutputStream.writeInt(this.bits.f35580a.length());
        for (int i11 = 0; i11 < this.bits.f35580a.length(); i11++) {
            dataOutputStream.writeLong(this.bits.f35580a.get(i11));
        }
    }

    private BloomFilter(BloomFilterStrategies.C11643a c11643a, int i11, Funnel<? super T> funnel, Strategy strategy) {
        AbstractC11267o.m40605f(i11 > 0, "numHashFunctions (%s) must be > 0", i11);
        AbstractC11267o.m40605f(i11 <= 255, "numHashFunctions (%s) must be <= 255", i11);
        this.bits = (BloomFilterStrategies.C11643a) AbstractC11267o.m40615p(c11643a);
        this.numHashFunctions = i11;
        this.funnel = (Funnel) AbstractC11267o.m40615p(funnel);
        this.strategy = (Strategy) AbstractC11267o.m40615p(strategy);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j11, double d11) {
        return create(funnel, j11, d11, BloomFilterStrategies.MURMUR128_MITZ_64);
    }

    @VisibleForTesting
    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j11, double d11, Strategy strategy) {
        AbstractC11267o.m40615p(funnel);
        AbstractC11267o.m40607h(j11 >= 0, "Expected insertions (%s) must be >= 0", j11);
        AbstractC11267o.m40610k(d11 > 0.0d, "False positive probability (%s) must be > 0.0", Double.valueOf(d11));
        AbstractC11267o.m40610k(d11 < 1.0d, "False positive probability (%s) must be < 1.0", Double.valueOf(d11));
        AbstractC11267o.m40615p(strategy);
        if (j11 == 0) {
            j11 = 1;
        }
        long jOptimalNumOfBits = optimalNumOfBits(j11, d11);
        try {
            return new BloomFilter<>(new BloomFilterStrategies.C11643a(jOptimalNumOfBits), optimalNumOfHashFunctions(j11, jOptimalNumOfBits), funnel, strategy);
        } catch (IllegalArgumentException e11) {
            StringBuilder sb2 = new StringBuilder(57);
            sb2.append("Could not create BloomFilter of ");
            sb2.append(jOptimalNumOfBits);
            sb2.append(" bits");
            throw new IllegalArgumentException(sb2.toString(), e11);
        }
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, int i11) {
        return create(funnel, i11);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j11) {
        return create(funnel, j11, 0.03d);
    }
}
