package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import java.util.function.LongPredicate;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17030H;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.X3 */
/* loaded from: classes2.dex */
public final class C17218X3 extends AbstractC17228Z3 implements LongConsumer, InterfaceC17030H {

    /* renamed from: e */
    public long f50105e;

    /* renamed from: f */
    public final /* synthetic */ int f50106f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17218X3(Spliterator spliterator, int i11) {
        super(spliterator);
        this.f50106f = i11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C17218X3(Spliterator spliterator, AbstractC17228Z3 abstractC17228Z3, int i11) {
        super(spliterator, abstractC17228Z3);
        this.f50106f = i11;
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55956m(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55921D(this, consumer);
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(LongConsumer longConsumer) {
        while (tryAdvance(longConsumer)) {
        }
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j11) {
        this.f50117d = (this.f50117d + 1) & 63;
        this.f50105e = j11;
    }

    @Override // p315j$.util.stream.AbstractC17228Z3
    /* renamed from: b */
    public final Spliterator mo56429b(Spliterator spliterator) {
        switch (this.f50106f) {
            case 0:
                return new C17218X3((InterfaceC17030H) spliterator, this, 0);
            default:
                return new C17218X3((InterfaceC17030H) spliterator, this, 1);
        }
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17033K trySplit() {
        switch (this.f50106f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator trySplit() {
        switch (this.f50106f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p315j$.util.InterfaceC17030H
    public final boolean tryAdvance(LongConsumer longConsumer) {
        switch (this.f50106f) {
            case 0:
                boolean z11 = this.f50116c;
                Spliterator spliterator = this.f50114a;
                if (z11) {
                    this.f50116c = false;
                    boolean zTryAdvance = ((InterfaceC17030H) spliterator).tryAdvance((LongConsumer) this);
                    if (zTryAdvance && m56444a()) {
                        LongPredicate longPredicate = null;
                        longPredicate.test(this.f50105e);
                        throw null;
                    }
                    if (!zTryAdvance) {
                        return zTryAdvance;
                    }
                    longConsumer.accept(this.f50105e);
                    return zTryAdvance;
                }
                return ((InterfaceC17030H) spliterator).tryAdvance(longConsumer);
            default:
                if (this.f50116c && m56444a() && ((InterfaceC17030H) this.f50114a).tryAdvance((LongConsumer) this)) {
                    LongPredicate longPredicate2 = null;
                    longPredicate2.test(this.f50105e);
                    throw null;
                }
                this.f50116c = false;
                return false;
        }
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public InterfaceC17030H trySplit() {
        switch (this.f50106f) {
            case 1:
                if (this.f50115b.get()) {
                    return null;
                }
                return (InterfaceC17030H) super.trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p315j$.util.InterfaceC17033K
    public /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        switch (this.f50106f) {
            case 1:
                tryAdvance((LongConsumer) obj);
                return false;
            default:
                return tryAdvance((LongConsumer) obj);
        }
    }
}
