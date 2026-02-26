package p315j$.util.stream;

/* renamed from: j$.util.stream.G0 */
/* loaded from: classes2.dex */
public abstract class AbstractC17131G0 implements InterfaceC17121E0 {

    /* renamed from: a */
    public final InterfaceC17121E0 f49944a;

    /* renamed from: b */
    public final InterfaceC17121E0 f49945b;

    /* renamed from: c */
    public final long f49946c;

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: o */
    public final int mo56371o() {
        return 2;
    }

    public AbstractC17131G0(InterfaceC17121E0 interfaceC17121E0, InterfaceC17121E0 interfaceC17121E02) {
        this.f49944a = interfaceC17121E0;
        this.f49945b = interfaceC17121E02;
        this.f49946c = interfaceC17121E02.count() + interfaceC17121E0.count();
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: a */
    public final InterfaceC17121E0 mo56360a(int i11) {
        if (i11 == 0) {
            return this.f49944a;
        }
        if (i11 == 1) {
            return this.f49945b;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final long count() {
        return this.f49946c;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: a */
    public /* bridge */ /* synthetic */ InterfaceC17116D0 mo56360a(int i11) {
        return (InterfaceC17116D0) mo56360a(i11);
    }
}
