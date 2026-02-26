package p315j$.util.stream;

import java.util.function.IntFunction;
import p315j$.util.InterfaceC17024B;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.r2 */
/* loaded from: classes2.dex */
public final class C17318r2 extends AbstractC17345x {

    /* renamed from: t */
    public final /* synthetic */ long f50243t;

    /* renamed from: u */
    public final /* synthetic */ long f50244u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17318r2(AbstractC17355z abstractC17355z, int i11, long j11, long j12) {
        super(abstractC17355z, i11);
        this.f50243t = j11;
        this.f50244u = j12;
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: O0 */
    public final Spliterator mo56354O0(AbstractC17229a abstractC17229a, Spliterator spliterator) {
        long jMo56455k0 = abstractC17229a.mo56455k0(spliterator);
        if (jMo56455k0 > 0 && spliterator.hasCharacteristics(16384)) {
            InterfaceC17024B interfaceC17024B = (InterfaceC17024B) abstractC17229a.mo56447G0(spliterator);
            long j11 = this.f50243t;
            return new C17314q3(interfaceC17024B, j11, AbstractC17327t1.m56515Z(j11, this.f50244u));
        }
        if (EnumC17207V2.ORDERED.m56428m(abstractC17229a.f50123m)) {
            return ((InterfaceC17121E0) new C17328t2(this, abstractC17229a, spliterator, new C17230a0(19), this.f50243t, this.f50244u).invoke()).spliterator();
        }
        InterfaceC17024B interfaceC17024B2 = (InterfaceC17024B) abstractC17229a.mo56447G0(spliterator);
        long j12 = this.f50243t;
        long j13 = this.f50244u;
        if (j12 <= jMo56455k0) {
            long jMin = jMo56455k0 - j12;
            if (j13 >= 0) {
                jMin = Math.min(j13, jMin);
            }
            j13 = jMin;
            j12 = 0;
        }
        return new C17344w3(interfaceC17024B2, j12, j13);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: N0 */
    public final InterfaceC17121E0 mo56353N0(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, IntFunction intFunction) {
        long jMin;
        long j11;
        long jMo56455k0 = abstractC17327t1.mo56455k0(spliterator);
        if (jMo56455k0 > 0 && spliterator.hasCharacteristics(16384)) {
            AbstractC17229a abstractC17229a = (AbstractC17229a) abstractC17327t1;
            while (abstractC17229a.f50122l > 0) {
                abstractC17229a = abstractC17229a.f50119i;
            }
            return AbstractC17327t1.m56517b0(abstractC17327t1, AbstractC17327t1.m56513X(abstractC17229a.mo56442L0(), spliterator, this.f50243t, this.f50244u), true);
        }
        if (!EnumC17207V2.ORDERED.m56428m(((AbstractC17229a) abstractC17327t1).f50123m)) {
            InterfaceC17024B interfaceC17024B = (InterfaceC17024B) abstractC17327t1.mo56447G0(spliterator);
            long j12 = this.f50243t;
            long j13 = this.f50244u;
            if (j12 <= jMo56455k0) {
                long j14 = jMo56455k0 - j12;
                jMin = j13 >= 0 ? Math.min(j13, j14) : j14;
                j11 = 0;
            } else {
                jMin = j13;
                j11 = j12;
            }
            return AbstractC17327t1.m56517b0(this, new C17344w3(interfaceC17024B, j11, jMin), true);
        }
        return (InterfaceC17121E0) new C17328t2(this, abstractC17327t1, spliterator, intFunction, this.f50243t, this.f50244u).invoke();
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: Q0 */
    public final InterfaceC17278j2 mo56355Q0(int i11, InterfaceC17278j2 interfaceC17278j2) {
        return new C17313q2(this, interfaceC17278j2);
    }
}
