package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Objects;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.c2 */
/* loaded from: classes2.dex */
public abstract class AbstractC17243c2 implements InterfaceC17263g2 {

    /* renamed from: a */
    public final InterfaceC17278j2 f50143a;

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void accept(int i11) {
        AbstractC17327t1.m56499J();
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j11) {
        AbstractC17327t1.m56500K();
        throw null;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        mo56352n((Double) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17263g2
    /* renamed from: n */
    public final /* synthetic */ void mo56352n(Double d11) {
        AbstractC17327t1.m56493D(this, d11);
    }

    public AbstractC17243c2(InterfaceC17278j2 interfaceC17278j2) {
        this.f50143a = (InterfaceC17278j2) Objects.requireNonNull(interfaceC17278j2);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public void mo56346c(long j11) {
        this.f50143a.mo56346c(j11);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public void end() {
        this.f50143a.end();
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public boolean mo56350e() {
        return this.f50143a.mo56350e();
    }
}
