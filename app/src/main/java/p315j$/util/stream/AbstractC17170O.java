package p315j$.util.stream;

import java.util.function.Consumer;
import p315j$.util.Spliterator;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.O */
/* loaded from: classes2.dex */
public abstract class AbstractC17170O implements InterfaceC17134G3, InterfaceC17139H3 {

    /* renamed from: a */
    public final boolean f50013a;

    public /* synthetic */ void accept(double d11) {
        AbstractC17327t1.m56491C();
        throw null;
    }

    public /* synthetic */ void accept(int i11) {
        AbstractC17327t1.m56499J();
        throw null;
    }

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
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void end() {
    }

    public AbstractC17170O(boolean z11) {
        this.f50013a = z11;
    }

    @Override // p315j$.util.stream.InterfaceC17134G3
    /* renamed from: u */
    public final int mo56321u() {
        if (this.f50013a) {
            return 0;
        }
        return EnumC17207V2.f50077r;
    }

    /* renamed from: a */
    public final void m56412a(AbstractC17327t1 abstractC17327t1, Spliterator spliterator) {
        if (this.f50013a) {
            new C17175P(abstractC17327t1, spliterator, this).invoke();
        } else {
            new C17180Q(abstractC17327t1, spliterator, abstractC17327t1.mo56446F0(this)).invoke();
        }
    }
}
