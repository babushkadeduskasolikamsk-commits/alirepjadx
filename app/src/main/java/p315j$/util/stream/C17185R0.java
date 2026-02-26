package p315j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.R0 */
/* loaded from: classes2.dex */
public final class C17185R0 extends C17181Q0 implements InterfaceC17326t0 {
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

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56352n((Double) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17263g2
    /* renamed from: n */
    public final /* synthetic */ void mo56352n(Double d11) {
        AbstractC17327t1.m56493D(this, d11);
    }

    @Override // p315j$.util.stream.InterfaceC17341w0
    public final /* bridge */ /* synthetic */ InterfaceC17121E0 build() {
        build();
        return this;
    }

    @Override // p315j$.util.stream.InterfaceC17326t0, p315j$.util.stream.InterfaceC17341w0
    public final InterfaceC17351y0 build() {
        int i11 = this.f50029b;
        double[] dArr = this.f50028a;
        if (i11 >= dArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f50029b), Integer.valueOf(dArr.length)));
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        double[] dArr = this.f50028a;
        if (j11 != dArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j11), Integer.valueOf(dArr.length)));
        }
        this.f50029b = 0;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        int i11 = this.f50029b;
        double[] dArr = this.f50028a;
        if (i11 < dArr.length) {
            this.f50029b = i11 + 1;
            dArr[i11] = d11;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(dArr.length)));
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final void end() {
        int i11 = this.f50029b;
        double[] dArr = this.f50028a;
        if (i11 < dArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f50029b), Integer.valueOf(dArr.length)));
        }
    }

    @Override // p315j$.util.stream.C17181Q0
    public final String toString() {
        double[] dArr = this.f50028a;
        return String.format("DoubleFixedNodeBuilder[%d][%s]", Integer.valueOf(dArr.length - this.f50029b), Arrays.toString(dArr));
    }
}
