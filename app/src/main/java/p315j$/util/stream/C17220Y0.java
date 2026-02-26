package p315j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.Y0 */
/* loaded from: classes2.dex */
public final class C17220Y0 extends C17136H0 implements InterfaceC17341w0 {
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

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17341w0
    public final InterfaceC17121E0 build() {
        int i11 = this.f49955b;
        Object[] objArr = this.f49954a;
        if (i11 >= objArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f49955b), Integer.valueOf(objArr.length)));
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        Object[] objArr = this.f49954a;
        if (j11 != objArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j11), Integer.valueOf(objArr.length)));
        }
        this.f49955b = 0;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m56376n(Object obj) {
        int i11 = this.f49955b;
        Object[] objArr = this.f49954a;
        if (i11 < objArr.length) {
            this.f49955b = i11 + 1;
            objArr[i11] = obj;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(objArr.length)));
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final void end() {
        int i11 = this.f49955b;
        Object[] objArr = this.f49954a;
        if (i11 < objArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f49955b), Integer.valueOf(objArr.length)));
        }
    }

    @Override // p315j$.util.stream.C17136H0
    public final String toString() {
        Object[] objArr = this.f49954a;
        return String.format("FixedNodeBuilder[%d][%s]", Integer.valueOf(objArr.length - this.f49955b), Arrays.toString(objArr));
    }
}
