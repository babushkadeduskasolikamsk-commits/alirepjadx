package p315j$.util.stream;

import java.util.concurrent.CountedCompleter;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.V1 */
/* loaded from: classes2.dex */
public final class C17206V1 extends AbstractC17245d {

    /* renamed from: h */
    public final AbstractC17327t1 f50064h;

    @Override // p315j$.util.stream.AbstractC17245d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC17245d abstractC17245d = this.f50149d;
        if (abstractC17245d != null) {
            InterfaceC17172O1 interfaceC17172O1 = (InterfaceC17172O1) ((C17206V1) abstractC17245d).f50151f;
            interfaceC17172O1.mo56351j((InterfaceC17172O1) ((C17206V1) this.f50150e).f50151f);
            this.f50151f = interfaceC17172O1;
        }
        super.onCompletion(countedCompleter);
    }

    public C17206V1(AbstractC17327t1 abstractC17327t1, AbstractC17327t1 abstractC17327t12, Spliterator spliterator) {
        super(abstractC17327t12, spliterator);
        this.f50064h = abstractC17327t1;
    }

    public C17206V1(C17206V1 c17206v1, Spliterator spliterator) {
        super(c17206v1, spliterator);
        this.f50064h = c17206v1.f50064h;
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: c */
    public final AbstractC17245d mo56378c(Spliterator spliterator) {
        return new C17206V1(this, spliterator);
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: a */
    public final Object mo56377a() {
        AbstractC17327t1 abstractC17327t1 = this.f50146a;
        InterfaceC17172O1 interfaceC17172O1Mo56345D0 = this.f50064h.mo56345D0();
        abstractC17327t1.mo56445E0(this.f50147b, interfaceC17172O1Mo56345D0);
        return interfaceC17172O1Mo56345D0;
    }
}
