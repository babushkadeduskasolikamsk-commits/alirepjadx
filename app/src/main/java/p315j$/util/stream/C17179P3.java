package p315j$.util.stream;

import java.util.function.DoublePredicate;

/* renamed from: j$.util.stream.P3 */
/* loaded from: classes2.dex */
public final class C17179P3 extends AbstractC17243c2 {

    /* renamed from: b */
    public final boolean f50023b;

    public C17179P3(C17108B2 c17108b2, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50023b = true;
    }

    @Override // p315j$.util.stream.AbstractC17243c2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50143a.mo56346c(-1L);
    }

    @Override // p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        if (this.f50023b) {
            DoublePredicate doublePredicate = null;
            doublePredicate.test(d11);
            throw null;
        }
    }

    @Override // p315j$.util.stream.AbstractC17243c2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final boolean mo56350e() {
        return !this.f50023b || this.f50143a.mo56350e();
    }
}
