package p315j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.BinaryOperator;
import java.util.function.LongFunction;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.K0 */
/* loaded from: classes2.dex */
public class C17151K0 extends AbstractC17245d {

    /* renamed from: h */
    public final AbstractC17327t1 f49981h;

    /* renamed from: i */
    public final LongFunction f49982i;

    /* renamed from: j */
    public final BinaryOperator f49983j;

    @Override // p315j$.util.stream.AbstractC17245d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC17245d abstractC17245d = this.f50149d;
        if (abstractC17245d != null) {
            this.f50151f = (InterfaceC17121E0) this.f49983j.apply((InterfaceC17121E0) ((C17151K0) abstractC17245d).f50151f, (InterfaceC17121E0) ((C17151K0) this.f50150e).f50151f);
        }
        super.onCompletion(countedCompleter);
    }

    public C17151K0(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, LongFunction longFunction, BinaryOperator binaryOperator) {
        super(abstractC17327t1, spliterator);
        this.f49981h = abstractC17327t1;
        this.f49982i = longFunction;
        this.f49983j = binaryOperator;
    }

    public C17151K0(C17151K0 c17151k0, Spliterator spliterator) {
        super(c17151k0, spliterator);
        this.f49981h = c17151k0.f49981h;
        this.f49982i = c17151k0.f49982i;
        this.f49983j = c17151k0.f49983j;
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: c */
    public AbstractC17245d mo56378c(Spliterator spliterator) {
        return new C17151K0(this, spliterator);
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final InterfaceC17121E0 mo56377a() {
        InterfaceC17341w0 interfaceC17341w0 = (InterfaceC17341w0) this.f49982i.apply(this.f49981h.mo56455k0(this.f50147b));
        this.f49981h.mo56445E0(this.f50147b, interfaceC17341w0);
        return interfaceC17341w0.build();
    }
}
