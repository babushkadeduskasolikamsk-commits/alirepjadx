package p315j$.util.stream;

import java.util.function.Consumer;
import p315j$.util.Objects;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.f2 */
/* loaded from: classes2.dex */
public abstract class AbstractC17258f2 implements InterfaceC17278j2 {

    /* renamed from: a */
    public final InterfaceC17278j2 f50162a;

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

    @Override // p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j11) {
        AbstractC17327t1.m56500K();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public AbstractC17258f2(InterfaceC17278j2 interfaceC17278j2) {
        this.f50162a = (InterfaceC17278j2) Objects.requireNonNull(interfaceC17278j2);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public void mo56346c(long j11) {
        this.f50162a.mo56346c(j11);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public void end() {
        this.f50162a.end();
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public boolean mo56350e() {
        return this.f50162a.mo56350e();
    }
}
