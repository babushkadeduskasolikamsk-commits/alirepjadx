package p315j$.util.stream;

import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.stream.Y2 */
/* loaded from: classes2.dex */
public final class C17222Y2 extends AbstractC17239b3 implements DoubleConsumer {

    /* renamed from: c */
    public final double[] f50107c;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    public C17222Y2(int i11) {
        this.f50107c = new double[i11];
    }

    @Override // p315j$.util.stream.AbstractC17239b3
    /* renamed from: a */
    public final void mo56437a(Object obj, long j11) {
        DoubleConsumer doubleConsumer = (DoubleConsumer) obj;
        for (int i11 = 0; i11 < j11; i11++) {
            doubleConsumer.accept(this.f50107c[i11]);
        }
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d11) {
        int i11 = this.f50138b;
        this.f50138b = i11 + 1;
        this.f50107c[i11] = d11;
    }
}
