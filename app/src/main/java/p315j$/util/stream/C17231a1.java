package p315j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.a1 */
/* loaded from: classes2.dex */
public final class C17231a1 extends C17225Z0 implements InterfaceC17331u0 {
    @Override // p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d11) {
        AbstractC17327t1.m56491C();
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j11) {
        AbstractC17327t1.m56500K();
        throw null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56380d((Integer) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17268h2
    /* renamed from: d */
    public final /* synthetic */ void mo56380d(Integer num) {
        AbstractC17327t1.m56495F(this, num);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17341w0
    public final /* bridge */ /* synthetic */ InterfaceC17121E0 build() {
        build();
        return this;
    }

    @Override // p315j$.util.stream.InterfaceC17331u0, p315j$.util.stream.InterfaceC17341w0
    public final InterfaceC17101A0 build() {
        int i11 = this.f50112b;
        int[] iArr = this.f50111a;
        if (i11 >= iArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f50112b), Integer.valueOf(iArr.length)));
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        int[] iArr = this.f50111a;
        if (j11 != iArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j11), Integer.valueOf(iArr.length)));
        }
        this.f50112b = 0;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        int i12 = this.f50112b;
        int[] iArr = this.f50111a;
        if (i12 < iArr.length) {
            this.f50112b = i12 + 1;
            iArr[i12] = i11;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(iArr.length)));
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final void end() {
        int i11 = this.f50112b;
        int[] iArr = this.f50111a;
        if (i11 < iArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f50112b), Integer.valueOf(iArr.length)));
        }
    }

    @Override // p315j$.util.stream.C17225Z0
    public final String toString() {
        int[] iArr = this.f50111a;
        return String.format("IntFixedNodeBuilder[%d][%s]", Integer.valueOf(iArr.length - this.f50112b), Arrays.toString(iArr));
    }
}
