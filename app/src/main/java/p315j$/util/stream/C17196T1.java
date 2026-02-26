package p315j$.util.stream;

/* renamed from: j$.util.stream.T1 */
/* loaded from: classes2.dex */
public final class C17196T1 extends AbstractC17201U1 {
    @Override // p315j$.util.stream.AbstractC17177P1, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f50052b);
    }

    @Override // p315j$.util.stream.InterfaceC17172O1
    /* renamed from: j */
    public final void mo56351j(InterfaceC17172O1 interfaceC17172O1) {
        this.f50052b += ((AbstractC17201U1) interfaceC17172O1).f50052b;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f50052b++;
    }
}
