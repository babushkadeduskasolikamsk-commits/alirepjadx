package p315j$.util.stream;

import java.util.function.IntPredicate;

/* renamed from: j$.util.stream.L3 */
/* loaded from: classes2.dex */
public final class C17159L3 extends AbstractC17248d2 {

    /* renamed from: b */
    public final boolean f50002b;

    public C17159L3(C17113C2 c17113c2, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50002b = true;
    }

    @Override // p315j$.util.stream.AbstractC17248d2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50155a.mo56346c(-1L);
    }

    @Override // p315j$.util.stream.InterfaceC17268h2, p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        if (this.f50002b) {
            IntPredicate intPredicate = null;
            intPredicate.test(i11);
            throw null;
        }
    }

    @Override // p315j$.util.stream.AbstractC17248d2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final boolean mo56350e() {
        return !this.f50002b || this.f50155a.mo56350e();
    }
}
