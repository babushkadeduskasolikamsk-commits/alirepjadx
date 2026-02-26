package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.Predicate;
import p315j$.util.Spliterator;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.Y3 */
/* loaded from: classes2.dex */
public final class C17223Y3 extends AbstractC17228Z3 implements Consumer {

    /* renamed from: e */
    public final Predicate f50108e;

    /* renamed from: f */
    public Object f50109f;

    /* renamed from: g */
    public final /* synthetic */ int f50110g;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17223Y3(Spliterator spliterator, Predicate predicate, int i11) {
        super(spliterator);
        this.f50110g = i11;
        this.f50108e = predicate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17223Y3(Spliterator spliterator, C17223Y3 c17223y3, int i11) {
        super(spliterator, c17223y3);
        this.f50110g = i11;
        this.f50108e = c17223y3.f50108e;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f50117d = (this.f50117d + 1) & 63;
        this.f50109f = obj;
    }

    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        boolean zTryAdvance;
        boolean zTest;
        switch (this.f50110g) {
            case 0:
                boolean z11 = this.f50116c;
                Spliterator spliterator = this.f50114a;
                if (z11) {
                    boolean z12 = false;
                    this.f50116c = false;
                    while (true) {
                        zTryAdvance = spliterator.tryAdvance(this);
                        if (zTryAdvance && m56444a() && this.f50108e.test(this.f50109f)) {
                            z12 = true;
                        }
                    }
                    if (!zTryAdvance) {
                        return zTryAdvance;
                    }
                    if (z12) {
                        this.f50115b.set(true);
                    }
                    consumer.accept(this.f50109f);
                    return zTryAdvance;
                }
                return spliterator.tryAdvance(consumer);
            default:
                if (this.f50116c && m56444a() && this.f50114a.tryAdvance(this)) {
                    zTest = this.f50108e.test(this.f50109f);
                    if (zTest) {
                        consumer.accept(this.f50109f);
                        return true;
                    }
                } else {
                    zTest = true;
                }
                this.f50116c = false;
                if (!zTest) {
                    this.f50115b.set(true);
                }
                return false;
        }
    }

    @Override // p315j$.util.stream.AbstractC17228Z3, p315j$.util.Spliterator
    public Spliterator trySplit() {
        switch (this.f50110g) {
            case 1:
                if (!this.f50115b.get()) {
                    break;
                }
                break;
        }
        return super.trySplit();
    }

    @Override // p315j$.util.stream.AbstractC17228Z3
    /* renamed from: b */
    public final Spliterator mo56429b(Spliterator spliterator) {
        switch (this.f50110g) {
            case 0:
                return new C17223Y3(spliterator, this, 0);
            default:
                return new C17223Y3(spliterator, this, 1);
        }
    }
}
