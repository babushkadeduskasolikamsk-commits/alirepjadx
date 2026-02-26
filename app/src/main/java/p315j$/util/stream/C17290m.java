package p315j$.util.stream;

import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntFunction;
import p315j$.time.C16944d;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.concurrent.C17072t;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.util.stream.m */
/* loaded from: classes2.dex */
public final class C17290m extends AbstractC17226Z1 {
    /* renamed from: U0 */
    public static C17141I0 m56477U0(AbstractC17327t1 abstractC17327t1, Spliterator spliterator) {
        C16944d c16944d = new C16944d(20);
        C16944d c16944d2 = new C16944d(21);
        C16944d c16944d3 = new C16944d(22);
        Objects.requireNonNull(c16944d);
        Objects.requireNonNull(c16944d2);
        Objects.requireNonNull(c16944d3);
        return new C17141I0((Collection) new C17352y1(EnumC17212W2.REFERENCE, c16944d3, c16944d2, c16944d, 3).mo56320i(abstractC17327t1, spliterator));
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: N0 */
    public final InterfaceC17121E0 mo56353N0(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, IntFunction intFunction) {
        AbstractC17229a abstractC17229a = (AbstractC17229a) abstractC17327t1;
        if (EnumC17207V2.DISTINCT.m56428m(abstractC17229a.f50123m)) {
            return abstractC17327t1.mo56454j0(spliterator, false, intFunction);
        }
        if (EnumC17207V2.ORDERED.m56428m(abstractC17229a.f50123m)) {
            return m56477U0(abstractC17327t1, spliterator);
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        C17072t c17072t = new C17072t(4, atomicBoolean, concurrentHashMap);
        Objects.requireNonNull(c17072t);
        new C17165N(c17072t, false).m56412a(abstractC17327t1, spliterator);
        Collection collectionKeySet = concurrentHashMap.keySet();
        if (atomicBoolean.get()) {
            HashSet hashSet = new HashSet(collectionKeySet);
            hashSet.add(null);
            collectionKeySet = hashSet;
        }
        return new C17141I0(collectionKeySet);
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: O0 */
    public final Spliterator mo56354O0(AbstractC17229a abstractC17229a, Spliterator spliterator) {
        if (EnumC17207V2.DISTINCT.m56428m(abstractC17229a.f50123m)) {
            return abstractC17229a.mo56447G0(spliterator);
        }
        if (EnumC17207V2.ORDERED.m56428m(abstractC17229a.f50123m)) {
            return m56477U0(abstractC17229a, spliterator).spliterator();
        }
        return new C17279j3(abstractC17229a.mo56447G0(spliterator), new ConcurrentHashMap());
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: Q0 */
    public final InterfaceC17278j2 mo56355Q0(int i11, InterfaceC17278j2 interfaceC17278j2) {
        Objects.requireNonNull(interfaceC17278j2);
        if (EnumC17207V2.DISTINCT.m56428m(i11)) {
            return interfaceC17278j2;
        }
        if (EnumC17207V2.SORTED.m56428m(i11)) {
            return new C17280k(interfaceC17278j2);
        }
        return new C17285l(interfaceC17278j2);
    }
}
