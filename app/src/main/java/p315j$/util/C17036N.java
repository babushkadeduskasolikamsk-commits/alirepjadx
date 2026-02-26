package p315j$.util;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.N */
/* loaded from: classes2.dex */
public final class C17036N implements PrimitiveIterator$OfInt, IntConsumer, InterfaceC17090j {

    /* renamed from: a */
    public boolean f49725a = false;

    /* renamed from: b */
    public int f49726b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC17027E f49727c;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    @Override // p315j$.util.InterfaceC17364x
    public final void forEachRemaining(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        while (hasNext()) {
            intConsumer.accept(nextInt());
        }
    }

    @Override // java.util.Iterator
    public final Integer next() {
        if (AbstractC17051b0.f49772a) {
            AbstractC17051b0.m56284a(C17036N.class, "{0} calling PrimitiveIterator.OfInt.nextInt()");
            throw null;
        }
        return Integer.valueOf(nextInt());
    }

    @Override // p315j$.util.PrimitiveIterator$OfInt, java.util.Iterator, p315j$.util.InterfaceC17090j
    public final void forEachRemaining(Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            forEachRemaining((IntConsumer) consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        if (AbstractC17051b0.f49772a) {
            AbstractC17051b0.m56284a(C17036N.class, "{0} calling PrimitiveIterator.OfInt.forEachRemainingInt(action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        forEachRemaining((IntConsumer) new C17098r(consumer, 0));
    }

    public C17036N(InterfaceC17027E interfaceC17027E) {
        this.f49727c = interfaceC17027E;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i11) {
        this.f49725a = true;
        this.f49726b = i11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f49725a) {
            this.f49727c.tryAdvance((IntConsumer) this);
        }
        return this.f49725a;
    }

    @Override // p315j$.util.PrimitiveIterator$OfInt
    public final int nextInt() {
        if (!this.f49725a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f49725a = false;
        return this.f49726b;
    }
}
