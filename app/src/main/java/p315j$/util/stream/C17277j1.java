package p315j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.j1 */
/* loaded from: classes2.dex */
public final class C17277j1 extends C17272i1 implements InterfaceC17336v0 {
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

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56407l((Long) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17273i2
    /* renamed from: l */
    public final /* synthetic */ void mo56407l(Long l11) {
        AbstractC17327t1.m56497H(this, l11);
    }

    @Override // p315j$.util.stream.InterfaceC17341w0
    public final /* bridge */ /* synthetic */ InterfaceC17121E0 build() {
        build();
        return this;
    }

    @Override // p315j$.util.stream.InterfaceC17336v0, p315j$.util.stream.InterfaceC17341w0
    public final InterfaceC17111C0 build() {
        int i11 = this.f50172b;
        long[] jArr = this.f50171a;
        if (i11 >= jArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f50172b), Integer.valueOf(jArr.length)));
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        long[] jArr = this.f50171a;
        if (j11 != jArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j11), Integer.valueOf(jArr.length)));
        }
        this.f50172b = 0;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        int i11 = this.f50172b;
        long[] jArr = this.f50171a;
        if (i11 < jArr.length) {
            this.f50172b = i11 + 1;
            jArr[i11] = j11;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(jArr.length)));
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final void end() {
        int i11 = this.f50172b;
        long[] jArr = this.f50171a;
        if (i11 < jArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f50172b), Integer.valueOf(jArr.length)));
        }
    }

    @Override // p315j$.util.stream.C17272i1
    public final String toString() {
        long[] jArr = this.f50171a;
        return String.format("LongFixedNodeBuilder[%d][%s]", Integer.valueOf(jArr.length - this.f50172b), Arrays.toString(jArr));
    }
}
