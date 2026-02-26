package p315j$.util.stream;

import java.util.function.IntFunction;

/* renamed from: j$.util.stream.q1 */
/* loaded from: classes2.dex */
public final class C17312q1 extends C17197T2 implements InterfaceC17121E0, InterfaceC17341w0 {
    @Override // p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d11) {
        AbstractC17327t1.m56491C();
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void accept(int i11) {
        AbstractC17327t1.m56499J();
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j11) {
        AbstractC17327t1.m56500K();
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17341w0
    public final InterfaceC17121E0 build() {
        return this;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final void end() {
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC17121E0 mo56368i(long j11, long j12, IntFunction intFunction) {
        return AbstractC17327t1.m56511V(this, j11, j12, intFunction);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: o */
    public final /* synthetic */ int mo56371o() {
        return 0;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: a */
    public final InterfaceC17121E0 mo56360a(int i11) {
        throw new IndexOutOfBoundsException();
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: k */
    public final void mo56369k(Object[] objArr, int i11) {
        long j11 = i11;
        long jCount = count() + j11;
        if (jCount > objArr.length || jCount < j11) {
            throw new IndexOutOfBoundsException("does not fit");
        }
        if (this.f50141c == 0) {
            System.arraycopy(this.f50044e, 0, objArr, i11, this.f50140b);
            return;
        }
        for (int i12 = 0; i12 < this.f50141c; i12++) {
            Object[] objArr2 = this.f50045f[i12];
            System.arraycopy(objArr2, 0, objArr, i11, objArr2.length);
            i11 += this.f50045f[i12].length;
        }
        int i13 = this.f50140b;
        if (i13 > 0) {
            System.arraycopy(this.f50044e, 0, objArr, i11, i13);
        }
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: m */
    public final Object[] mo56370m(IntFunction intFunction) {
        long jCount = count();
        if (jCount >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) jCount);
        mo56369k(objArr, 0);
        return objArr;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        clear();
        m56422p(j11);
    }
}
