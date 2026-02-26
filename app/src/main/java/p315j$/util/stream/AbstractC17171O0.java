package p315j$.util.stream;

import java.util.function.IntFunction;

/* renamed from: j$.util.stream.O0 */
/* loaded from: classes2.dex */
public abstract class AbstractC17171O0 extends AbstractC17131G0 implements InterfaceC17116D0 {
    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: m */
    public final /* synthetic */ Object[] mo56370m(IntFunction intFunction) {
        return AbstractC17327t1.m56501L(this, intFunction);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: g */
    public final void mo56363g(Object obj) {
        ((InterfaceC17116D0) this.f49944a).mo56363g(obj);
        ((InterfaceC17116D0) this.f49945b).mo56363g(obj);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: f */
    public final void mo56362f(Object obj, int i11) {
        InterfaceC17121E0 interfaceC17121E0 = this.f49944a;
        ((InterfaceC17116D0) interfaceC17121E0).mo56362f(obj, i11);
        ((InterfaceC17116D0) this.f49945b).mo56362f(obj, i11 + ((int) ((InterfaceC17116D0) interfaceC17121E0).count()));
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: b */
    public final Object mo56361b() {
        long j11 = this.f49946c;
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object objNewArray = newArray((int) j11);
        mo56362f(objNewArray, 0);
        return objNewArray;
    }

    public final String toString() {
        long j11 = this.f49946c;
        return j11 < 32 ? String.format("%s[%s.%s]", getClass().getName(), this.f49944a, this.f49945b) : String.format("%s[size=%d]", getClass().getName(), Long.valueOf(j11));
    }
}
