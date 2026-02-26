package p315j$.util;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.O */
/* loaded from: classes2.dex */
public final class C17037O implements PrimitiveIterator$OfLong, LongConsumer, InterfaceC17090j {

    /* renamed from: a */
    public boolean f49728a = false;

    /* renamed from: b */
    public long f49729b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC17030H f49730c;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // p315j$.util.InterfaceC17364x
    public final void forEachRemaining(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        while (hasNext()) {
            longConsumer.accept(nextLong());
        }
    }

    @Override // java.util.Iterator
    public final Long next() {
        if (AbstractC17051b0.f49772a) {
            AbstractC17051b0.m56284a(C17037O.class, "{0} calling PrimitiveIterator.OfLong.nextLong()");
            throw null;
        }
        return Long.valueOf(nextLong());
    }

    @Override // p315j$.util.PrimitiveIterator$OfLong, java.util.Iterator, p315j$.util.InterfaceC17090j
    public final void forEachRemaining(Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            forEachRemaining((LongConsumer) consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        if (AbstractC17051b0.f49772a) {
            AbstractC17051b0.m56284a(C17037O.class, "{0} calling PrimitiveIterator.OfLong.forEachRemainingLong(action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        forEachRemaining((LongConsumer) new C17361u(consumer, 0));
    }

    public C17037O(InterfaceC17030H interfaceC17030H) {
        this.f49730c = interfaceC17030H;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j11) {
        this.f49728a = true;
        this.f49729b = j11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f49728a) {
            this.f49730c.tryAdvance((LongConsumer) this);
        }
        return this.f49728a;
    }

    @Override // p315j$.util.PrimitiveIterator$OfLong
    public final long nextLong() {
        if (!this.f49728a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f49728a = false;
        return this.f49729b;
    }
}
