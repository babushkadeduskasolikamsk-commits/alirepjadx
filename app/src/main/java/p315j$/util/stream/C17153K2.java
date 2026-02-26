package p315j$.util.stream;

import java.util.Comparator;
import java.util.function.Consumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17039Q;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.Spliterators;

/* renamed from: j$.util.stream.K2 */
/* loaded from: classes2.dex */
public final class C17153K2 implements Spliterator {

    /* renamed from: a */
    public int f49987a;

    /* renamed from: b */
    public final int f49988b;

    /* renamed from: c */
    public int f49989c;

    /* renamed from: d */
    public final int f49990d;

    /* renamed from: e */
    public Object[] f49991e;

    /* renamed from: f */
    public final /* synthetic */ C17197T2 f49992f;

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return 16464;
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC16906a.m55959p(this);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return AbstractC16906a.m55961r(this, i11);
    }

    public C17153K2(C17197T2 c17197t2, int i11, int i12, int i13, int i14) {
        this.f49992f = c17197t2;
        this.f49987a = i11;
        this.f49988b = i12;
        this.f49989c = i13;
        this.f49990d = i14;
        Object[][] objArr = c17197t2.f50045f;
        this.f49991e = objArr == null ? c17197t2.f50044e : objArr[i11];
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        int i11 = this.f49987a;
        int i12 = this.f49990d;
        int i13 = this.f49988b;
        if (i11 == i13) {
            return i12 - this.f49989c;
        }
        long[] jArr = this.f49992f.f50142d;
        return ((jArr[i13] + i12) - jArr[i11]) - this.f49989c;
    }

    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        int i11 = this.f49987a;
        int i12 = this.f49988b;
        if (i11 >= i12 && (i11 != i12 || this.f49989c >= this.f49990d)) {
            return false;
        }
        Object[] objArr = this.f49991e;
        int i13 = this.f49989c;
        this.f49989c = i13 + 1;
        consumer.m56376n(objArr[i13]);
        if (this.f49989c == this.f49991e.length) {
            this.f49989c = 0;
            int i14 = this.f49987a + 1;
            this.f49987a = i14;
            Object[][] objArr2 = this.f49992f.f50045f;
            if (objArr2 != null && i14 <= i12) {
                this.f49991e = objArr2[i14];
            }
        }
        return true;
    }

    @Override // p315j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        C17197T2 c17197t2;
        Objects.requireNonNull(consumer);
        int i11 = this.f49987a;
        int i12 = this.f49990d;
        int i13 = this.f49988b;
        if (i11 < i13 || (i11 == i13 && this.f49989c < i12)) {
            int i14 = this.f49989c;
            while (true) {
                c17197t2 = this.f49992f;
                if (i11 >= i13) {
                    break;
                }
                Object[] objArr = c17197t2.f50045f[i11];
                while (i14 < objArr.length) {
                    consumer.m56376n(objArr[i14]);
                    i14++;
                }
                i11++;
                i14 = 0;
            }
            Object[] objArr2 = this.f49987a == i13 ? this.f49991e : c17197t2.f50045f[i13];
            while (i14 < i12) {
                consumer.m56376n(objArr2[i14]);
                i14++;
            }
            this.f49987a = i13;
            this.f49989c = i12;
        }
    }

    @Override // p315j$.util.Spliterator
    public final Spliterator trySplit() {
        int i11 = this.f49987a;
        int i12 = this.f49988b;
        if (i11 < i12) {
            int i13 = i12 - 1;
            int i14 = this.f49989c;
            C17197T2 c17197t2 = this.f49992f;
            C17153K2 c17153k2 = new C17153K2(c17197t2, i11, i13, i14, c17197t2.f50045f[i13].length);
            this.f49987a = i12;
            this.f49989c = 0;
            this.f49991e = c17197t2.f50045f[i12];
            return c17153k2;
        }
        if (i11 != i12) {
            return null;
        }
        int i15 = this.f49989c;
        int i16 = (this.f49990d - i15) / 2;
        if (i16 == 0) {
            return null;
        }
        Object[] objArr = this.f49991e;
        int i17 = i15 + i16;
        Spliterators.m56281a(((Object[]) Objects.requireNonNull(objArr)).length, i15, i17);
        C17039Q c17039q = new C17039Q(objArr, i15, i17, 1040);
        this.f49989c += i16;
        return c17039q;
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }
}
