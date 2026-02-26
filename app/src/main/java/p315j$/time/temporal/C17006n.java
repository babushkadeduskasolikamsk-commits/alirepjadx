package p315j$.time.temporal;

/* renamed from: j$.time.temporal.n */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17006n implements InterfaceC17005m {

    /* renamed from: a */
    public final /* synthetic */ int f49643a;

    /* renamed from: b */
    public final /* synthetic */ int f49644b;

    public /* synthetic */ C17006n(int i11, int i12) {
        this.f49643a = i12;
        this.f49644b = i11;
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        switch (this.f49643a) {
            case 0:
                int iMo55986h = interfaceC17004l.mo55986h(ChronoField.DAY_OF_WEEK);
                int i11 = this.f49644b;
                if (iMo55986h == i11) {
                    return interfaceC17004l;
                }
                return interfaceC17004l.mo55997c(iMo55986h - i11 >= 0 ? 7 - r0 : -r0, EnumC16993a.DAYS);
            default:
                int iMo55986h2 = interfaceC17004l.mo55986h(ChronoField.DAY_OF_WEEK);
                int i12 = this.f49644b;
                if (iMo55986h2 == i12) {
                    return interfaceC17004l;
                }
                return interfaceC17004l.mo55999w(i12 - iMo55986h2 >= 0 ? 7 - r1 : -r1, EnumC16993a.DAYS);
        }
    }
}
