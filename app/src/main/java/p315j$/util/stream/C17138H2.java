package p315j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.H2 */
/* loaded from: classes2.dex */
public final class C17138H2 extends AbstractC17338v2 {

    /* renamed from: c */
    public int[] f49959c;

    /* renamed from: d */
    public int f49960d;

    @Override // p315j$.util.stream.AbstractC17248d2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f49959c = new int[(int) j11];
    }

    @Override // p315j$.util.stream.AbstractC17248d2, p315j$.util.stream.InterfaceC17278j2
    public final void end() {
        int i11 = 0;
        Arrays.sort(this.f49959c, 0, this.f49960d);
        long j11 = this.f49960d;
        InterfaceC17278j2 interfaceC17278j2 = this.f50155a;
        interfaceC17278j2.mo56346c(j11);
        if (!this.f50277b) {
            while (i11 < this.f49960d) {
                interfaceC17278j2.accept(this.f49959c[i11]);
                i11++;
            }
        } else {
            while (i11 < this.f49960d && !interfaceC17278j2.mo56350e()) {
                interfaceC17278j2.accept(this.f49959c[i11]);
                i11++;
            }
        }
        interfaceC17278j2.end();
        this.f49959c = null;
    }

    @Override // p315j$.util.stream.InterfaceC17268h2, p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        int[] iArr = this.f49959c;
        int i12 = this.f49960d;
        this.f49960d = i12 + 1;
        iArr[i12] = i11;
    }
}
