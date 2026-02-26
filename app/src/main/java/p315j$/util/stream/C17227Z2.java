package p315j$.util.stream;

import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.stream.Z2 */
/* loaded from: classes2.dex */
public final class C17227Z2 extends AbstractC17239b3 implements IntConsumer {

    /* renamed from: c */
    public final int[] f50113c;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    public C17227Z2(int i11) {
        this.f50113c = new int[i11];
    }

    @Override // p315j$.util.stream.AbstractC17239b3
    /* renamed from: a */
    public final void mo56437a(Object obj, long j11) {
        IntConsumer intConsumer = (IntConsumer) obj;
        for (int i11 = 0; i11 < j11; i11++) {
            intConsumer.accept(this.f50113c[i11]);
        }
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i11) {
        int i12 = this.f50138b;
        this.f50138b = i12 + 1;
        this.f50113c[i12] = i11;
    }
}
