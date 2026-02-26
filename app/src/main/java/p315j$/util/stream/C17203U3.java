package p315j$.util.stream;

import java.util.function.IntFunction;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.U3 */
/* loaded from: classes2.dex */
public final class C17203U3 extends AbstractC17235b {

    /* renamed from: j */
    public final AbstractC17229a f50055j;

    /* renamed from: k */
    public final IntFunction f50056k;

    /* renamed from: l */
    public final boolean f50057l;

    /* renamed from: m */
    public long f50058m;

    /* renamed from: n */
    public boolean f50059n;

    /* renamed from: o */
    public volatile boolean f50060o;

    @Override // p315j$.util.stream.AbstractC17235b
    /* renamed from: f */
    public final void mo56423f() {
        this.f50135i = true;
        if (this.f50057l && this.f50060o) {
            mo56458d(AbstractC17327t1.m56522i0(this.f50055j.mo56442L0()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    @Override // p315j$.util.stream.AbstractC17245d, java.util.concurrent.CountedCompleter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCompletion(java.util.concurrent.CountedCompleter r9) {
        /*
            r8 = this;
            j$.util.stream.d r0 = r8.f50149d
            if (r0 != 0) goto L6
            goto L8b
        L6:
            j$.util.stream.U3 r0 = (p315j$.util.stream.C17203U3) r0
            boolean r0 = r0.f50059n
            j$.util.stream.d r1 = r8.f50150e
            j$.util.stream.U3 r1 = (p315j$.util.stream.C17203U3) r1
            boolean r1 = r1.f50059n
            r0 = r0 | r1
            r8.f50059n = r0
            boolean r0 = r8.f50057l
            r1 = 0
            if (r0 == 0) goto L2a
            boolean r0 = r8.f50135i
            if (r0 == 0) goto L2a
            r8.f50058m = r1
            j$.util.stream.a r0 = r8.f50055j
            j$.util.stream.W2 r0 = r0.mo56442L0()
            j$.util.stream.X0 r0 = p315j$.util.stream.AbstractC17327t1.m56522i0(r0)
            goto L88
        L2a:
            boolean r0 = r8.f50057l
            if (r0 == 0) goto L41
            j$.util.stream.d r0 = r8.f50149d
            j$.util.stream.U3 r0 = (p315j$.util.stream.C17203U3) r0
            boolean r3 = r0.f50059n
            if (r3 == 0) goto L41
            long r1 = r0.f50058m
            r8.f50058m = r1
            java.lang.Object r0 = r0.m56460i()
            j$.util.stream.E0 r0 = (p315j$.util.stream.InterfaceC17121E0) r0
            goto L88
        L41:
            j$.util.stream.d r0 = r8.f50149d
            j$.util.stream.U3 r0 = (p315j$.util.stream.C17203U3) r0
            long r3 = r0.f50058m
            j$.util.stream.d r5 = r8.f50150e
            j$.util.stream.U3 r5 = (p315j$.util.stream.C17203U3) r5
            long r6 = r5.f50058m
            long r3 = r3 + r6
            r8.f50058m = r3
            long r3 = r0.f50058m
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 != 0) goto L5d
            java.lang.Object r0 = r5.m56460i()
            j$.util.stream.E0 r0 = (p315j$.util.stream.InterfaceC17121E0) r0
            goto L88
        L5d:
            long r3 = r5.f50058m
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 != 0) goto L6a
            java.lang.Object r0 = r0.m56460i()
            j$.util.stream.E0 r0 = (p315j$.util.stream.InterfaceC17121E0) r0
            goto L88
        L6a:
            j$.util.stream.a r0 = r8.f50055j
            j$.util.stream.W2 r0 = r0.mo56442L0()
            j$.util.stream.d r1 = r8.f50149d
            j$.util.stream.U3 r1 = (p315j$.util.stream.C17203U3) r1
            java.lang.Object r1 = r1.m56460i()
            j$.util.stream.E0 r1 = (p315j$.util.stream.InterfaceC17121E0) r1
            j$.util.stream.d r2 = r8.f50150e
            j$.util.stream.U3 r2 = (p315j$.util.stream.C17203U3) r2
            java.lang.Object r2 = r2.m56460i()
            j$.util.stream.E0 r2 = (p315j$.util.stream.InterfaceC17121E0) r2
            j$.util.stream.G0 r0 = p315j$.util.stream.AbstractC17327t1.m56520e0(r0, r1, r2)
        L88:
            r8.mo56458d(r0)
        L8b:
            r0 = 1
            r8.f50060o = r0
            super.onCompletion(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.util.stream.C17203U3.onCompletion(java.util.concurrent.CountedCompleter):void");
    }

    public C17203U3(AbstractC17229a abstractC17229a, AbstractC17327t1 abstractC17327t1, Spliterator spliterator, IntFunction intFunction) {
        super(abstractC17327t1, spliterator);
        this.f50055j = abstractC17229a;
        this.f50056k = intFunction;
        this.f50057l = EnumC17207V2.ORDERED.m56428m(((AbstractC17229a) abstractC17327t1).f50123m);
    }

    public C17203U3(C17203U3 c17203u3, Spliterator spliterator) {
        super(c17203u3, spliterator);
        this.f50055j = c17203u3.f50055j;
        this.f50056k = c17203u3.f50056k;
        this.f50057l = c17203u3.f50057l;
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: c */
    public final AbstractC17245d mo56378c(Spliterator spliterator) {
        return new C17203U3(this, spliterator);
    }

    @Override // p315j$.util.stream.AbstractC17235b
    /* renamed from: h */
    public final Object mo56379h() {
        return AbstractC17327t1.m56522i0(this.f50055j.mo56442L0());
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: a */
    public final Object mo56377a() {
        InterfaceC17341w0 interfaceC17341w0Mo56439A0 = this.f50146a.mo56439A0(-1L, this.f50056k);
        InterfaceC17278j2 interfaceC17278j2Mo56355Q0 = this.f50055j.mo56355Q0(((AbstractC17229a) this.f50146a).f50123m, interfaceC17341w0Mo56439A0);
        AbstractC17327t1 abstractC17327t1 = this.f50146a;
        boolean zMo56453g0 = abstractC17327t1.mo56453g0(this.f50147b, abstractC17327t1.mo56446F0(interfaceC17278j2Mo56355Q0));
        this.f50059n = zMo56453g0;
        if (zMo56453g0) {
            m56459g();
        }
        InterfaceC17121E0 interfaceC17121E0Build = interfaceC17341w0Mo56439A0.build();
        this.f50058m = interfaceC17121E0Build.count();
        return interfaceC17121E0Build;
    }
}
