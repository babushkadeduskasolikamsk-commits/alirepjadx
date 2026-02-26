package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.k3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17284k3 implements InterfaceC17263g2 {

    /* renamed from: a */
    public final /* synthetic */ int f50192a;

    /* renamed from: b */
    public final /* synthetic */ DoubleConsumer f50193b;

    public /* synthetic */ C17284k3(DoubleConsumer doubleConsumer, int i11) {
        this.f50192a = i11;
        this.f50193b = doubleConsumer;
    }

    /* renamed from: a */
    private final /* synthetic */ void m56472a(long j11) {
    }

    /* renamed from: b */
    private final /* synthetic */ void m56473b(long j11) {
    }

    /* renamed from: f */
    private final /* synthetic */ void m56474f() {
    }

    /* renamed from: g */
    private final /* synthetic */ void m56475g() {
    }

    @Override // p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        switch (this.f50192a) {
            case 0:
                this.f50193b.accept(d11);
                break;
            default:
                ((C17163M2) this.f50193b).accept(d11);
                break;
        }
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void accept(int i11) {
        switch (this.f50192a) {
            case 0:
                AbstractC17327t1.m56499J();
                throw null;
            default:
                AbstractC17327t1.m56499J();
                throw null;
        }
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j11) {
        switch (this.f50192a) {
            case 0:
                AbstractC17327t1.m56500K();
                throw null;
            default:
                AbstractC17327t1.m56500K();
                throw null;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        switch (this.f50192a) {
            case 0:
                mo56352n((Double) obj);
                break;
            default:
                mo56352n((Double) obj);
                break;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f50192a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        switch (this.f50192a) {
        }
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final /* synthetic */ void mo56346c(long j11) {
        int i11 = this.f50192a;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        switch (this.f50192a) {
        }
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void end() {
        int i11 = this.f50192a;
    }

    @Override // p315j$.util.stream.InterfaceC17263g2
    /* renamed from: n */
    public final /* synthetic */ void mo56352n(Double d11) {
        switch (this.f50192a) {
            case 0:
                AbstractC17327t1.m56493D(this, d11);
                break;
            default:
                AbstractC17327t1.m56493D(this, d11);
                break;
        }
    }
}
