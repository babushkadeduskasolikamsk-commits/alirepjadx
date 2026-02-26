package p315j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;
import p315j$.util.C17047Z;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.Spliterators;

/* renamed from: j$.util.stream.i1 */
/* loaded from: classes2.dex */
public class C17272i1 implements InterfaceC17111C0 {

    /* renamed from: a */
    public final long[] f50171a;

    /* renamed from: b */
    public int f50172b;

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final /* synthetic */ void forEach(Consumer consumer) {
        AbstractC17327t1.m56507R(this, consumer);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC17121E0 mo56368i(long j11, long j12, IntFunction intFunction) {
        return AbstractC17327t1.m56510U(this, j11, j12);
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
        AbstractC17327t1.m56504O(this, (Long[]) objArr, i11);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: f */
    public final void mo56362f(Object obj, int i11) {
        int i12 = this.f50172b;
        System.arraycopy(this.f50171a, 0, (long[]) obj, i11, i12);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: g */
    public final void mo56363g(Object obj) {
        LongConsumer longConsumer = (LongConsumer) obj;
        for (int i11 = 0; i11 < this.f50172b; i11++) {
            longConsumer.accept(this.f50171a[i11]);
        }
    }

    public C17272i1(long j11) {
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f50171a = new long[(int) j11];
        this.f50172b = 0;
    }

    public C17272i1(long[] jArr) {
        this.f50171a = jArr;
        this.f50172b = jArr.length;
    }

    @Override // p315j$.util.stream.InterfaceC17116D0, p315j$.util.stream.InterfaceC17121E0
    public final InterfaceC17033K spliterator() {
        int i11 = this.f50172b;
        long[] jArr = this.f50171a;
        Spliterators.m56281a(((long[]) Objects.requireNonNull(jArr)).length, 0, i11);
        return new C17047Z(jArr, 0, i11, 1040);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final Spliterator spliterator() {
        int i11 = this.f50172b;
        long[] jArr = this.f50171a;
        Spliterators.m56281a(((long[]) Objects.requireNonNull(jArr)).length, 0, i11);
        return new C17047Z(jArr, 0, i11, 1040);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: b */
    public final Object mo56361b() {
        long[] jArr = this.f50171a;
        int length = jArr.length;
        int i11 = this.f50172b;
        return length == i11 ? jArr : Arrays.copyOf(jArr, i11);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final long count() {
        return this.f50172b;
    }

    public String toString() {
        long[] jArr = this.f50171a;
        return String.format("LongArrayNode[%d][%s]", Integer.valueOf(jArr.length - this.f50172b), Arrays.toString(jArr));
    }
}
