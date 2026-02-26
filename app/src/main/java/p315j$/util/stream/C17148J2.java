package p315j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.J2 */
/* loaded from: classes2.dex */
public final class C17148J2 extends AbstractC17348x2 {

    /* renamed from: d */
    public Object[] f49976d;

    /* renamed from: e */
    public int f49977e;

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f49976d = new Object[(int) j11];
    }

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    public final void end() {
        int i11 = 0;
        Arrays.sort(this.f49976d, 0, this.f49977e, this.f50291b);
        long j11 = this.f49977e;
        InterfaceC17278j2 interfaceC17278j2 = this.f50162a;
        interfaceC17278j2.mo56346c(j11);
        if (!this.f50292c) {
            while (i11 < this.f49977e) {
                interfaceC17278j2.accept((InterfaceC17278j2) this.f49976d[i11]);
                i11++;
            }
        } else {
            while (i11 < this.f49977e && !interfaceC17278j2.mo56350e()) {
                interfaceC17278j2.accept((InterfaceC17278j2) this.f49976d[i11]);
                i11++;
            }
        }
        interfaceC17278j2.end();
        this.f49976d = null;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object[] objArr = this.f49976d;
        int i11 = this.f49977e;
        this.f49977e = i11 + 1;
        objArr[i11] = obj;
    }
}
