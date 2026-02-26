package p315j$.util.stream;

import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: j$.util.stream.o2 */
/* loaded from: classes2.dex */
public final class C17303o2 extends AbstractC17253e2 {

    /* renamed from: b */
    public long f50216b;

    /* renamed from: c */
    public long f50217c;

    /* renamed from: d */
    public final /* synthetic */ C17308p2 f50218d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17303o2(C17308p2 c17308p2, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50218d = c17308p2;
        this.f50216b = c17308p2.f50230t;
        long j11 = c17308p2.f50231u;
        this.f50217c = j11 < 0 ? LongCompanionObject.MAX_VALUE : j11;
    }

    @Override // p315j$.util.stream.AbstractC17253e2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50160a.mo56346c(AbstractC17327t1.m56512W(j11, this.f50218d.f50230t, this.f50217c));
    }

    @Override // p315j$.util.stream.InterfaceC17273i2, p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        long j12 = this.f50216b;
        if (j12 == 0) {
            long j13 = this.f50217c;
            if (j13 > 0) {
                this.f50217c = j13 - 1;
                this.f50160a.accept(j11);
                return;
            }
            return;
        }
        this.f50216b = j12 - 1;
    }

    @Override // p315j$.util.stream.AbstractC17253e2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final boolean mo56350e() {
        return this.f50217c == 0 || this.f50160a.mo56350e();
    }
}
