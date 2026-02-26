package p315j$.util.stream;

import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: j$.util.stream.m2 */
/* loaded from: classes2.dex */
public final class C17293m2 extends AbstractC17248d2 {

    /* renamed from: b */
    public long f50204b;

    /* renamed from: c */
    public long f50205c;

    /* renamed from: d */
    public final /* synthetic */ C17298n2 f50206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17293m2(C17298n2 c17298n2, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50206d = c17298n2;
        this.f50204b = c17298n2.f50211t;
        long j11 = c17298n2.f50212u;
        this.f50205c = j11 < 0 ? LongCompanionObject.MAX_VALUE : j11;
    }

    @Override // p315j$.util.stream.AbstractC17248d2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50155a.mo56346c(AbstractC17327t1.m56512W(j11, this.f50206d.f50211t, this.f50205c));
    }

    @Override // p315j$.util.stream.InterfaceC17268h2, p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        long j11 = this.f50204b;
        if (j11 == 0) {
            long j12 = this.f50205c;
            if (j12 > 0) {
                this.f50205c = j12 - 1;
                this.f50155a.accept(i11);
                return;
            }
            return;
        }
        this.f50204b = j11 - 1;
    }

    @Override // p315j$.util.stream.AbstractC17248d2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final boolean mo56350e() {
        return this.f50205c == 0 || this.f50155a.mo56350e();
    }
}
