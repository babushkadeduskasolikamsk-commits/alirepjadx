package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Spliterator;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.k1 */
/* loaded from: classes2.dex */
public final class C17282k1 extends C17183Q2 implements InterfaceC17111C0, InterfaceC17336v0 {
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

    @Override // p315j$.util.stream.InterfaceC17336v0, p315j$.util.stream.InterfaceC17341w0
    public final InterfaceC17111C0 build() {
        return this;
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
        return AbstractC17327t1.m56510U(this, j11, j12);
    }

    @Override // p315j$.util.stream.InterfaceC17273i2
    /* renamed from: l */
    public final /* synthetic */ void mo56407l(Long l11) {
        AbstractC17327t1.m56497H(this, l11);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: m */
    public final /* synthetic */ Object[] mo56370m(IntFunction intFunction) {
        return AbstractC17327t1.m56501L(this, intFunction);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: o */
    public final /* synthetic */ int mo56371o() {
        return 0;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC17121E0 mo56360a(int i11) {
        mo56360a(i11);
        throw null;
    }

    @Override // p315j$.util.stream.InterfaceC17116D0, p315j$.util.stream.InterfaceC17121E0
    /* renamed from: a */
    public final InterfaceC17116D0 mo56360a(int i11) {
        throw new IndexOutOfBoundsException();
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: k */
    public final /* synthetic */ void mo56369k(Object[] objArr, int i11) {
        AbstractC17327t1.m56504O(this, (Long[]) objArr, i11);
    }

    @Override // p315j$.util.stream.AbstractC17192S2, p315j$.util.stream.InterfaceC17116D0
    /* renamed from: f */
    public final void mo56362f(Object obj, int i11) {
        super.mo56362f((long[]) obj, i11);
    }

    @Override // p315j$.util.stream.AbstractC17192S2, p315j$.util.stream.InterfaceC17116D0
    /* renamed from: g */
    public final void mo56363g(Object obj) {
        super.mo56363g((LongConsumer) obj);
    }

    @Override // p315j$.util.stream.C17183Q2, p315j$.util.stream.AbstractC17192S2, java.lang.Iterable
    public final InterfaceC17033K spliterator() {
        return super.spliterator();
    }

    @Override // p315j$.util.stream.C17183Q2, p315j$.util.stream.AbstractC17192S2, java.lang.Iterable
    public final Spliterator spliterator() {
        return super.spliterator();
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        clear();
        m56416s(j11);
    }

    @Override // p315j$.util.stream.AbstractC17192S2, p315j$.util.stream.InterfaceC17116D0
    /* renamed from: b */
    public final Object mo56361b() {
        return (long[]) super.mo56361b();
    }
}
