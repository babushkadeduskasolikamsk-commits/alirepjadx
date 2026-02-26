package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Objects;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.e2 */
/* loaded from: classes2.dex */
public abstract class AbstractC17253e2 implements InterfaceC17273i2 {

    /* renamed from: a */
    public final InterfaceC17278j2 f50160a;

    @Override // p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d11) {
        AbstractC17327t1.m56491C();
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void accept(int i11) {
        AbstractC17327t1.m56499J();
        throw null;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        mo56407l((Long) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17273i2
    /* renamed from: l */
    public final /* synthetic */ void mo56407l(Long l11) {
        AbstractC17327t1.m56497H(this, l11);
    }

    public AbstractC17253e2(InterfaceC17278j2 interfaceC17278j2) {
        this.f50160a = (InterfaceC17278j2) Objects.requireNonNull(interfaceC17278j2);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public void mo56346c(long j11) {
        this.f50160a.mo56346c(j11);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public void end() {
        this.f50160a.end();
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public boolean mo56350e() {
        return this.f50160a.mo56350e();
    }
}
