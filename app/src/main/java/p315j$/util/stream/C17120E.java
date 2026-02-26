package p315j$.util.stream;

import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17093m;

/* renamed from: j$.util.stream.E */
/* loaded from: classes2.dex */
public final class C17120E extends AbstractC17135H implements InterfaceC17268h2 {

    /* renamed from: c */
    public static final C17110C f49925c;

    /* renamed from: d */
    public static final C17110C f49926d;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    @Override // p315j$.util.stream.AbstractC17135H, p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        m56376n(Integer.valueOf(i11));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f49952a) {
            return new C17093m(((Integer) this.f49953b).intValue());
        }
        return null;
    }

    static {
        EnumC17212W2 enumC17212W2 = EnumC17212W2.INT_VALUE;
        C17295n c17295n = new C17295n(8);
        C17295n c17295n2 = new C17295n(9);
        C17093m c17093m = C17093m.f49880c;
        f49925c = new C17110C(true, enumC17212W2, c17093m, c17295n, c17295n2);
        f49926d = new C17110C(false, enumC17212W2, c17093m, new C17295n(8), new C17295n(9));
    }
}
