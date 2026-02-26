package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.DoublePredicate;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17024B;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.V3 */
/* loaded from: classes2.dex */
public final class C17208V3 extends AbstractC17228Z3 implements DoubleConsumer, InterfaceC17024B {

    /* renamed from: e */
    public double f50087e;

    /* renamed from: f */
    public final /* synthetic */ int f50088f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17208V3(Spliterator spliterator, int i11) {
        super(spliterator);
        this.f50088f = i11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17208V3(Spliterator spliterator, AbstractC17228Z3 abstractC17228Z3, int i11) {
        super(spliterator, abstractC17228Z3);
        this.f50088f = i11;
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55954k(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55919B(this, consumer);
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        while (tryAdvance(doubleConsumer)) {
        }
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d11) {
        this.f50117d = (this.f50117d + 1) & 63;
        this.f50087e = d11;
    }

    @Override // p315j$.util.stream.AbstractC17228Z3
    /* renamed from: b */
    public final Spliterator mo56429b(Spliterator spliterator) {
        switch (this.f50088f) {
            case 0:
                return new C17208V3((InterfaceC17024B) spliterator, this, 0);
            default:
                return new C17208V3((InterfaceC17024B) spliterator, this, 1);
        }
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17033K trySplit() {
        switch (this.f50088f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator trySplit() {
        switch (this.f50088f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p315j$.util.InterfaceC17024B
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        switch (this.f50088f) {
            case 0:
                boolean z11 = this.f50116c;
                Spliterator spliterator = this.f50114a;
                if (z11) {
                    this.f50116c = false;
                    boolean zTryAdvance = ((InterfaceC17024B) spliterator).tryAdvance((DoubleConsumer) this);
                    if (zTryAdvance && m56444a()) {
                        DoublePredicate doublePredicate = null;
                        doublePredicate.test(this.f50087e);
                        throw null;
                    }
                    if (!zTryAdvance) {
                        return zTryAdvance;
                    }
                    doubleConsumer.accept(this.f50087e);
                    return zTryAdvance;
                }
                return ((InterfaceC17024B) spliterator).tryAdvance(doubleConsumer);
            default:
                if (this.f50116c && m56444a() && ((InterfaceC17024B) this.f50114a).tryAdvance((DoubleConsumer) this)) {
                    DoublePredicate doublePredicate2 = null;
                    doublePredicate2.test(this.f50087e);
                    throw null;
                }
                this.f50116c = false;
                return false;
        }
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public InterfaceC17024B trySplit() {
        switch (this.f50088f) {
            case 1:
                if (this.f50115b.get()) {
                    return null;
                }
                return (InterfaceC17024B) super.trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p315j$.util.InterfaceC17033K
    public /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        switch (this.f50088f) {
            case 1:
                tryAdvance((DoubleConsumer) obj);
                return false;
            default:
                return tryAdvance((DoubleConsumer) obj);
        }
    }
}
