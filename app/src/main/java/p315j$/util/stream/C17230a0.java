package p315j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.a0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17230a0 implements IntFunction, LongFunction, Supplier, ObjLongConsumer, BiConsumer, LongBinaryOperator, Consumer, BinaryOperator {

    /* renamed from: a */
    public final /* synthetic */ int f50130a;

    public /* synthetic */ C17230a0(int i11) {
        this.f50130a = i11;
    }

    private final void accept$j$$util$stream$Node$$ExternalSyntheticLambda0(Object obj) {
    }

    /* renamed from: accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda0 */
    private final void m56456x10ce6cf0(Object obj) {
    }

    /* renamed from: accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda1 */
    private final void m56457x10ce6cf1(Object obj) {
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public void m56376n(Object obj) {
        int i11 = this.f50130a;
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        return AbstractC16906a.m55946c(this, biConsumer);
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        switch (this.f50130a) {
        }
        return AbstractC16906a.m55947d(this, function);
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f50130a) {
            case 7:
                break;
            case 20:
                break;
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j11) {
        switch (this.f50130a) {
            case 1:
                return Long.valueOf(j11);
            case 9:
                return AbstractC17327t1.m56521h0(j11);
            case 11:
                return AbstractC17327t1.m56530s0(j11);
            default:
                return AbstractC17327t1.m56531t0(j11);
        }
    }

    @Override // java.util.function.LongBinaryOperator
    public long applyAsLong(long j11, long j12) {
        switch (this.f50130a) {
            case 5:
                return Math.max(j11, j12);
            default:
                return j11 + j12;
        }
    }

    @Override // java.util.function.Supplier
    public Object get() {
        return new long[2];
    }

    @Override // java.util.function.ObjLongConsumer
    public void accept(Object obj, long j11) {
        long[] jArr = (long[]) obj;
        jArr[0] = jArr[0] + 1;
        jArr[1] = jArr[1] + j11;
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        long[] jArr = (long[]) obj;
        long[] jArr2 = (long[]) obj2;
        jArr[0] = jArr[0] + jArr2[0];
        jArr[1] = jArr[1] + jArr2[1];
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i11) {
        switch (this.f50130a) {
            case 0:
                return new Long[i11];
            case 8:
                return new Object[i11];
            case 16:
                return new Object[i11];
            case 17:
                return new Integer[i11];
            case 18:
                return new Long[i11];
            case 19:
                return new Double[i11];
            case 22:
                return new Integer[i11];
            case 23:
                return new Integer[i11];
            case 24:
                return new Long[i11];
            case 25:
                return new Long[i11];
            case 26:
                return new Double[i11];
            default:
                return new Double[i11];
        }
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        switch (this.f50130a) {
            case 10:
                return new C17156L0((InterfaceC17351y0) obj, (InterfaceC17351y0) obj2);
            case 11:
            case 13:
            default:
                return new C17176P0((InterfaceC17121E0) obj, (InterfaceC17121E0) obj2);
            case 12:
                return new C17161M0((InterfaceC17101A0) obj, (InterfaceC17101A0) obj2);
            case 14:
                return new C17166N0((InterfaceC17111C0) obj, (InterfaceC17111C0) obj2);
        }
    }
}
