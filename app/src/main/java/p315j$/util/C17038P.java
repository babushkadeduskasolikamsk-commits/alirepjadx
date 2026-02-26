package p315j$.util;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.P */
/* loaded from: classes2.dex */
public final class C17038P implements PrimitiveIterator$OfDouble, DoubleConsumer, InterfaceC17090j {

    /* renamed from: a */
    public boolean f49733a = false;

    /* renamed from: b */
    public double f49734b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC17024B f49735c;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    @Override // p315j$.util.InterfaceC17364x
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        while (hasNext()) {
            doubleConsumer.accept(nextDouble());
        }
    }

    @Override // java.util.Iterator
    public final Double next() {
        if (AbstractC17051b0.f49772a) {
            AbstractC17051b0.m56284a(C17038P.class, "{0} calling PrimitiveIterator.OfDouble.nextLong()");
            throw null;
        }
        return Double.valueOf(nextDouble());
    }

    @Override // p315j$.util.PrimitiveIterator$OfDouble, java.util.Iterator, p315j$.util.InterfaceC17090j
    public final void forEachRemaining(Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            forEachRemaining((DoubleConsumer) consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        if (AbstractC17051b0.f49772a) {
            AbstractC17051b0.m56284a(C17038P.class, "{0} calling PrimitiveIterator.OfDouble.forEachRemainingDouble(action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        forEachRemaining((DoubleConsumer) new C17095o(consumer, 0));
    }

    public C17038P(InterfaceC17024B interfaceC17024B) {
        this.f49735c = interfaceC17024B;
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d11) {
        this.f49733a = true;
        this.f49734b = d11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f49733a) {
            this.f49735c.tryAdvance((DoubleConsumer) this);
        }
        return this.f49733a;
    }

    @Override // p315j$.util.PrimitiveIterator$OfDouble
    public final double nextDouble() {
        if (!this.f49733a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f49733a = false;
        return this.f49734b;
    }
}
