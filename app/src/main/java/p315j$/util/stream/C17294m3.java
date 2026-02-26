package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.m3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17294m3 implements InterfaceC17268h2 {

    /* renamed from: a */
    public final /* synthetic */ int f50207a;

    /* renamed from: b */
    public final /* synthetic */ IntConsumer f50208b;

    public /* synthetic */ C17294m3(IntConsumer intConsumer, int i11) {
        this.f50207a = i11;
        this.f50208b = intConsumer;
    }

    /* renamed from: a */
    private final /* synthetic */ void m56478a(long j11) {
    }

    /* renamed from: b */
    private final /* synthetic */ void m56479b(long j11) {
    }

    /* renamed from: f */
    private final /* synthetic */ void m56480f() {
    }

    /* renamed from: g */
    private final /* synthetic */ void m56481g() {
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d11) {
        switch (this.f50207a) {
            case 0:
                AbstractC17327t1.m56491C();
                throw null;
            default:
                AbstractC17327t1.m56491C();
                throw null;
        }
    }

    @Override // p315j$.util.stream.InterfaceC17268h2, p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        switch (this.f50207a) {
            case 0:
                this.f50208b.accept(i11);
                break;
            default:
                ((C17173O2) this.f50208b).accept(i11);
                break;
        }
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j11) {
        switch (this.f50207a) {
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
        switch (this.f50207a) {
            case 0:
                mo56380d((Integer) obj);
                break;
            default:
                mo56380d((Integer) obj);
                break;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f50207a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        switch (this.f50207a) {
        }
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final /* synthetic */ void mo56346c(long j11) {
        int i11 = this.f50207a;
    }

    @Override // p315j$.util.stream.InterfaceC17268h2
    /* renamed from: d */
    public final /* synthetic */ void mo56380d(Integer num) {
        switch (this.f50207a) {
            case 0:
                AbstractC17327t1.m56495F(this, num);
                break;
            default:
                AbstractC17327t1.m56495F(this, num);
                break;
        }
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        switch (this.f50207a) {
        }
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void end() {
        int i11 = this.f50207a;
    }
}
