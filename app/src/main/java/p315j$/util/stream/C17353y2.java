package p315j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.y2 */
/* loaded from: classes2.dex */
public final class C17353y2 extends AbstractC17333u2 {

    /* renamed from: c */
    public C17163M2 f50298c;

    /* JADX WARN: Type inference failed for: r0v2, types: [j$.util.stream.M2, j$.util.stream.S2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.S2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [j$.util.stream.S2] */
    @Override // p315j$.util.stream.AbstractC17243c2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        ?? abstractC17192S2;
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j11 <= 0) {
            abstractC17192S2 = new AbstractC17192S2();
        } else {
            abstractC17192S2 = new C17163M2((int) j11);
        }
        this.f50298c = abstractC17192S2;
    }

    @Override // p315j$.util.stream.AbstractC17243c2, p315j$.util.stream.InterfaceC17278j2
    public final void end() {
        double[] dArr = (double[]) this.f50298c.mo56361b();
        Arrays.sort(dArr);
        long length = dArr.length;
        InterfaceC17278j2 interfaceC17278j2 = this.f50143a;
        interfaceC17278j2.mo56346c(length);
        int i11 = 0;
        if (!this.f50271b) {
            int length2 = dArr.length;
            while (i11 < length2) {
                interfaceC17278j2.accept(dArr[i11]);
                i11++;
            }
        } else {
            int length3 = dArr.length;
            while (i11 < length3) {
                double d11 = dArr[i11];
                if (interfaceC17278j2.mo56350e()) {
                    break;
                }
                interfaceC17278j2.accept(d11);
                i11++;
            }
        }
        interfaceC17278j2.end();
    }

    @Override // p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        this.f50298c.accept(d11);
    }
}
