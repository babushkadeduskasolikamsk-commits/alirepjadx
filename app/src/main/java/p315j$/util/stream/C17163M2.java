package p315j$.util.stream;

import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17038P;
import p315j$.util.InterfaceC17024B;
import p315j$.util.Objects;

/* renamed from: j$.util.stream.M2 */
/* loaded from: classes2.dex */
public class C17163M2 extends AbstractC17192S2 implements DoubleConsumer {
    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    @Override // p315j$.util.stream.AbstractC17192S2
    /* renamed from: p */
    public final void mo56408p(Object obj, int i11, int i12, Object obj2) {
        double[] dArr = (double[]) obj;
        DoubleConsumer doubleConsumer = (DoubleConsumer) obj2;
        while (i11 < i12) {
            doubleConsumer.accept(dArr[i11]);
            i11++;
        }
    }

    @Override // p315j$.util.stream.AbstractC17192S2
    /* renamed from: q */
    public final int mo56409q(Object obj) {
        return ((double[]) obj).length;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            mo56363g((DoubleConsumer) consumer);
        } else {
            if (AbstractC17144I3.f49969a) {
                AbstractC17144I3.m56381a(getClass(), "{0} calling SpinedBuffer.OfDouble.forEach(Consumer)");
                throw null;
            }
            AbstractC16906a.m55954k((C17158L2) spliterator(), consumer);
        }
    }

    @Override // p315j$.util.stream.AbstractC17192S2
    /* renamed from: t */
    public final Object[] mo56410t() {
        return new double[8][];
    }

    @Override // p315j$.util.stream.AbstractC17192S2
    public final Object newArray(int i11) {
        return new double[i11];
    }

    @Override // java.util.function.DoubleConsumer
    public void accept(double d11) {
        m56417u();
        double[] dArr = (double[]) this.f50038e;
        int i11 = this.f50140b;
        this.f50140b = i11 + 1;
        dArr[i11] = d11;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        InterfaceC17024B interfaceC17024BSpliterator = spliterator();
        Objects.requireNonNull(interfaceC17024BSpliterator);
        return new C17038P(interfaceC17024BSpliterator);
    }

    @Override // p315j$.util.stream.AbstractC17192S2, java.lang.Iterable
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public InterfaceC17024B spliterator() {
        return new C17158L2(this, 0, this.f50141c, 0, this.f50140b);
    }

    public final String toString() {
        double[] dArr = (double[]) mo56361b();
        if (dArr.length < 200) {
            return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(dArr.length), Integer.valueOf(this.f50141c), Arrays.toString(dArr));
        }
        return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(dArr.length), Integer.valueOf(this.f50141c), Arrays.toString(Arrays.copyOf(dArr, 200)));
    }
}
