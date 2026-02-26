package p315j$.util.stream;

import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17024B;
import p315j$.util.InterfaceC17027E;
import p315j$.util.InterfaceC17030H;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Objects;

/* renamed from: j$.util.stream.R2 */
/* loaded from: classes2.dex */
public abstract class AbstractC17187R2 implements InterfaceC17033K {

    /* renamed from: a */
    public int f50030a;

    /* renamed from: b */
    public final int f50031b;

    /* renamed from: c */
    public int f50032c;

    /* renamed from: d */
    public final int f50033d;

    /* renamed from: e */
    public Object f50034e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC17192S2 f50035f;

    /* renamed from: a */
    public abstract void mo56394a(int i11, Object obj, Object obj2);

    /* renamed from: b */
    public abstract InterfaceC17033K mo56395b(Object obj, int i11, int i12);

    /* renamed from: c */
    public abstract InterfaceC17033K mo56396c(int i11, int i12, int i13, int i14);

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

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public AbstractC17187R2(AbstractC17192S2 abstractC17192S2, int i11, int i12, int i13, int i14) {
        this.f50035f = abstractC17192S2;
        this.f50030a = i11;
        this.f50031b = i12;
        this.f50032c = i13;
        this.f50033d = i14;
        Object[] objArr = abstractC17192S2.f50039f;
        this.f50034e = objArr == null ? abstractC17192S2.f50038e : objArr[i11];
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        int i11 = this.f50030a;
        int i12 = this.f50033d;
        int i13 = this.f50031b;
        if (i11 == i13) {
            return i12 - this.f50032c;
        }
        long[] jArr = this.f50035f.f50142d;
        return ((jArr[i13] + i12) - jArr[i11]) - this.f50032c;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        int i11 = this.f50030a;
        int i12 = this.f50031b;
        if (i11 >= i12 && (i11 != i12 || this.f50032c >= this.f50033d)) {
            return false;
        }
        Object obj2 = this.f50034e;
        int i13 = this.f50032c;
        this.f50032c = i13 + 1;
        mo56394a(i13, obj2, obj);
        int i14 = this.f50032c;
        Object obj3 = this.f50034e;
        AbstractC17192S2 abstractC17192S2 = this.f50035f;
        if (i14 == abstractC17192S2.mo56409q(obj3)) {
            this.f50032c = 0;
            int i15 = this.f50030a + 1;
            this.f50030a = i15;
            Object[] objArr = abstractC17192S2.f50039f;
            if (objArr != null && i15 <= i12) {
                this.f50034e = objArr[i15];
            }
        }
        return true;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(Object obj) {
        AbstractC17192S2 abstractC17192S2;
        Objects.requireNonNull(obj);
        int i11 = this.f50030a;
        int i12 = this.f50033d;
        int i13 = this.f50031b;
        if (i11 < i13 || (i11 == i13 && this.f50032c < i12)) {
            int i14 = this.f50032c;
            while (true) {
                abstractC17192S2 = this.f50035f;
                if (i11 >= i13) {
                    break;
                }
                Object obj2 = abstractC17192S2.f50039f[i11];
                abstractC17192S2.mo56408p(obj2, i14, abstractC17192S2.mo56409q(obj2), obj);
                i11++;
                i14 = 0;
            }
            abstractC17192S2.mo56408p(this.f50030a == i13 ? this.f50034e : abstractC17192S2.f50039f[i13], i14, i12, obj);
            this.f50030a = i13;
            this.f50032c = i12;
        }
    }

    @Override // p315j$.util.Spliterator
    public final InterfaceC17033K trySplit() {
        int i11 = this.f50030a;
        int i12 = this.f50031b;
        if (i11 < i12) {
            int i13 = i12 - 1;
            int i14 = this.f50032c;
            AbstractC17192S2 abstractC17192S2 = this.f50035f;
            InterfaceC17033K interfaceC17033KMo56396c = mo56396c(i11, i13, i14, abstractC17192S2.mo56409q(abstractC17192S2.f50039f[i13]));
            this.f50030a = i12;
            this.f50032c = 0;
            this.f50034e = abstractC17192S2.f50039f[i12];
            return interfaceC17033KMo56396c;
        }
        if (i11 != i12) {
            return null;
        }
        int i15 = this.f50032c;
        int i16 = (this.f50033d - i15) / 2;
        if (i16 == 0) {
            return null;
        }
        InterfaceC17033K interfaceC17033KMo56395b = mo56395b(this.f50034e, i15, i16);
        this.f50032c += i16;
        return interfaceC17033KMo56395b;
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    @Override // p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17027E trySplit() {
        return (InterfaceC17027E) trySplit();
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    @Override // p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17030H trySplit() {
        return (InterfaceC17030H) trySplit();
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }

    @Override // p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17024B trySplit() {
        return (InterfaceC17024B) trySplit();
    }
}
