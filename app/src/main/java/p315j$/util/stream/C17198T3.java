package p315j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.T3 */
/* loaded from: classes2.dex */
public final class C17198T3 extends AbstractC17245d {

    /* renamed from: h */
    public final AbstractC17229a f50046h;

    /* renamed from: i */
    public final IntFunction f50047i;

    /* renamed from: j */
    public final boolean f50048j;

    /* renamed from: k */
    public long f50049k;

    /* renamed from: l */
    public long f50050l;

    @Override // p315j$.util.stream.AbstractC17245d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC17245d abstractC17245d = this.f50149d;
        if (abstractC17245d != null) {
            if (this.f50048j) {
                C17198T3 c17198t3 = (C17198T3) abstractC17245d;
                long j11 = c17198t3.f50050l;
                this.f50050l = j11;
                if (j11 == c17198t3.f50049k) {
                    this.f50050l = j11 + ((C17198T3) this.f50150e).f50050l;
                }
            }
            C17198T3 c17198t32 = (C17198T3) abstractC17245d;
            long j12 = c17198t32.f50049k;
            C17198T3 c17198t33 = (C17198T3) this.f50150e;
            this.f50049k = j12 + c17198t33.f50049k;
            InterfaceC17121E0 interfaceC17121E0M56520e0 = c17198t32.f50049k == 0 ? (InterfaceC17121E0) c17198t33.f50151f : c17198t33.f50049k == 0 ? (InterfaceC17121E0) c17198t32.f50151f : AbstractC17327t1.m56520e0(this.f50046h.mo56442L0(), (InterfaceC17121E0) ((C17198T3) this.f50149d).f50151f, (InterfaceC17121E0) ((C17198T3) this.f50150e).f50151f);
            if (m56462b() && this.f50048j) {
                interfaceC17121E0M56520e0 = interfaceC17121E0M56520e0.mo56368i(this.f50050l, interfaceC17121E0M56520e0.count(), this.f50047i);
            }
            this.f50151f = interfaceC17121E0M56520e0;
        }
        super.onCompletion(countedCompleter);
    }

    public C17198T3(AbstractC17229a abstractC17229a, AbstractC17327t1 abstractC17327t1, Spliterator spliterator, IntFunction intFunction) {
        super(abstractC17327t1, spliterator);
        this.f50046h = abstractC17229a;
        this.f50047i = intFunction;
        this.f50048j = EnumC17207V2.ORDERED.m56428m(((AbstractC17229a) abstractC17327t1).f50123m);
    }

    public C17198T3(C17198T3 c17198t3, Spliterator spliterator) {
        super(c17198t3, spliterator);
        this.f50046h = c17198t3.f50046h;
        this.f50047i = c17198t3.f50047i;
        this.f50048j = c17198t3.f50048j;
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: c */
    public final AbstractC17245d mo56378c(Spliterator spliterator) {
        return new C17198T3(this, spliterator);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo56377a() {
        /*
            r5 = this;
            boolean r0 = r5.m56462b()
            if (r0 != 0) goto L1c
            boolean r1 = r5.f50048j
            if (r1 == 0) goto L1c
            j$.util.stream.V2 r1 = p315j$.util.stream.EnumC17207V2.SIZED
            j$.util.stream.a r2 = r5.f50046h
            int r3 = r2.f50120j
            int r1 = r1.f50086e
            r3 = r3 & r1
            if (r3 != r1) goto L1c
            j$.util.Spliterator r1 = r5.f50147b
            long r1 = r2.mo56455k0(r1)
            goto L1e
        L1c:
            r1 = -1
        L1e:
            j$.util.stream.t1 r3 = r5.f50146a
            java.util.function.IntFunction r4 = r5.f50047i
            j$.util.stream.w0 r1 = r3.mo56439A0(r1, r4)
            j$.util.stream.a r2 = r5.f50046h
            j$.util.stream.R3 r2 = (p315j$.util.stream.InterfaceC17188R3) r2
            boolean r3 = r5.f50048j
            if (r3 == 0) goto L32
            if (r0 != 0) goto L32
            r0 = 1
            goto L33
        L32:
            r0 = 0
        L33:
            j$.util.stream.S3 r0 = r2.mo56356h(r1, r0)
            j$.util.stream.t1 r2 = r5.f50146a
            j$.util.Spliterator r3 = r5.f50147b
            r2.mo56445E0(r3, r0)
            j$.util.stream.E0 r1 = r1.build()
            long r2 = r1.count()
            r5.f50049k = r2
            long r2 = r0.mo56393h()
            r5.f50050l = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.util.stream.C17198T3.mo56377a():java.lang.Object");
    }
}
