package p315j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntFunction;
import p315j$.util.C17040S;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.Spliterators;

/* renamed from: j$.util.stream.Q0 */
/* loaded from: classes2.dex */
public class C17181Q0 implements InterfaceC17351y0 {

    /* renamed from: a */
    public final double[] f50028a;

    /* renamed from: b */
    public int f50029b;

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final /* synthetic */ void forEach(Consumer consumer) {
        AbstractC17327t1.m56505P(this, consumer);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC17121E0 mo56368i(long j11, long j12, IntFunction intFunction) {
        return AbstractC17327t1.m56508S(this, j11, j12);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: m */
    public final /* synthetic */ Object[] mo56370m(IntFunction intFunction) {
        return AbstractC17327t1.m56501L(this, intFunction);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: o */
    public final /* synthetic */ int mo56371o() {
        return 0;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC17121E0 mo56360a(int i11) {
        mo56360a(i11);
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17116D0, p315j$.util.stream.InterfaceC17121E0
    /* renamed from: a */
    public final InterfaceC17116D0 mo56360a(int i11) {
        throw new IndexOutOfBoundsException();
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: k */
    public final /* synthetic */ void mo56369k(Object[] objArr, int i11) {
        AbstractC17327t1.m56502M(this, (Double[]) objArr, i11);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: f */
    public final void mo56362f(Object obj, int i11) {
        int i12 = this.f50029b;
        System.arraycopy(this.f50028a, 0, (double[]) obj, i11, i12);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: g */
    public final void mo56363g(Object obj) {
        DoubleConsumer doubleConsumer = (DoubleConsumer) obj;
        for (int i11 = 0; i11 < this.f50029b; i11++) {
            doubleConsumer.accept(this.f50028a[i11]);
        }
    }

    public C17181Q0(long j11) {
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f50028a = new double[(int) j11];
        this.f50029b = 0;
    }

    public C17181Q0(double[] dArr) {
        this.f50028a = dArr;
        this.f50029b = dArr.length;
    }

    @Override // p315j$.util.stream.InterfaceC17116D0, p315j$.util.stream.InterfaceC17121E0
    public final InterfaceC17033K spliterator() {
        int i11 = this.f50029b;
        double[] dArr = this.f50028a;
        Spliterators.m56281a(((double[]) Objects.requireNonNull(dArr)).length, 0, i11);
        return new C17040S(dArr, 0, i11, 1040);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final Spliterator spliterator() {
        int i11 = this.f50029b;
        double[] dArr = this.f50028a;
        Spliterators.m56281a(((double[]) Objects.requireNonNull(dArr)).length, 0, i11);
        return new C17040S(dArr, 0, i11, 1040);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: b */
    public final Object mo56361b() {
        double[] dArr = this.f50028a;
        int length = dArr.length;
        int i11 = this.f50029b;
        return length == i11 ? dArr : Arrays.copyOf(dArr, i11);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final long count() {
        return this.f50029b;
    }

    public String toString() {
        double[] dArr = this.f50028a;
        return String.format("DoubleArrayNode[%d][%s]", Integer.valueOf(dArr.length - this.f50029b), Arrays.toString(dArr));
    }
}
