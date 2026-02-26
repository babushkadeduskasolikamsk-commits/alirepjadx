package p315j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.LongPredicate;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.stream.o0 */
/* loaded from: classes2.dex */
public final class C17301o0 extends AbstractC17311q0 implements InterfaceC17273i2 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        mo56407l((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17273i2
    /* renamed from: l */
    public final /* synthetic */ void mo56407l(Long l11) {
        AbstractC17327t1.m56497H(this, l11);
    }

    @Override // p315j$.util.stream.AbstractC17311q0, p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        if (this.f50234a) {
            return;
        }
        LongPredicate longPredicate = null;
        longPredicate.test(j11);
        throw null;
    }
}
