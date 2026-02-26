package p315j$.util.function;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleFunction;
import java.util.function.Function;
import java.util.function.LongFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17079f;
import p315j$.util.Spliterator;
import p315j$.util.stream.AbstractC17229a;
import p315j$.util.stream.C17100A;
import p315j$.util.stream.C17105B;
import p315j$.util.stream.C17124E3;
import p315j$.util.stream.C17276j0;
import p315j$.util.stream.C17281k0;
import p315j$.util.stream.C17289l3;
import p315j$.util.stream.C17299n3;
import p315j$.util.stream.C17309p3;
import p315j$.util.stream.DoubleStream;
import p315j$.util.stream.EnumC17202U2;
import p315j$.util.stream.IntStream;
import p315j$.util.stream.InterfaceC17278j2;
import p315j$.util.stream.LongStream;
import p315j$.util.stream.Stream;

/* renamed from: j$.util.function.g */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17086g implements Predicate, Supplier, DoubleFunction, Function, LongFunction, Consumer, BooleanSupplier {

    /* renamed from: a */
    public final /* synthetic */ int f49868a;

    /* renamed from: b */
    public Object f49869b;

    public /* synthetic */ C17086g(int i11) {
        this.f49868a = i11;
    }

    public /* synthetic */ C17086g(Object obj, int i11) {
        this.f49868a = i11;
        this.f49869b = obj;
    }

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        switch (this.f49868a) {
            case 6:
                ((InterfaceC17278j2) this.f49869b).accept((InterfaceC17278j2) obj);
                break;
            default:
                ((List) this.f49869b).add(obj);
                break;
        }
    }

    public /* synthetic */ Predicate and(Predicate predicate) {
        return AbstractC16906a.m55945b(this, predicate);
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f49868a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public /* synthetic */ Function andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    public /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }

    /* renamed from: or */
    public /* synthetic */ Predicate m56328or(Predicate predicate) {
        return AbstractC16906a.m55964u(this, predicate);
    }

    public Predicate negate() {
        return new C17086g(this, 0);
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        return !((Predicate) this.f49869b).test(obj);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Object objApply = ((Function) this.f49869b).apply(obj);
        if (objApply == null) {
            return null;
        }
        if (objApply instanceof Stream) {
            return Stream.Wrapper.convert((Stream) objApply);
        }
        if (objApply instanceof java.util.stream.Stream) {
            return Stream.VivifiedWrapper.convert((java.util.stream.Stream) objApply);
        }
        if (objApply instanceof IntStream) {
            return IntStream.Wrapper.convert((IntStream) objApply);
        }
        if (objApply instanceof java.util.stream.IntStream) {
            return IntStream.VivifiedWrapper.convert((java.util.stream.IntStream) objApply);
        }
        if (objApply instanceof DoubleStream) {
            return C17105B.m56348f((DoubleStream) objApply);
        }
        if (objApply instanceof java.util.stream.DoubleStream) {
            return C17100A.m56334f((java.util.stream.DoubleStream) objApply);
        }
        if (objApply instanceof LongStream) {
            return C17281k0.m56471f((LongStream) objApply);
        }
        if (objApply instanceof java.util.stream.LongStream) {
            return C17276j0.m56470f((java.util.stream.LongStream) objApply);
        }
        C17079f.m56325a(objApply.getClass(), "java.util.stream.*Stream");
        throw null;
    }

    @Override // java.util.function.DoubleFunction
    public Object apply(double d11) {
        Object objApply = ((DoubleFunction) this.f49869b).apply(d11);
        if (objApply == null) {
            return null;
        }
        if (objApply instanceof DoubleStream) {
            return C17105B.m56348f((DoubleStream) objApply);
        }
        if (objApply instanceof java.util.stream.DoubleStream) {
            return C17100A.m56334f((java.util.stream.DoubleStream) objApply);
        }
        C17079f.m56325a(objApply.getClass(), "java.util.stream.DoubleStream");
        throw null;
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j11) {
        Object objApply = ((LongFunction) this.f49869b).apply(j11);
        if (objApply == null) {
            return null;
        }
        if (objApply instanceof LongStream) {
            return C17281k0.m56471f((LongStream) objApply);
        }
        if (objApply instanceof java.util.stream.LongStream) {
            return C17276j0.m56470f((java.util.stream.LongStream) objApply);
        }
        C17079f.m56325a(objApply.getClass(), "java.util.stream.LongStream");
        throw null;
    }

    @Override // java.util.function.BooleanSupplier
    public boolean getAsBoolean() {
        switch (this.f49868a) {
            case 9:
                C17289l3 c17289l3 = (C17289l3) this.f49869b;
                return c17289l3.f50099d.tryAdvance(c17289l3.f50100e);
            case 10:
                C17299n3 c17299n3 = (C17299n3) this.f49869b;
                return c17299n3.f50099d.tryAdvance(c17299n3.f50100e);
            case 11:
                C17309p3 c17309p3 = (C17309p3) this.f49869b;
                return c17309p3.f50099d.tryAdvance(c17309p3.f50100e);
            default:
                C17124E3 c17124e3 = (C17124E3) this.f49869b;
                return c17124e3.f50099d.tryAdvance(c17124e3.f50100e);
        }
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.f49868a) {
            case 1:
                return ((AbstractC17229a) this.f49869b).m56450R0(0);
            default:
                return (Spliterator) this.f49869b;
        }
    }

    /* renamed from: a */
    public void m56327a(EnumC17202U2 enumC17202U2) {
        ((EnumMap) ((Map) this.f49869b)).put((EnumMap) enumC17202U2, (EnumC17202U2) 1);
    }
}
