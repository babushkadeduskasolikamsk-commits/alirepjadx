package p315j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.I2 */
/* loaded from: classes2.dex */
public final class C17143I2 extends AbstractC17343w2 {

    /* renamed from: c */
    public long[] f49967c;

    /* renamed from: d */
    public int f49968d;

    @Override // p315j$.util.stream.AbstractC17253e2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f49967c = new long[(int) j11];
    }

    @Override // p315j$.util.stream.AbstractC17253e2, p315j$.util.stream.InterfaceC17278j2
    public final void end() {
        int i11 = 0;
        Arrays.sort(this.f49967c, 0, this.f49968d);
        long j11 = this.f49968d;
        InterfaceC17278j2 interfaceC17278j2 = this.f50160a;
        interfaceC17278j2.mo56346c(j11);
        if (!this.f50285b) {
            while (i11 < this.f49968d) {
                interfaceC17278j2.accept(this.f49967c[i11]);
                i11++;
            }
        } else {
            while (i11 < this.f49968d && !interfaceC17278j2.mo56350e()) {
                interfaceC17278j2.accept(this.f49967c[i11]);
                i11++;
            }
        }
        interfaceC17278j2.end();
        this.f49967c = null;
    }

    @Override // p315j$.util.stream.InterfaceC17273i2, p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        long[] jArr = this.f49967c;
        int i11 = this.f49968d;
        this.f49968d = i11 + 1;
        jArr[i11] = j11;
    }
}
