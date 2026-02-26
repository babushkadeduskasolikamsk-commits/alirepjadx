package p315j$.util.stream;

import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17036N;
import p315j$.util.InterfaceC17027E;
import p315j$.util.Objects;

/* renamed from: j$.util.stream.O2 */
/* loaded from: classes2.dex */
public class C17173O2 extends AbstractC17192S2 implements IntConsumer {
    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    @Override // p315j$.util.stream.AbstractC17192S2
    /* renamed from: p */
    public final void mo56408p(Object obj, int i11, int i12, Object obj2) {
        int[] iArr = (int[]) obj;
        IntConsumer intConsumer = (IntConsumer) obj2;
        while (i11 < i12) {
            intConsumer.accept(iArr[i11]);
            i11++;
        }
    }

    @Override // p315j$.util.stream.AbstractC17192S2
    /* renamed from: q */
    public final int mo56409q(Object obj) {
        return ((int[]) obj).length;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            mo56363g((IntConsumer) consumer);
        } else {
            if (AbstractC17144I3.f49969a) {
                AbstractC17144I3.m56381a(getClass(), "{0} calling SpinedBuffer.OfInt.forEach(Consumer)");
                throw null;
            }
            AbstractC16906a.m55955l((C17168N2) spliterator(), consumer);
        }
    }

    @Override // p315j$.util.stream.AbstractC17192S2
    /* renamed from: t */
    public final Object[] mo56410t() {
        return new int[8][];
    }

    @Override // p315j$.util.stream.AbstractC17192S2
    public final Object newArray(int i11) {
        return new int[i11];
    }

    @Override // java.util.function.IntConsumer
    public void accept(int i11) {
        m56417u();
        int[] iArr = (int[]) this.f50038e;
        int i12 = this.f50140b;
        this.f50140b = i12 + 1;
        iArr[i12] = i11;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        InterfaceC17027E interfaceC17027ESpliterator = spliterator();
        Objects.requireNonNull(interfaceC17027ESpliterator);
        return new C17036N(interfaceC17027ESpliterator);
    }

    @Override // p315j$.util.stream.AbstractC17192S2, java.lang.Iterable
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public InterfaceC17027E spliterator() {
        return new C17168N2(this, 0, this.f50141c, 0, this.f50140b);
    }

    public final String toString() {
        int[] iArr = (int[]) mo56361b();
        if (iArr.length < 200) {
            return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(iArr.length), Integer.valueOf(this.f50141c), Arrays.toString(iArr));
        }
        return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(iArr.length), Integer.valueOf(this.f50141c), Arrays.toString(Arrays.copyOf(iArr, 200)));
    }
}
