package com.google.common.math;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11262j;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.primitives.Doubles;
import com.p125uc.webview.export.cyclone.StatAction;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
/* loaded from: classes5.dex */
public final class Stats implements Serializable {
    static final int BYTES = 40;
    private static final long serialVersionUID = 0;
    private final long count;
    private final double max;
    private final double mean;
    private final double min;
    private final double sumOfSquaresOfDeltas;

    public Stats(long j11, double d11, double d12, double d13, double d14) {
        this.count = j11;
        this.mean = d11;
        this.sumOfSquaresOfDeltas = d12;
        this.min = d13;
        this.max = d14;
    }

    public static Stats fromByteArray(byte[] bArr) {
        AbstractC11267o.m40615p(bArr);
        AbstractC11267o.m40606g(bArr.length == 40, "Expected Stats.BYTES = %s remaining , got %s", 40, bArr.length);
        return readFrom(ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN));
    }

    public static double meanOf(Iterable<? extends Number> iterable) {
        return meanOf(iterable.iterator());
    }

    /* renamed from: of */
    public static Stats m41611of(Iterable<? extends Number> iterable) {
        C11684f c11684f = new C11684f();
        c11684f.m41639b(iterable);
        return c11684f.m41644h();
    }

    public static Stats readFrom(ByteBuffer byteBuffer) {
        AbstractC11267o.m40615p(byteBuffer);
        AbstractC11267o.m40606g(byteBuffer.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, byteBuffer.remaining());
        return new Stats(byteBuffer.getLong(), byteBuffer.getDouble(), byteBuffer.getDouble(), byteBuffer.getDouble(), byteBuffer.getDouble());
    }

    public long count() {
        return this.count;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == null || Stats.class != obj.getClass()) {
            return false;
        }
        Stats stats = (Stats) obj;
        return this.count == stats.count && Double.doubleToLongBits(this.mean) == Double.doubleToLongBits(stats.mean) && Double.doubleToLongBits(this.sumOfSquaresOfDeltas) == Double.doubleToLongBits(stats.sumOfSquaresOfDeltas) && Double.doubleToLongBits(this.min) == Double.doubleToLongBits(stats.min) && Double.doubleToLongBits(this.max) == Double.doubleToLongBits(stats.max);
    }

    public int hashCode() {
        return AbstractC11264l.m40590b(Long.valueOf(this.count), Double.valueOf(this.mean), Double.valueOf(this.sumOfSquaresOfDeltas), Double.valueOf(this.min), Double.valueOf(this.max));
    }

    public double max() {
        AbstractC11267o.m40620u(this.count != 0);
        return this.max;
    }

    public double mean() {
        AbstractC11267o.m40620u(this.count != 0);
        return this.mean;
    }

    public double min() {
        AbstractC11267o.m40620u(this.count != 0);
        return this.min;
    }

    public double populationStandardDeviation() {
        return Math.sqrt(populationVariance());
    }

    public double populationVariance() {
        AbstractC11267o.m40620u(this.count > 0);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        if (this.count == 1) {
            return 0.0d;
        }
        return AbstractC11680b.m41619a(this.sumOfSquaresOfDeltas) / count();
    }

    public double sampleStandardDeviation() {
        return Math.sqrt(sampleVariance());
    }

    public double sampleVariance() {
        AbstractC11267o.m40620u(this.count > 1);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        return AbstractC11680b.m41619a(this.sumOfSquaresOfDeltas) / (this.count - 1);
    }

    public double sum() {
        return this.mean * this.count;
    }

    public double sumOfSquaresOfDeltas() {
        return this.sumOfSquaresOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(40).order(ByteOrder.LITTLE_ENDIAN);
        writeTo(byteBufferOrder);
        return byteBufferOrder.array();
    }

    public String toString() {
        return count() > 0 ? AbstractC11262j.m40576b(this).m40580c("count", this.count).m40578a("mean", this.mean).m40578a("populationStandardDeviation", populationStandardDeviation()).m40578a(StatAction.KEY_MIN, this.min).m40578a(StatAction.KEY_MAX, this.max).toString() : AbstractC11262j.m40576b(this).m40580c("count", this.count).toString();
    }

    public void writeTo(ByteBuffer byteBuffer) {
        AbstractC11267o.m40615p(byteBuffer);
        AbstractC11267o.m40606g(byteBuffer.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, byteBuffer.remaining());
        byteBuffer.putLong(this.count).putDouble(this.mean).putDouble(this.sumOfSquaresOfDeltas).putDouble(this.min).putDouble(this.max);
    }

    public static double meanOf(Iterator<? extends Number> it) {
        AbstractC11267o.m40603d(it.hasNext());
        double dDoubleValue = it.next().doubleValue();
        long j11 = 1;
        while (it.hasNext()) {
            double dDoubleValue2 = it.next().doubleValue();
            j11++;
            dDoubleValue = (Doubles.m41667f(dDoubleValue2) && Doubles.m41667f(dDoubleValue)) ? dDoubleValue + ((dDoubleValue2 - dDoubleValue) / j11) : C11684f.m41637g(dDoubleValue, dDoubleValue2);
        }
        return dDoubleValue;
    }

    /* renamed from: of */
    public static Stats m41612of(Iterator<? extends Number> it) {
        C11684f c11684f = new C11684f();
        c11684f.m41640c(it);
        return c11684f.m41644h();
    }

    /* renamed from: of */
    public static Stats m41613of(double... dArr) {
        C11684f c11684f = new C11684f();
        c11684f.m41641d(dArr);
        return c11684f.m41644h();
    }

    public static double meanOf(double... dArr) {
        AbstractC11267o.m40603d(dArr.length > 0);
        double dM41637g = dArr[0];
        for (int i11 = 1; i11 < dArr.length; i11++) {
            double d11 = dArr[i11];
            dM41637g = (Doubles.m41667f(d11) && Doubles.m41667f(dM41637g)) ? dM41637g + ((d11 - dM41637g) / (i11 + 1)) : C11684f.m41637g(dM41637g, d11);
        }
        return dM41637g;
    }

    /* renamed from: of */
    public static Stats m41614of(int... iArr) {
        C11684f c11684f = new C11684f();
        c11684f.m41642e(iArr);
        return c11684f.m41644h();
    }

    /* renamed from: of */
    public static Stats m41615of(long... jArr) {
        C11684f c11684f = new C11684f();
        c11684f.m41643f(jArr);
        return c11684f.m41644h();
    }

    public static double meanOf(int... iArr) {
        AbstractC11267o.m40603d(iArr.length > 0);
        double dM41637g = iArr[0];
        for (int i11 = 1; i11 < iArr.length; i11++) {
            double d11 = iArr[i11];
            dM41637g = (Doubles.m41667f(d11) && Doubles.m41667f(dM41637g)) ? dM41637g + ((d11 - dM41637g) / (i11 + 1)) : C11684f.m41637g(dM41637g, d11);
        }
        return dM41637g;
    }

    public static double meanOf(long... jArr) {
        AbstractC11267o.m40603d(jArr.length > 0);
        double dM41637g = jArr[0];
        for (int i11 = 1; i11 < jArr.length; i11++) {
            double d11 = jArr[i11];
            dM41637g = (Doubles.m41667f(d11) && Doubles.m41667f(dM41637g)) ? dM41637g + ((d11 - dM41637g) / (i11 + 1)) : C11684f.m41637g(dM41637g, d11);
        }
        return dM41637g;
    }
}
