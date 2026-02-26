package p315j$.util.stream;

import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.stream.a3 */
/* loaded from: classes2.dex */
public final class C17233a3 extends AbstractC17239b3 implements LongConsumer {

    /* renamed from: c */
    public final long[] f50131c;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    public C17233a3(int i11) {
        this.f50131c = new long[i11];
    }

    @Override // p315j$.util.stream.AbstractC17239b3
    /* renamed from: a */
    public final void mo56437a(Object obj, long j11) {
        LongConsumer longConsumer = (LongConsumer) obj;
        for (int i11 = 0; i11 < j11; i11++) {
            longConsumer.accept(this.f50131c[i11]);
        }
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j11) {
        int i11 = this.f50138b;
        this.f50138b = i11 + 1;
        this.f50131c[i11] = j11;
    }
}
