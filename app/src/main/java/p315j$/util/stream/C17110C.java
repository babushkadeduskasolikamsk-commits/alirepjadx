package p315j$.util.stream;

import java.util.function.Predicate;
import java.util.function.Supplier;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.C */
/* loaded from: classes2.dex */
public final class C17110C implements InterfaceC17134G3 {

    /* renamed from: a */
    public final int f49904a;

    /* renamed from: b */
    public final Object f49905b;

    /* renamed from: c */
    public final Predicate f49906c;

    /* renamed from: d */
    public final Supplier f49907d;

    public C17110C(boolean z11, EnumC17212W2 enumC17212W2, Object obj, Predicate predicate, Supplier supplier) {
        this.f49904a = (z11 ? 0 : EnumC17207V2.f50077r) | EnumC17207V2.f50080u;
        this.f49905b = obj;
        this.f49906c = predicate;
        this.f49907d = supplier;
    }

    @Override // p315j$.util.stream.InterfaceC17134G3
    /* renamed from: u */
    public final int mo56321u() {
        return this.f49904a;
    }

    @Override // p315j$.util.stream.InterfaceC17134G3
    /* renamed from: f */
    public final Object mo56319f(AbstractC17229a abstractC17229a, Spliterator spliterator) {
        InterfaceC17139H3 interfaceC17139H3 = (InterfaceC17139H3) this.f49907d.get();
        abstractC17229a.mo56445E0(spliterator, interfaceC17139H3);
        Object obj = interfaceC17139H3.get();
        return obj != null ? obj : this.f49905b;
    }

    @Override // p315j$.util.stream.InterfaceC17134G3
    /* renamed from: i */
    public final Object mo56320i(AbstractC17327t1 abstractC17327t1, Spliterator spliterator) {
        AbstractC17229a abstractC17229a = (AbstractC17229a) abstractC17327t1;
        return new C17140I(this, EnumC17207V2.ORDERED.m56428m(abstractC17229a.f50123m), abstractC17229a, spliterator).invoke();
    }
}
