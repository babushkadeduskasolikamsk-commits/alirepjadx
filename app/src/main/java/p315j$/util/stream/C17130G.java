package p315j$.util.stream;

import p315j$.util.Optional;

/* renamed from: j$.util.stream.G */
/* loaded from: classes2.dex */
public final class C17130G extends AbstractC17135H {

    /* renamed from: c */
    public static final C17110C f49942c;

    /* renamed from: d */
    public static final C17110C f49943d;

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f49952a) {
            return new Optional(this.f49953b);
        }
        return null;
    }

    static {
        EnumC17212W2 enumC17212W2 = EnumC17212W2.REFERENCE;
        C17295n c17295n = new C17295n(12);
        C17295n c17295n2 = new C17295n(13);
        Optional optional = Optional.f49731b;
        f49942c = new C17110C(true, enumC17212W2, optional, c17295n, c17295n2);
        f49943d = new C17110C(false, enumC17212W2, optional, new C17295n(12), new C17295n(13));
    }
}
