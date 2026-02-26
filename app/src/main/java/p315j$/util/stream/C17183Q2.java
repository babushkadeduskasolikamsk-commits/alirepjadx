package p315j$.util.stream;

import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17037O;
import p315j$.util.InterfaceC17030H;
import p315j$.util.Objects;

/* renamed from: j$.util.stream.Q2 */
/* loaded from: classes2.dex */
public class C17183Q2 extends AbstractC17192S2 implements LongConsumer {
    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // p315j$.util.stream.AbstractC17192S2
    /* renamed from: p */
    public final void mo56408p(Object obj, int i11, int i12, Object obj2) {
        long[] jArr = (long[]) obj;
        LongConsumer longConsumer = (LongConsumer) obj2;
        while (i11 < i12) {
            longConsumer.accept(jArr[i11]);
            i11++;
        }
    }

    @Override // p315j$.util.stream.AbstractC17192S2
    /* renamed from: q */
    public final int mo56409q(Object obj) {
        return ((long[]) obj).length;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            mo56363g((LongConsumer) consumer);
        } else {
            if (AbstractC17144I3.f49969a) {
                AbstractC17144I3.m56381a(getClass(), "{0} calling SpinedBuffer.OfLong.forEach(Consumer)");
                throw null;
            }
            AbstractC16906a.m55956m((C17178P2) spliterator(), consumer);
        }
    }

    @Override // p315j$.util.stream.AbstractC17192S2
    /* renamed from: t */
    public final Object[] mo56410t() {
        return new long[8][];
    }

    @Override // p315j$.util.stream.AbstractC17192S2
    public final Object newArray(int i11) {
        return new long[i11];
    }

    @Override // java.util.function.LongConsumer
    public void accept(long j11) {
        m56417u();
        long[] jArr = (long[]) this.f50038e;
        int i11 = this.f50140b;
        this.f50140b = i11 + 1;
        jArr[i11] = j11;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        InterfaceC17030H interfaceC17030HSpliterator = spliterator();
        Objects.requireNonNull(interfaceC17030HSpliterator);
        return new C17037O(interfaceC17030HSpliterator);
    }

    @Override // p315j$.util.stream.AbstractC17192S2, java.lang.Iterable
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public InterfaceC17030H spliterator() {
        return new C17178P2(this, 0, this.f50141c, 0, this.f50140b);
    }

    public final String toString() {
        long[] jArr = (long[]) mo56361b();
        if (jArr.length < 200) {
            return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(jArr.length), Integer.valueOf(this.f50141c), Arrays.toString(jArr));
        }
        return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(jArr.length), Integer.valueOf(this.f50141c), Arrays.toString(Arrays.copyOf(jArr, 200)));
    }
}
