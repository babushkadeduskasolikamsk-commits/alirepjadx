package p315j$.util.stream;

import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: j$.util.stream.q2 */
/* loaded from: classes2.dex */
public final class C17313q2 extends AbstractC17243c2 {

    /* renamed from: b */
    public long f50236b;

    /* renamed from: c */
    public long f50237c;

    /* renamed from: d */
    public final /* synthetic */ C17318r2 f50238d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17313q2(C17318r2 c17318r2, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50238d = c17318r2;
        this.f50236b = c17318r2.f50243t;
        long j11 = c17318r2.f50244u;
        this.f50237c = j11 < 0 ? LongCompanionObject.MAX_VALUE : j11;
    }

    @Override // p315j$.util.stream.AbstractC17243c2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50143a.mo56346c(AbstractC17327t1.m56512W(j11, this.f50238d.f50243t, this.f50237c));
    }

    @Override // p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        long j11 = this.f50236b;
        if (j11 == 0) {
            long j12 = this.f50237c;
            if (j12 > 0) {
                this.f50237c = j12 - 1;
                this.f50143a.accept(d11);
                return;
            }
            return;
        }
        this.f50236b = j11 - 1;
    }

    @Override // p315j$.util.stream.AbstractC17243c2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final boolean mo56350e() {
        return this.f50237c == 0 || this.f50143a.mo56350e();
    }
}
