package p315j$.util;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.stream.InterfaceC17278j2;

/* renamed from: j$.util.u */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17361u implements LongConsumer {

    /* renamed from: a */
    public final /* synthetic */ int f50306a;

    /* renamed from: b */
    public final /* synthetic */ Consumer f50307b;

    public /* synthetic */ C17361u(Consumer consumer, int i11) {
        this.f50306a = i11;
        this.f50307b = consumer;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j11) {
        switch (this.f50306a) {
            case 0:
                this.f50307b.accept(Long.valueOf(j11));
                break;
            default:
                ((InterfaceC17278j2) this.f50307b).accept(j11);
                break;
        }
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        switch (this.f50306a) {
        }
        return AbstractC16906a.m55950g(this, longConsumer);
    }
}
