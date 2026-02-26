package p315j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.A2 */
/* loaded from: classes2.dex */
public final class C17103A2 extends AbstractC17343w2 {

    /* renamed from: c */
    public C17183Q2 f49895c;

    /* JADX WARN: Type inference failed for: r0v2, types: [j$.util.stream.Q2, j$.util.stream.S2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.S2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [j$.util.stream.S2] */
    @Override // p315j$.util.stream.AbstractC17253e2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        ?? abstractC17192S2;
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j11 <= 0) {
            abstractC17192S2 = new AbstractC17192S2();
        } else {
            abstractC17192S2 = new C17183Q2((int) j11);
        }
        this.f49895c = abstractC17192S2;
    }

    @Override // p315j$.util.stream.AbstractC17253e2, p315j$.util.stream.InterfaceC17278j2
    public final void end() {
        long[] jArr = (long[]) this.f49895c.mo56361b();
        Arrays.sort(jArr);
        long length = jArr.length;
        InterfaceC17278j2 interfaceC17278j2 = this.f50160a;
        interfaceC17278j2.mo56346c(length);
        int i11 = 0;
        if (!this.f50285b) {
            int length2 = jArr.length;
            while (i11 < length2) {
                interfaceC17278j2.accept(jArr[i11]);
                i11++;
            }
        } else {
            int length3 = jArr.length;
            while (i11 < length3) {
                long j11 = jArr[i11];
                if (interfaceC17278j2.mo56350e()) {
                    break;
                }
                interfaceC17278j2.accept(j11);
                i11++;
            }
        }
        interfaceC17278j2.end();
    }

    @Override // p315j$.util.stream.InterfaceC17273i2, p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        this.f49895c.accept(j11);
    }
}
