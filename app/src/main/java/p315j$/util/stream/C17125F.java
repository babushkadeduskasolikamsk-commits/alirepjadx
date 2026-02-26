package p315j$.util.stream;

import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17094n;

/* renamed from: j$.util.stream.F */
/* loaded from: classes2.dex */
public final class C17125F extends AbstractC17135H implements InterfaceC17273i2 {

    /* renamed from: c */
    public static final C17110C f49932c;

    /* renamed from: d */
    public static final C17110C f49933d;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // p315j$.util.stream.AbstractC17135H, p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        m56376n(Long.valueOf(j11));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f49952a) {
            return new C17094n(((Long) this.f49953b).longValue());
        }
        return null;
    }

    static {
        EnumC17212W2 enumC17212W2 = EnumC17212W2.LONG_VALUE;
        C17295n c17295n = new C17295n(10);
        C17295n c17295n2 = new C17295n(11);
        C17094n c17094n = C17094n.f49883c;
        f49932c = new C17110C(true, enumC17212W2, c17094n, c17295n, c17295n2);
        f49933d = new C17110C(false, enumC17212W2, c17094n, new C17295n(10), new C17295n(11));
    }
}
