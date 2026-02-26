package p315j$.util.stream;

import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17092l;

/* renamed from: j$.util.stream.D */
/* loaded from: classes2.dex */
public final class C17115D extends AbstractC17135H implements InterfaceC17263g2 {

    /* renamed from: c */
    public static final C17110C f49917c;

    /* renamed from: d */
    public static final C17110C f49918d;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    @Override // p315j$.util.stream.AbstractC17135H, p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        m56376n(Double.valueOf(d11));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f49952a) {
            return new C17092l(((Double) this.f49953b).doubleValue());
        }
        return null;
    }

    static {
        EnumC17212W2 enumC17212W2 = EnumC17212W2.DOUBLE_VALUE;
        C17295n c17295n = new C17295n(6);
        C17295n c17295n2 = new C17295n(7);
        C17092l c17092l = C17092l.f49877c;
        f49917c = new C17110C(true, enumC17212W2, c17092l, c17295n, c17295n2);
        f49918d = new C17110C(false, enumC17212W2, c17092l, new C17295n(6), new C17295n(7));
    }
}
