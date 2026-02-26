package p315j$.util.stream;

import java.util.function.LongPredicate;

/* renamed from: j$.util.stream.N3 */
/* loaded from: classes2.dex */
public final class C17169N3 extends AbstractC17253e2 {

    /* renamed from: b */
    public final boolean f50012b;

    public C17169N3(C17118D2 c17118d2, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50012b = true;
    }

    @Override // p315j$.util.stream.AbstractC17253e2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50160a.mo56346c(-1L);
    }

    @Override // p315j$.util.stream.InterfaceC17273i2, p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        if (this.f50012b) {
            LongPredicate longPredicate = null;
            longPredicate.test(j11);
            throw null;
        }
    }

    @Override // p315j$.util.stream.AbstractC17253e2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final boolean mo56350e() {
        return !this.f50012b || this.f50160a.mo56350e();
    }
}
