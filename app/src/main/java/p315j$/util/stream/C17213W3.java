package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17027E;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.W3 */
/* loaded from: classes2.dex */
public final class C17213W3 extends AbstractC17228Z3 implements IntConsumer, InterfaceC17027E {

    /* renamed from: e */
    public int f50094e;

    /* renamed from: f */
    public final /* synthetic */ int f50095f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17213W3(Spliterator spliterator, int i11) {
        super(spliterator);
        this.f50095f = i11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17213W3(Spliterator spliterator, AbstractC17228Z3 abstractC17228Z3, int i11) {
        super(spliterator, abstractC17228Z3);
        this.f50095f = i11;
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55955l(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55920C(this, consumer);
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(IntConsumer intConsumer) {
        while (tryAdvance(intConsumer)) {
        }
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i11) {
        this.f50117d = (this.f50117d + 1) & 63;
        this.f50094e = i11;
    }

    @Override // p315j$.util.stream.AbstractC17228Z3
    /* renamed from: b */
    public final Spliterator mo56429b(Spliterator spliterator) {
        switch (this.f50095f) {
            case 0:
                return new C17213W3((InterfaceC17027E) spliterator, this, 0);
            default:
                return new C17213W3((InterfaceC17027E) spliterator, this, 1);
        }
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17033K trySplit() {
        switch (this.f50095f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator trySplit() {
        switch (this.f50095f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p315j$.util.InterfaceC17027E
    public final boolean tryAdvance(IntConsumer intConsumer) {
        switch (this.f50095f) {
            case 0:
                boolean z11 = this.f50116c;
                Spliterator spliterator = this.f50114a;
                if (z11) {
                    this.f50116c = false;
                    boolean zTryAdvance = ((InterfaceC17027E) spliterator).tryAdvance((IntConsumer) this);
                    if (zTryAdvance && m56444a()) {
                        IntPredicate intPredicate = null;
                        intPredicate.test(this.f50094e);
                        throw null;
                    }
                    if (!zTryAdvance) {
                        return zTryAdvance;
                    }
                    intConsumer.accept(this.f50094e);
                    return zTryAdvance;
                }
                return ((InterfaceC17027E) spliterator).tryAdvance(intConsumer);
            default:
                if (this.f50116c && m56444a() && ((InterfaceC17027E) this.f50114a).tryAdvance((IntConsumer) this)) {
                    IntPredicate intPredicate2 = null;
                    intPredicate2.test(this.f50094e);
                    throw null;
                }
                this.f50116c = false;
                return false;
        }
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public InterfaceC17027E trySplit() {
        switch (this.f50095f) {
            case 1:
                if (this.f50115b.get()) {
                    return null;
                }
                return (InterfaceC17027E) super.trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p315j$.util.InterfaceC17033K
    public /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        switch (this.f50095f) {
            case 1:
                tryAdvance((IntConsumer) obj);
                return false;
            default:
                return tryAdvance((IntConsumer) obj);
        }
    }
}
