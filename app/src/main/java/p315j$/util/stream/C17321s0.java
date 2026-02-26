package p315j$.util.stream;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import p315j$.util.Spliterator;
import p315j$.util.concurrent.C17072t;

/* renamed from: j$.util.stream.s0 */
/* loaded from: classes2.dex */
public final class C17321s0 extends AbstractC17235b {

    /* renamed from: j */
    public final C17072t f50246j;

    public C17321s0(C17072t c17072t, AbstractC17229a abstractC17229a, Spliterator spliterator) {
        super(abstractC17229a, spliterator);
        this.f50246j = c17072t;
    }

    public C17321s0(C17321s0 c17321s0, Spliterator spliterator) {
        super(c17321s0, spliterator);
        this.f50246j = c17321s0.f50246j;
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: c */
    public final AbstractC17245d mo56378c(Spliterator spliterator) {
        return new C17321s0(this, spliterator);
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: a */
    public final Object mo56377a() {
        AbstractC17327t1 abstractC17327t1 = this.f50146a;
        AbstractC17311q0 abstractC17311q0 = (AbstractC17311q0) ((Supplier) this.f50246j.f49837c).get();
        abstractC17327t1.mo56445E0(this.f50147b, abstractC17311q0);
        boolean z11 = abstractC17311q0.f50235b;
        if (z11 == ((EnumC17316r0) this.f50246j.f49836b).f50242b) {
            Boolean boolValueOf = Boolean.valueOf(z11);
            AtomicReference atomicReference = this.f50134h;
            while (!atomicReference.compareAndSet(null, boolValueOf) && atomicReference.get() == null) {
            }
        }
        return null;
    }

    @Override // p315j$.util.stream.AbstractC17235b
    /* renamed from: h */
    public final Object mo56379h() {
        return Boolean.valueOf(!((EnumC17316r0) this.f50246j.f49836b).f50242b);
    }
}
