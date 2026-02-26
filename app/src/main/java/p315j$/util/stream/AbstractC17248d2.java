package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Objects;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.d2 */
/* loaded from: classes2.dex */
public abstract class AbstractC17248d2 implements InterfaceC17268h2 {

    /* renamed from: a */
    public final InterfaceC17278j2 f50155a;

    @Override // p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d11) {
        AbstractC17327t1.m56491C();
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j11) {
        AbstractC17327t1.m56500K();
        throw null;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        mo56380d((Integer) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17268h2
    /* renamed from: d */
    public final /* synthetic */ void mo56380d(Integer num) {
        AbstractC17327t1.m56495F(this, num);
    }

    public AbstractC17248d2(InterfaceC17278j2 interfaceC17278j2) {
        this.f50155a = (InterfaceC17278j2) Objects.requireNonNull(interfaceC17278j2);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public void mo56346c(long j11) {
        this.f50155a.mo56346c(j11);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public void end() {
        this.f50155a.end();
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public boolean mo56350e() {
        return this.f50155a.mo56350e();
    }
}
