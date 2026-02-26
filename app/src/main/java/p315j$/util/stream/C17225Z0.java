package p315j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import p315j$.util.C17045X;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.Spliterators;

/* renamed from: j$.util.stream.Z0 */
/* loaded from: classes2.dex */
public class C17225Z0 implements InterfaceC17101A0 {

    /* renamed from: a */
    public final int[] f50111a;

    /* renamed from: b */
    public int f50112b;

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final /* synthetic */ void forEach(Consumer consumer) {
        AbstractC17327t1.m56506Q(this, consumer);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC17121E0 mo56368i(long j11, long j12, IntFunction intFunction) {
        return AbstractC17327t1.m56509T(this, j11, j12);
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
        AbstractC17327t1.m56503N(this, (Integer[]) objArr, i11);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: f */
    public final void mo56362f(Object obj, int i11) {
        int i12 = this.f50112b;
        System.arraycopy(this.f50111a, 0, (int[]) obj, i11, i12);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: g */
    public final void mo56363g(Object obj) {
        IntConsumer intConsumer = (IntConsumer) obj;
        for (int i11 = 0; i11 < this.f50112b; i11++) {
            intConsumer.accept(this.f50111a[i11]);
        }
    }

    public C17225Z0(long j11) {
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f50111a = new int[(int) j11];
        this.f50112b = 0;
    }

    public C17225Z0(int[] iArr) {
        this.f50111a = iArr;
        this.f50112b = iArr.length;
    }

    @Override // p315j$.util.stream.InterfaceC17116D0, p315j$.util.stream.InterfaceC17121E0
    public final InterfaceC17033K spliterator() {
        int i11 = this.f50112b;
        int[] iArr = this.f50111a;
        Spliterators.m56281a(((int[]) Objects.requireNonNull(iArr)).length, 0, i11);
        return new C17045X(iArr, 0, i11, 1040);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final Spliterator spliterator() {
        int i11 = this.f50112b;
        int[] iArr = this.f50111a;
        Spliterators.m56281a(((int[]) Objects.requireNonNull(iArr)).length, 0, i11);
        return new C17045X(iArr, 0, i11, 1040);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: b */
    public final Object mo56361b() {
        int[] iArr = this.f50111a;
        int length = iArr.length;
        int i11 = this.f50112b;
        return length == i11 ? iArr : Arrays.copyOf(iArr, i11);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final long count() {
        return this.f50112b;
    }

    public String toString() {
        int[] iArr = this.f50111a;
        return String.format("IntArrayNode[%d][%s]", Integer.valueOf(iArr.length - this.f50112b), Arrays.toString(iArr));
    }
}
