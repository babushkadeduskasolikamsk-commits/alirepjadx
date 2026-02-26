package p315j$.util.stream;

import java.util.Arrays;

/* renamed from: j$.util.stream.z2 */
/* loaded from: classes2.dex */
public final class C17358z2 extends AbstractC17338v2 {

    /* renamed from: c */
    public C17173O2 f50304c;

    /* JADX WARN: Type inference failed for: r0v2, types: [j$.util.stream.O2, j$.util.stream.S2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.S2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [j$.util.stream.S2] */
    @Override // p315j$.util.stream.AbstractC17248d2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        ?? abstractC17192S2;
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j11 <= 0) {
            abstractC17192S2 = new AbstractC17192S2();
        } else {
            abstractC17192S2 = new C17173O2((int) j11);
        }
        this.f50304c = abstractC17192S2;
    }

    @Override // p315j$.util.stream.AbstractC17248d2, p315j$.util.stream.InterfaceC17278j2
    public final void end() {
        int[] iArr = (int[]) this.f50304c.mo56361b();
        Arrays.sort(iArr);
        long length = iArr.length;
        InterfaceC17278j2 interfaceC17278j2 = this.f50155a;
        interfaceC17278j2.mo56346c(length);
        int i11 = 0;
        if (!this.f50277b) {
            int length2 = iArr.length;
            while (i11 < length2) {
                interfaceC17278j2.accept(iArr[i11]);
                i11++;
            }
        } else {
            int length3 = iArr.length;
            while (i11 < length3) {
                int i12 = iArr[i11];
                if (interfaceC17278j2.mo56350e()) {
                    break;
                }
                interfaceC17278j2.accept(i12);
                i11++;
            }
        }
        interfaceC17278j2.end();
    }

    @Override // p315j$.util.stream.InterfaceC17268h2, p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        this.f50304c.accept(i11);
    }
}
