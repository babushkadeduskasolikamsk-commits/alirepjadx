package p315j$.util.stream;

import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: j$.util.stream.k2 */
/* loaded from: classes2.dex */
public final class C17283k2 extends AbstractC17258f2 {

    /* renamed from: b */
    public long f50189b;

    /* renamed from: c */
    public long f50190c;

    /* renamed from: d */
    public final /* synthetic */ C17288l2 f50191d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17283k2(C17288l2 c17288l2, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50191d = c17288l2;
        this.f50189b = c17288l2.f50199t;
        long j11 = c17288l2.f50200u;
        this.f50190c = j11 < 0 ? LongCompanionObject.MAX_VALUE : j11;
    }

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50162a.mo56346c(AbstractC17327t1.m56512W(j11, this.f50191d.f50199t, this.f50190c));
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m56376n(Object obj) {
        long j11 = this.f50189b;
        if (j11 == 0) {
            long j12 = this.f50190c;
            if (j12 > 0) {
                this.f50190c = j12 - 1;
                this.f50162a.m56376n((InterfaceC17278j2) obj);
                return;
            }
            return;
        }
        this.f50189b = j11 - 1;
    }

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final boolean mo56350e() {
        return this.f50190c == 0 || this.f50162a.mo56350e();
    }
}
