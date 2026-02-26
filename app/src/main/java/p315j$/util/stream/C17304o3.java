package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.o3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17304o3 implements InterfaceC17273i2 {

    /* renamed from: a */
    public final /* synthetic */ int f50219a;

    /* renamed from: b */
    public final /* synthetic */ LongConsumer f50220b;

    public /* synthetic */ C17304o3(LongConsumer longConsumer, int i11) {
        this.f50219a = i11;
        this.f50220b = longConsumer;
    }

    /* renamed from: a */
    private final /* synthetic */ void m56483a(long j11) {
    }

    /* renamed from: b */
    private final /* synthetic */ void m56484b(long j11) {
    }

    /* renamed from: f */
    private final /* synthetic */ void m56485f() {
    }

    /* renamed from: g */
    private final /* synthetic */ void m56486g() {
    }

    @Override // p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d11) {
        switch (this.f50219a) {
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
        switch (this.f50219a) {
            case 0:
                AbstractC17327t1.m56499J();
                throw null;
            default:
                AbstractC17327t1.m56499J();
                throw null;
        }
    }

    @Override // p315j$.util.stream.InterfaceC17273i2, p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        switch (this.f50219a) {
            case 0:
                this.f50220b.accept(j11);
                break;
            default:
                ((C17183Q2) this.f50220b).accept(j11);
                break;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        switch (this.f50219a) {
            case 0:
                mo56407l((Long) obj);
                break;
            default:
                mo56407l((Long) obj);
                break;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f50219a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        switch (this.f50219a) {
        }
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final /* synthetic */ void mo56346c(long j11) {
        int i11 = this.f50219a;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        switch (this.f50219a) {
        }
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void end() {
        int i11 = this.f50219a;
    }

    @Override // p315j$.util.stream.InterfaceC17273i2
    /* renamed from: l */
    public final /* synthetic */ void mo56407l(Long l11) {
        switch (this.f50219a) {
            case 0:
                AbstractC17327t1.m56497H(this, l11);
                break;
            default:
                AbstractC17327t1.m56497H(this, l11);
                break;
        }
    }
}
