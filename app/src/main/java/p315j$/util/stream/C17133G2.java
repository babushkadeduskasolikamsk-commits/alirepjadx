package p315j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.G2 */
/* loaded from: classes2.dex */
public final class C17133G2 extends AbstractC17333u2 {

    /* renamed from: c */
    public double[] f49950c;

    /* renamed from: d */
    public int f49951d;

    @Override // p315j$.util.stream.AbstractC17243c2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f49950c = new double[(int) j11];
    }

    @Override // p315j$.util.stream.AbstractC17243c2, p315j$.util.stream.InterfaceC17278j2
    public final void end() {
        int i11 = 0;
        Arrays.sort(this.f49950c, 0, this.f49951d);
        long j11 = this.f49951d;
        InterfaceC17278j2 interfaceC17278j2 = this.f50143a;
        interfaceC17278j2.mo56346c(j11);
        if (!this.f50271b) {
            while (i11 < this.f49951d) {
                interfaceC17278j2.accept(this.f49950c[i11]);
                i11++;
            }
        } else {
            while (i11 < this.f49951d && !interfaceC17278j2.mo56350e()) {
                interfaceC17278j2.accept(this.f49950c[i11]);
                i11++;
            }
        }
        interfaceC17278j2.end();
        this.f49950c = null;
    }

    @Override // p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        double[] dArr = this.f49950c;
        int i11 = this.f49951d;
        this.f49951d = i11 + 1;
        dArr[i11] = d11;
    }
}
