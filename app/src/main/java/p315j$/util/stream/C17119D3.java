package p315j$.util.stream;

import java.util.function.Consumer;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.D3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17119D3 implements InterfaceC17278j2 {

    /* renamed from: a */
    public final /* synthetic */ int f49923a;

    /* renamed from: b */
    public final /* synthetic */ Consumer f49924b;

    public /* synthetic */ C17119D3(Consumer consumer, int i11) {
        this.f49923a = i11;
        this.f49924b = consumer;
    }

    /* renamed from: a */
    private final /* synthetic */ void m56364a(long j11) {
    }

    /* renamed from: b */
    private final /* synthetic */ void m56365b(long j11) {
    }

    /* renamed from: f */
    private final /* synthetic */ void m56366f() {
    }

    /* renamed from: g */
    private final /* synthetic */ void m56367g() {
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d11) {
        switch (this.f49923a) {
            case 0:
                AbstractC17327t1.m56491C();
                throw null;
            default:
                AbstractC17327t1.m56491C();
                throw null;
        }
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void accept(int i11) {
        switch (this.f49923a) {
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
        switch (this.f49923a) {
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
    public final void m56376n(Object obj) {
        switch (this.f49923a) {
            case 0:
                ((C17197T2) this.f49924b).m56376n(obj);
                break;
            default:
                this.f49924b.m56376n(obj);
                break;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f49923a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final /* synthetic */ void mo56346c(long j11) {
        int i11 = this.f49923a;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        switch (this.f49923a) {
        }
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void end() {
        int i11 = this.f49923a;
    }
}
