package p315j$.util.stream;

import java.util.function.IntFunction;
import java.util.function.Supplier;
import p315j$.time.C16944d;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.a */
/* loaded from: classes2.dex */
public abstract class AbstractC17229a extends AbstractC17327t1 implements BaseStream {

    /* renamed from: h */
    public final AbstractC17229a f50118h;

    /* renamed from: i */
    public final AbstractC17229a f50119i;

    /* renamed from: j */
    public final int f50120j;

    /* renamed from: k */
    public final AbstractC17229a f50121k;

    /* renamed from: l */
    public int f50122l;

    /* renamed from: m */
    public int f50123m;

    /* renamed from: n */
    public Spliterator f50124n;

    /* renamed from: o */
    public Supplier f50125o;

    /* renamed from: p */
    public boolean f50126p;

    /* renamed from: q */
    public final boolean f50127q;

    /* renamed from: r */
    public Runnable f50128r;

    /* renamed from: s */
    public boolean f50129s;

    /* renamed from: J0 */
    public abstract InterfaceC17121E0 mo56440J0(AbstractC17229a abstractC17229a, Spliterator spliterator, boolean z11, IntFunction intFunction);

    /* renamed from: K0 */
    public abstract boolean mo56441K0(Spliterator spliterator, InterfaceC17278j2 interfaceC17278j2);

    /* renamed from: L0 */
    public abstract EnumC17212W2 mo56442L0();

    /* renamed from: M0 */
    public abstract Spliterator mo56430M0(Supplier supplier);

    /* renamed from: P0 */
    public abstract boolean mo56431P0();

    /* renamed from: Q0 */
    public abstract InterfaceC17278j2 mo56355Q0(int i11, InterfaceC17278j2 interfaceC17278j2);

    /* renamed from: T0 */
    public abstract Spliterator mo56443T0(AbstractC17229a abstractC17229a, Supplier supplier, boolean z11);

    public AbstractC17229a(Spliterator spliterator, int i11, boolean z11) {
        this.f50119i = null;
        this.f50124n = spliterator;
        this.f50118h = this;
        int i12 = EnumC17207V2.f50066g & i11;
        this.f50120j = i12;
        this.f50123m = (~(i12 << 1)) & EnumC17207V2.f50071l;
        this.f50122l = 0;
        this.f50129s = z11;
    }

    public AbstractC17229a(AbstractC17229a abstractC17229a, int i11) {
        if (abstractC17229a.f50126p) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        abstractC17229a.f50126p = true;
        abstractC17229a.f50121k = this;
        this.f50119i = abstractC17229a;
        this.f50120j = EnumC17207V2.f50067h & i11;
        this.f50123m = EnumC17207V2.m56424h(i11, abstractC17229a.f50123m);
        AbstractC17229a abstractC17229a2 = abstractC17229a.f50118h;
        this.f50118h = abstractC17229a2;
        if (mo56431P0()) {
            abstractC17229a2.f50127q = true;
        }
        this.f50122l = abstractC17229a.f50122l + 1;
    }

    public AbstractC17229a(Supplier supplier, int i11, boolean z11) {
        this.f50119i = null;
        this.f50125o = supplier;
        this.f50118h = this;
        int i12 = EnumC17207V2.f50066g & i11;
        this.f50120j = i12;
        this.f50123m = (~(i12 << 1)) & EnumC17207V2.f50071l;
        this.f50122l = 0;
        this.f50129s = z11;
    }

    /* renamed from: H0 */
    public final Object m56448H0(InterfaceC17134G3 interfaceC17134G3) {
        if (this.f50126p) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f50126p = true;
        if (this.f50118h.f50129s) {
            return interfaceC17134G3.mo56320i(this, m56450R0(interfaceC17134G3.mo56321u()));
        }
        return interfaceC17134G3.mo56319f(this, m56450R0(interfaceC17134G3.mo56321u()));
    }

    /* renamed from: I0 */
    public final InterfaceC17121E0 m56449I0(IntFunction intFunction) {
        if (this.f50126p) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f50126p = true;
        if (this.f50118h.f50129s && this.f50119i != null && mo56431P0()) {
            this.f50122l = 0;
            AbstractC17229a abstractC17229a = this.f50119i;
            return mo56353N0(abstractC17229a, abstractC17229a.m56450R0(0), intFunction);
        }
        return mo56454j0(m56450R0(0), true, intFunction);
    }

    /* renamed from: S0 */
    public final Spliterator m56451S0() {
        AbstractC17229a abstractC17229a = this.f50118h;
        if (this != abstractC17229a) {
            throw new IllegalStateException();
        }
        if (this.f50126p) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f50126p = true;
        Spliterator spliterator = abstractC17229a.f50124n;
        if (spliterator != null) {
            abstractC17229a.f50124n = null;
            return spliterator;
        }
        Supplier supplier = abstractC17229a.f50125o;
        if (supplier != null) {
            Spliterator spliterator2 = (Spliterator) supplier.get();
            this.f50118h.f50125o = null;
            return spliterator2;
        }
        throw new IllegalStateException("source already consumed or closed");
    }

    public final BaseStream sequential() {
        this.f50118h.f50129s = false;
        return this;
    }

    public final BaseStream parallel() {
        this.f50118h.f50129s = true;
        return this;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f50126p = true;
        this.f50125o = null;
        this.f50124n = null;
        AbstractC17229a abstractC17229a = this.f50118h;
        Runnable runnable = abstractC17229a.f50128r;
        if (runnable != null) {
            abstractC17229a.f50128r = null;
            runnable.run();
        }
    }

    @Override // p315j$.util.stream.BaseStream
    public final BaseStream onClose(Runnable runnable) {
        if (this.f50126p) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        Objects.requireNonNull(runnable);
        AbstractC17229a abstractC17229a = this.f50118h;
        Runnable runnable2 = abstractC17229a.f50128r;
        if (runnable2 != null) {
            runnable = new RunnableC17129F3(runnable2, runnable);
        }
        abstractC17229a.f50128r = runnable;
        return this;
    }

    public Spliterator spliterator() {
        if (this.f50126p) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f50126p = true;
        AbstractC17229a abstractC17229a = this.f50118h;
        if (this == abstractC17229a) {
            Spliterator spliterator = abstractC17229a.f50124n;
            if (spliterator != null) {
                abstractC17229a.f50124n = null;
                return spliterator;
            }
            Supplier supplier = abstractC17229a.f50125o;
            if (supplier != null) {
                abstractC17229a.f50125o = null;
                return mo56430M0(supplier);
            }
            throw new IllegalStateException("source already consumed or closed");
        }
        return mo56443T0(this, new C17086g(this, 1), abstractC17229a.f50129s);
    }

    @Override // p315j$.util.stream.BaseStream
    public final boolean isParallel() {
        return this.f50118h.f50129s;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: j0 */
    public final InterfaceC17121E0 mo56454j0(Spliterator spliterator, boolean z11, IntFunction intFunction) {
        if (this.f50118h.f50129s) {
            return mo56440J0(this, spliterator, z11, intFunction);
        }
        InterfaceC17341w0 interfaceC17341w0Mo56439A0 = mo56439A0(mo56455k0(spliterator), intFunction);
        mo56445E0(spliterator, interfaceC17341w0Mo56439A0);
        return interfaceC17341w0Mo56439A0.build();
    }

    /* renamed from: R0 */
    public final Spliterator m56450R0(int i11) {
        int i12;
        int i13;
        AbstractC17229a abstractC17229a = this.f50118h;
        Spliterator spliteratorMo56354O0 = abstractC17229a.f50124n;
        if (spliteratorMo56354O0 != null) {
            abstractC17229a.f50124n = null;
        } else {
            Supplier supplier = abstractC17229a.f50125o;
            if (supplier != null) {
                spliteratorMo56354O0 = (Spliterator) supplier.get();
                this.f50118h.f50125o = null;
            } else {
                throw new IllegalStateException("source already consumed or closed");
            }
        }
        AbstractC17229a abstractC17229a2 = this.f50118h;
        if (abstractC17229a2.f50129s && abstractC17229a2.f50127q) {
            AbstractC17229a abstractC17229a3 = abstractC17229a2.f50121k;
            int i14 = 1;
            while (abstractC17229a2 != this) {
                int i15 = abstractC17229a3.f50120j;
                if (abstractC17229a3.mo56431P0()) {
                    if (EnumC17207V2.SHORT_CIRCUIT.m56428m(i15)) {
                        i15 &= ~EnumC17207V2.f50080u;
                    }
                    spliteratorMo56354O0 = abstractC17229a3.mo56354O0(abstractC17229a2, spliteratorMo56354O0);
                    if (spliteratorMo56354O0.hasCharacteristics(64)) {
                        i12 = (~EnumC17207V2.f50079t) & i15;
                        i13 = EnumC17207V2.f50078s;
                    } else {
                        i12 = (~EnumC17207V2.f50078s) & i15;
                        i13 = EnumC17207V2.f50079t;
                    }
                    i15 = i12 | i13;
                    i14 = 0;
                }
                int i16 = i14 + 1;
                abstractC17229a3.f50122l = i14;
                abstractC17229a3.f50123m = EnumC17207V2.m56424h(i15, abstractC17229a2.f50123m);
                AbstractC17229a abstractC17229a4 = abstractC17229a3;
                abstractC17229a3 = abstractC17229a3.f50121k;
                abstractC17229a2 = abstractC17229a4;
                i14 = i16;
            }
        }
        if (i11 != 0) {
            this.f50123m = EnumC17207V2.m56424h(i11, this.f50123m);
        }
        return spliteratorMo56354O0;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: k0 */
    public final long mo56455k0(Spliterator spliterator) {
        if (EnumC17207V2.SIZED.m56428m(this.f50123m)) {
            return spliterator.getExactSizeIfKnown();
        }
        return -1L;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: E0 */
    public final InterfaceC17278j2 mo56445E0(Spliterator spliterator, InterfaceC17278j2 interfaceC17278j2) {
        mo56452f0(spliterator, mo56446F0((InterfaceC17278j2) Objects.requireNonNull(interfaceC17278j2)));
        return interfaceC17278j2;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: f0 */
    public final void mo56452f0(Spliterator spliterator, InterfaceC17278j2 interfaceC17278j2) {
        Objects.requireNonNull(interfaceC17278j2);
        if (!EnumC17207V2.SHORT_CIRCUIT.m56428m(this.f50123m)) {
            interfaceC17278j2.mo56346c(spliterator.getExactSizeIfKnown());
            spliterator.forEachRemaining(interfaceC17278j2);
            interfaceC17278j2.end();
            return;
        }
        mo56453g0(spliterator, interfaceC17278j2);
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: g0 */
    public final boolean mo56453g0(Spliterator spliterator, InterfaceC17278j2 interfaceC17278j2) {
        AbstractC17229a abstractC17229a = this;
        while (abstractC17229a.f50122l > 0) {
            abstractC17229a = abstractC17229a.f50119i;
        }
        interfaceC17278j2.mo56346c(spliterator.getExactSizeIfKnown());
        boolean zMo56441K0 = abstractC17229a.mo56441K0(spliterator, interfaceC17278j2);
        interfaceC17278j2.end();
        return zMo56441K0;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: F0 */
    public final InterfaceC17278j2 mo56446F0(InterfaceC17278j2 interfaceC17278j2) {
        Objects.requireNonNull(interfaceC17278j2);
        for (AbstractC17229a abstractC17229a = this; abstractC17229a.f50122l > 0; abstractC17229a = abstractC17229a.f50119i) {
            interfaceC17278j2 = abstractC17229a.mo56355Q0(abstractC17229a.f50119i.f50123m, interfaceC17278j2);
        }
        return interfaceC17278j2;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: G0 */
    public final Spliterator mo56447G0(Spliterator spliterator) {
        return this.f50122l == 0 ? spliterator : mo56443T0(this, new C17086g(spliterator, 2), this.f50118h.f50129s);
    }

    /* renamed from: N0 */
    public InterfaceC17121E0 mo56353N0(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, IntFunction intFunction) {
        throw new UnsupportedOperationException("Parallel evaluation is not supported");
    }

    /* renamed from: O0 */
    public Spliterator mo56354O0(AbstractC17229a abstractC17229a, Spliterator spliterator) {
        return mo56353N0(abstractC17229a, spliterator, new C16944d(12)).spliterator();
    }
}
