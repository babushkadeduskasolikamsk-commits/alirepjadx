package p315j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.t2 */
/* loaded from: classes2.dex */
public final class C17328t2 extends AbstractC17235b {

    /* renamed from: j */
    public final AbstractC17229a f50260j;

    /* renamed from: k */
    public final IntFunction f50261k;

    /* renamed from: l */
    public final long f50262l;

    /* renamed from: m */
    public final long f50263m;

    /* renamed from: n */
    public long f50264n;

    /* renamed from: o */
    public volatile boolean f50265o;

    @Override // p315j$.util.stream.AbstractC17235b
    /* renamed from: f */
    public final void mo56423f() {
        this.f50135i = true;
        if (this.f50265o) {
            mo56458d(AbstractC17327t1.m56522i0(this.f50260j.mo56442L0()));
        }
    }

    @Override // p315j$.util.stream.AbstractC17245d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        C17328t2 c17328t2;
        InterfaceC17121E0 interfaceC17121E0M56522i0;
        AbstractC17245d abstractC17245d = this.f50149d;
        if (abstractC17245d != null) {
            this.f50264n = ((C17328t2) abstractC17245d).f50264n + ((C17328t2) this.f50150e).f50264n;
            if (this.f50135i) {
                this.f50264n = 0L;
                interfaceC17121E0M56522i0 = AbstractC17327t1.m56522i0(this.f50260j.mo56442L0());
            } else {
                interfaceC17121E0M56522i0 = this.f50264n == 0 ? AbstractC17327t1.m56522i0(this.f50260j.mo56442L0()) : ((C17328t2) this.f50149d).f50264n == 0 ? (InterfaceC17121E0) ((C17328t2) this.f50150e).m56460i() : AbstractC17327t1.m56520e0(this.f50260j.mo56442L0(), (InterfaceC17121E0) ((C17328t2) this.f50149d).m56460i(), (InterfaceC17121E0) ((C17328t2) this.f50150e).m56460i());
            }
            InterfaceC17121E0 interfaceC17121E0Mo56368i = interfaceC17121E0M56522i0;
            if (m56462b()) {
                interfaceC17121E0Mo56368i = interfaceC17121E0Mo56368i.mo56368i(this.f50262l, this.f50263m >= 0 ? Math.min(interfaceC17121E0Mo56368i.count(), this.f50262l + this.f50263m) : this.f50264n, this.f50261k);
            }
            mo56458d(interfaceC17121E0Mo56368i);
            this.f50265o = true;
        }
        if (this.f50263m >= 0 && !m56462b()) {
            long j11 = this.f50262l + this.f50263m;
            long jM56538j = this.f50265o ? this.f50264n : m56538j(j11);
            if (jM56538j >= j11) {
                m56459g();
            } else {
                C17328t2 c17328t22 = (C17328t2) ((AbstractC17245d) getCompleter());
                C17328t2 c17328t23 = this;
                while (true) {
                    if (c17328t22 == null) {
                        if (jM56538j >= j11) {
                            break;
                        }
                    } else {
                        if (c17328t23 == c17328t22.f50150e && (c17328t2 = (C17328t2) c17328t22.f50149d) != null) {
                            long jM56538j2 = c17328t2.m56538j(j11) + jM56538j;
                            if (jM56538j2 >= j11) {
                                break;
                            } else {
                                jM56538j = jM56538j2;
                            }
                        }
                        c17328t23 = c17328t22;
                        c17328t22 = (C17328t2) ((AbstractC17245d) c17328t22.getCompleter());
                    }
                }
                m56459g();
            }
        }
        super.onCompletion(countedCompleter);
    }

    public C17328t2(AbstractC17229a abstractC17229a, AbstractC17327t1 abstractC17327t1, Spliterator spliterator, IntFunction intFunction, long j11, long j12) {
        super(abstractC17327t1, spliterator);
        this.f50260j = abstractC17229a;
        this.f50261k = intFunction;
        this.f50262l = j11;
        this.f50263m = j12;
    }

    public C17328t2(C17328t2 c17328t2, Spliterator spliterator) {
        super(c17328t2, spliterator);
        this.f50260j = c17328t2.f50260j;
        this.f50261k = c17328t2.f50261k;
        this.f50262l = c17328t2.f50262l;
        this.f50263m = c17328t2.f50263m;
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: c */
    public final AbstractC17245d mo56378c(Spliterator spliterator) {
        return new C17328t2(this, spliterator);
    }

    @Override // p315j$.util.stream.AbstractC17235b
    /* renamed from: h */
    public final Object mo56379h() {
        return AbstractC17327t1.m56522i0(this.f50260j.mo56442L0());
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: a */
    public final Object mo56377a() {
        if (m56462b()) {
            EnumC17207V2 enumC17207V2 = EnumC17207V2.SIZED;
            AbstractC17229a abstractC17229a = this.f50260j;
            int i11 = abstractC17229a.f50120j;
            int i12 = enumC17207V2.f50086e;
            InterfaceC17341w0 interfaceC17341w0Mo56439A0 = this.f50260j.mo56439A0((i11 & i12) == i12 ? abstractC17229a.mo56455k0(this.f50147b) : -1L, this.f50261k);
            InterfaceC17278j2 interfaceC17278j2Mo56355Q0 = this.f50260j.mo56355Q0(((AbstractC17229a) this.f50146a).f50123m, interfaceC17341w0Mo56439A0);
            AbstractC17327t1 abstractC17327t1 = this.f50146a;
            abstractC17327t1.mo56453g0(this.f50147b, abstractC17327t1.mo56446F0(interfaceC17278j2Mo56355Q0));
            return interfaceC17341w0Mo56439A0.build();
        }
        InterfaceC17341w0 interfaceC17341w0Mo56439A02 = this.f50260j.mo56439A0(-1L, this.f50261k);
        if (this.f50262l == 0) {
            InterfaceC17278j2 interfaceC17278j2Mo56355Q02 = this.f50260j.mo56355Q0(((AbstractC17229a) this.f50146a).f50123m, interfaceC17341w0Mo56439A02);
            AbstractC17327t1 abstractC17327t12 = this.f50146a;
            abstractC17327t12.mo56453g0(this.f50147b, abstractC17327t12.mo56446F0(interfaceC17278j2Mo56355Q02));
        } else {
            this.f50146a.mo56445E0(this.f50147b, interfaceC17341w0Mo56439A02);
        }
        InterfaceC17121E0 interfaceC17121E0Build = interfaceC17341w0Mo56439A02.build();
        this.f50264n = interfaceC17121E0Build.count();
        this.f50265o = true;
        this.f50147b = null;
        return interfaceC17121E0Build;
    }

    /* renamed from: j */
    public final long m56538j(long j11) {
        if (this.f50265o) {
            return this.f50264n;
        }
        C17328t2 c17328t2 = (C17328t2) this.f50149d;
        C17328t2 c17328t22 = (C17328t2) this.f50150e;
        if (c17328t2 == null || c17328t22 == null) {
            return this.f50264n;
        }
        long jM56538j = c17328t2.m56538j(j11);
        return jM56538j >= j11 ? jM56538j : c17328t22.m56538j(j11) + jM56538j;
    }
}
