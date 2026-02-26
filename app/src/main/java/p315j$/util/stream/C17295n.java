package p315j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleFunction;
import java.util.function.IntBinaryOperator;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17089i;
import p315j$.util.C17091k;
import p315j$.util.C17092l;
import p315j$.util.C17093m;
import p315j$.util.C17094n;
import p315j$.util.Optional;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.n */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17295n implements DoubleFunction, ToDoubleFunction, IntFunction, DoubleBinaryOperator, Supplier, ObjDoubleConsumer, Predicate, ToIntFunction, IntBinaryOperator, ObjIntConsumer, BiConsumer, ObjLongConsumer, LongBinaryOperator, ToLongFunction {

    /* renamed from: a */
    public final /* synthetic */ int f50209a;

    @Override // java.util.function.ObjLongConsumer
    public void accept(Object obj, long j11) {
        ((C17091k) obj).accept(j11);
    }

    public /* synthetic */ Predicate and(Predicate predicate) {
        switch (this.f50209a) {
        }
        return AbstractC16906a.m55945b(this, predicate);
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f50209a) {
            case 20:
                break;
            case 25:
                break;
        }
        return AbstractC16906a.m55946c(this, biConsumer);
    }

    @Override // java.util.function.DoubleFunction
    public Object apply(double d11) {
        return Double.valueOf(d11);
    }

    @Override // java.util.function.DoubleBinaryOperator
    public double applyAsDouble(double d11, double d12) {
        return Math.max(d11, d12);
    }

    @Override // java.util.function.IntBinaryOperator
    public int applyAsInt(int i11, int i12) {
        switch (this.f50209a) {
            case 18:
                return Math.min(i11, i12);
            case 21:
                return i11 + i12;
            default:
                return Math.max(i11, i12);
        }
    }

    @Override // java.util.function.LongBinaryOperator
    public long applyAsLong(long j11, long j12) {
        return Math.min(j11, j12);
    }

    /* renamed from: or */
    public /* synthetic */ Predicate m56482or(Predicate predicate) {
        switch (this.f50209a) {
        }
        return AbstractC16906a.m55964u(this, predicate);
    }

    public Predicate negate() {
        switch (this.f50209a) {
        }
        return new C17086g(this, 0);
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        switch (this.f50209a) {
            case 6:
                return ((C17092l) obj).f49878a;
            case 7:
            case 9:
            default:
                return ((Optional) obj).isPresent();
            case 8:
                return ((C17093m) obj).f49881a;
            case 10:
                return ((C17094n) obj).f49884a;
        }
    }

    @Override // java.util.function.ToDoubleFunction
    public double applyAsDouble(Object obj) {
        return ((Double) obj).doubleValue();
    }

    @Override // java.util.function.ToLongFunction
    public long applyAsLong(Object obj) {
        return ((Long) obj).longValue();
    }

    @Override // java.util.function.ObjDoubleConsumer
    public void accept(Object obj, double d11) {
        double[] dArr = (double[]) obj;
        Collectors.m56359a(dArr, d11);
        dArr[2] = dArr[2] + d11;
    }

    @Override // java.util.function.ToIntFunction
    public int applyAsInt(Object obj) {
        return ((Integer) obj).intValue();
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.f50209a) {
            case 4:
                return new double[3];
            case 7:
                return new C17115D();
            case 9:
                return new C17120E();
            case 11:
                return new C17125F();
            case 13:
                return new C17130G();
            default:
                return new long[2];
        }
    }

    @Override // java.util.function.ObjIntConsumer
    public void accept(Object obj, int i11) {
        switch (this.f50209a) {
            case 19:
                ((C17089i) obj).accept(i11);
                break;
            default:
                long[] jArr = (long[]) obj;
                jArr[0] = jArr[0] + 1;
                jArr[1] = jArr[1] + i11;
                break;
        }
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.f50209a) {
            case 20:
                ((C17089i) obj).m56332a((C17089i) obj2);
                break;
            case 25:
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                jArr[0] = jArr[0] + jArr2[0];
                jArr[1] = jArr[1] + jArr2[1];
                break;
            default:
                ((C17091k) obj).m56333a((C17091k) obj2);
                break;
        }
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i11) {
        switch (this.f50209a) {
            case 2:
                return new Double[i11];
            case 14:
                return new Object[i11];
            case 15:
                return new Integer[i11];
            default:
                return Integer.valueOf(i11);
        }
    }
}
