package p315j$.util.stream;

import java.util.function.Consumer;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.q0 */
/* loaded from: classes2.dex */
public abstract class AbstractC17311q0 implements InterfaceC17278j2 {

    /* renamed from: a */
    public boolean f50234a;

    /* renamed from: b */
    public boolean f50235b;

    @Override // p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public /* synthetic */ void accept(double d11) {
        AbstractC17327t1.m56491C();
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public /* synthetic */ void accept(int i11) {
        AbstractC17327t1.m56499J();
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public /* synthetic */ void accept(long j11) {
        AbstractC17327t1.m56500K();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final /* synthetic */ void mo56346c(long j11) {
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void end() {
    }

    public AbstractC17311q0(EnumC17316r0 enumC17316r0) {
        this.f50235b = !enumC17316r0.f50242b;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final boolean mo56350e() {
        return this.f50234a;
    }
}
