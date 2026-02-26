package p315j$.util.concurrent;

import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Spliterator;
import p315j$.util.function.Consumer$CC;
import p315j$.util.stream.AbstractC17229a;
import p315j$.util.stream.AbstractC17311q0;
import p315j$.util.stream.AbstractC17327t1;
import p315j$.util.stream.C17279j3;
import p315j$.util.stream.C17291m0;
import p315j$.util.stream.C17321s0;
import p315j$.util.stream.EnumC17207V2;
import p315j$.util.stream.EnumC17212W2;
import p315j$.util.stream.EnumC17316r0;
import p315j$.util.stream.InterfaceC17134G3;

/* renamed from: j$.util.concurrent.t */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17072t implements BiConsumer, BiFunction, Consumer, Supplier, InterfaceC17134G3 {

    /* renamed from: a */
    public final /* synthetic */ int f49835a;

    /* renamed from: b */
    public final Object f49836b;

    /* renamed from: c */
    public final Object f49837c;

    public /* synthetic */ C17072t(int i11, Object obj, Object obj2) {
        this.f49835a = i11;
        this.f49836b = obj;
        this.f49837c = obj2;
    }

    public /* synthetic */ C17072t(BiFunction biFunction, Function function) {
        this.f49835a = 2;
        this.f49837c = biFunction;
        this.f49836b = function;
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f49835a) {
        }
        return AbstractC16906a.m55946c(this, biConsumer);
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        return AbstractC16906a.m55947d(this, function);
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f49835a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return ((Function) this.f49836b).apply(((BiFunction) this.f49837c).apply(obj, obj2));
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.f49835a) {
            case 0:
                ConcurrentMap concurrentMap = (ConcurrentMap) this.f49836b;
                BiFunction biFunction = (BiFunction) this.f49837c;
                while (!concurrentMap.replace(obj, obj2, biFunction.apply(obj, obj2)) && (obj2 = concurrentMap.get(obj)) != null) {
                }
            default:
                BiConsumer biConsumer = (BiConsumer) this.f49836b;
                BiConsumer biConsumer2 = (BiConsumer) this.f49837c;
                biConsumer.accept(obj, obj2);
                biConsumer2.accept(obj, obj2);
                break;
        }
    }

    @Override // java.util.function.Supplier
    public Object get() {
        return new C17291m0((EnumC17316r0) this.f49836b, (Predicate) this.f49837c);
    }

    public C17072t(EnumC17212W2 enumC17212W2, EnumC17316r0 enumC17316r0, Supplier supplier) {
        this.f49835a = 6;
        this.f49836b = enumC17316r0;
        this.f49837c = supplier;
    }

    @Override // p315j$.util.stream.InterfaceC17134G3
    /* renamed from: u */
    public int mo56321u() {
        return EnumC17207V2.f50080u | EnumC17207V2.f50077r;
    }

    @Override // p315j$.util.stream.InterfaceC17134G3
    /* renamed from: f */
    public Object mo56319f(AbstractC17229a abstractC17229a, Spliterator spliterator) {
        AbstractC17311q0 abstractC17311q0 = (AbstractC17311q0) ((Supplier) this.f49837c).get();
        abstractC17229a.mo56445E0(spliterator, abstractC17311q0);
        return Boolean.valueOf(abstractC17311q0.f50235b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p315j$.util.stream.InterfaceC17134G3
    /* renamed from: i */
    public Object mo56320i(AbstractC17327t1 abstractC17327t1, Spliterator spliterator) {
        return (Boolean) new C17321s0(this, (AbstractC17229a) abstractC17327t1, spliterator).invoke();
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public void m56376n(Object obj) {
        switch (this.f49835a) {
            case 3:
                Consumer consumer = (Consumer) this.f49836b;
                Consumer consumer2 = (Consumer) this.f49837c;
                consumer.m56376n(obj);
                consumer2.m56376n(obj);
                break;
            case 4:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f49836b;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f49837c;
                if (obj != null) {
                    concurrentHashMap.putIfAbsent(obj, Boolean.TRUE);
                    break;
                } else {
                    atomicBoolean.set(true);
                    break;
                }
            case 5:
            case 6:
            default:
                C17279j3 c17279j3 = (C17279j3) this.f49836b;
                Consumer consumer3 = (Consumer) this.f49837c;
                if (c17279j3.f50183b.putIfAbsent(obj != null ? obj : C17279j3.f50181d, Boolean.TRUE) == null) {
                    consumer3.m56376n(obj);
                    break;
                }
                break;
            case 7:
                ((BiConsumer) this.f49836b).accept(this.f49837c, obj);
                break;
        }
    }
}
