package p315j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import p315j$.util.C17039Q;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.Spliterators;

/* renamed from: j$.util.stream.H0 */
/* loaded from: classes2.dex */
public class C17136H0 implements InterfaceC17121E0 {

    /* renamed from: a */
    public final Object[] f49954a;

    /* renamed from: b */
    public int f49955b;

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC17121E0 mo56368i(long j11, long j12, IntFunction intFunction) {
        return AbstractC17327t1.m56511V(this, j11, j12, intFunction);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: o */
    public final /* synthetic */ int mo56371o() {
        return 0;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: a */
    public final InterfaceC17121E0 mo56360a(int i11) {
        throw new IndexOutOfBoundsException();
    }

    public C17136H0(long j11, IntFunction intFunction) {
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f49954a = (Object[]) intFunction.apply((int) j11);
        this.f49955b = 0;
    }

    public C17136H0(Object[] objArr) {
        this.f49954a = objArr;
        this.f49955b = objArr.length;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final Spliterator spliterator() {
        int i11 = this.f49955b;
        Object[] objArr = this.f49954a;
        Spliterators.m56281a(((Object[]) Objects.requireNonNull(objArr)).length, 0, i11);
        return new C17039Q(objArr, 0, i11, 1040);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: k */
    public final void mo56369k(Object[] objArr, int i11) {
        System.arraycopy(this.f49954a, 0, objArr, i11, this.f49955b);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: m */
    public final Object[] mo56370m(IntFunction intFunction) {
        Object[] objArr = this.f49954a;
        if (objArr.length == this.f49955b) {
            return objArr;
        }
        throw new IllegalStateException();
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final long count() {
        return this.f49955b;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final void forEach(Consumer consumer) {
        for (int i11 = 0; i11 < this.f49955b; i11++) {
            consumer.m56376n(this.f49954a[i11]);
        }
    }

    public String toString() {
        Object[] objArr = this.f49954a;
        return String.format("ArrayNode[%d][%s]", Integer.valueOf(objArr.length - this.f49955b), Arrays.toString(objArr));
    }
}
